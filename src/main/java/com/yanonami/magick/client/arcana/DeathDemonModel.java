package com.yanonami.magick.client.arcana;

import com.yanonami.magick.client.mesh.DeathDemonMesh;
import com.yanonami.magick.Magick;
import com.yanonami.magick.entity.ArcanaDemonEntity;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

import static com.yanonami.magick.entity.ArcanaDemonEntity.*;

/**
 * Morvessa, o demônio da Morte: flutua, o manto ondula em camadas e tiras rasgadas, a auréola de correntes gira, o coração bate (aumenta e
 * diminui), os seis braços de osso se mexem em onda, um par depois do outro, e as correntes
 * balançam. Ações: força todas as correntes ao mesmo tempo, ergue os seis braços e bate, abre os
 * braços gritando com a mandíbula caída, e se aproxima das grades estendendo as mãos.
 */
public class DeathDemonModel extends DemonModel
{
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath(Magick.MODID, "death_demon"), "main");

    private final ModelPart root, body, robe, robe2, chest, heart, head, jaw, halo, collar;
    private final ModelPart[] tatters = new ModelPart[10];
    private final ModelPart[] arms = new ModelPart[6], fores = new ModelPart[6], hands = new ModelPart[6], chains = new ModelPart[6];

    public DeathDemonModel(ModelPart root)
    {
        this.root = root;
        body = DeathDemonMesh.get(root, "body");
        robe = DeathDemonMesh.get(root, "robe");
        robe2 = DeathDemonMesh.get(root, "robe2");
        chest = DeathDemonMesh.get(root, "chest");
        heart = DeathDemonMesh.get(root, "heart");
        head = DeathDemonMesh.get(root, "head");
        jaw = DeathDemonMesh.get(root, "jaw");
        halo = DeathDemonMesh.get(root, "halo");
        collar = DeathDemonMesh.get(root, "collar");
        for (int i = 0; i < 10; i++)
            tatters[i] = DeathDemonMesh.get(root, "tatter" + i);
        for (int pair = 0; pair < 3; pair++)
            for (int side = 0; side < 2; side++)
            {
                String n = (side == 0 ? "right_arm" : "left_arm") + pair;
                int i = pair * 2 + side;
                arms[i] = DeathDemonMesh.get(root, n);
                fores[i] = DeathDemonMesh.get(root, n + "_fore");
                hands[i] = DeathDemonMesh.get(root, n + "_hand");
                chains[i] = DeathDemonMesh.get(root, n + "_chain");
            }
    }

    @Override
    public ModelPart root()
    {
        return root;
    }

    @Override
    public void setupAnim(ArcanaDemonEntity demon, float limbSwing, float limbSwingAmount, float age, float netHeadYaw, float headPitch)
    {
        root.getAllParts().forEach(ModelPart::resetPose);
        float roar = action(demon, ROAR, age), strain = action(demon, STRAIN, age), lean = action(demon, LEAN, age);
        float lift = raise(demon, age), hit = impact(demon, age);
        float slam = Math.abs(lift);
        float busy = Math.max(Math.max(roar, strain), Math.max(slam, lean));
        float shake = Mth.sin(age * 2.2f) * strain + Mth.sin(age * 3.3f) * hit * 0.6f;

        body.y += Mth.sin(age * 0.045f) * 1.6f - 2f + Math.max(-lift, 0) * 2f;
        body.xRot += lean * 0.3f - roar * 0.15f + shake * 0.02f;
        body.z -= lean * 2.5f;
        robe.xRot += Mth.sin(age * 0.06f) * 0.06f - lean * 0.15f;
        robe.zRot += Mth.sin(age * 0.05f) * 0.05f;
        robe2.xRot += Mth.sin(age * 0.06f - 0.8f) * 0.1f - lean * 0.15f;
        robe2.zRot += Mth.sin(age * 0.05f - 0.8f) * 0.08f;
        chest.xRot += Mth.sin(age * 0.04f) * 0.03f - roar * 0.3f + lean * 0.2f;
        // Tiras do manto ondulando cada uma no seu tempo; auréola girando; gola eriçando no rugido.
        for (int i = 0; i < 10; i++)
        {
            tatters[i].xRot += Mth.sin(age * 0.08f + i * 0.9f) * 0.25f + Math.max(-lift, 0) * 0.4f + hit * Mth.sin(age * 2f + i) * 0.3f;
            tatters[i].zRot += Mth.cos(age * 0.06f + i * 1.3f) * 0.12f;
        }
        halo.zRot += age * (0.015f + roar * 0.08f + strain * 0.04f);
        collar.xRot += Mth.sin(age * 0.05f) * 0.04f - roar * 0.35f + strain * 0.1f;

        // Coração batendo (duas batidas e uma pausa), mais forte quando ela se agita.
        float beatT = (age % 30) / 30f;
        float beat = (beatT < 0.1f ? Mth.sin(beatT / 0.1f * Mth.PI) : beatT > 0.2f && beatT < 0.3f ? Mth.sin((beatT - 0.2f) / 0.1f * Mth.PI) * 0.7f : 0);
        heart.xScale = heart.yScale = heart.zScale = 1f + beat * (0.35f + busy * 0.35f);

        float follow = 1 - roar * 0.7f;
        head.yRot += Mth.clamp(netHeadYaw, -55f, 55f) * Mth.DEG_TO_RAD * follow;
        head.xRot += Mth.clamp(headPitch, -35f, 35f) * Mth.DEG_TO_RAD * follow - roar * 0.5f - lean * 0.2f;
        head.zRot += Mth.sin(age * 0.02f) * 0.12f * (1 - busy) + shake * 0.06f;
        jaw.xRot += 0.06f + roar * 0.9f + strain * 0.35f + Math.max(0, Mth.sin(age * 0.04f)) * 0.08f;

        // Seis braços em onda (cada par atrasado), gestos amplos nas ações.
        for (int i = 0; i < 6; i++)
        {
            int pair = i / 2;
            float s = i % 2 == 0 ? 1 : -1;
            float wave = Mth.sin(age * 0.06f - pair * 0.9f + (i % 2) * 0.4f);
            arms[i].xRot += wave * 0.2f * (1 - busy) + strain * 0.5f - lift * (2.4f - pair * 0.3f) + Math.max(-lift, 0) * 1.2f
                    - lean * (1.1f - pair * 0.2f) - roar * 0.3f;
            arms[i].zRot += s * (wave * 0.1f + roar * (0.8f + pair * 0.2f) + strain * 0.25f) + shake * 0.05f;
            fores[i].xRot += -0.2f * wave - strain * 0.5f - lean * 0.6f - lift * 0.4f;
            hands[i].xRot += Mth.sin(age * 0.1f + i) * 0.2f;
            chains[i].xRot += Mth.sin(age * 0.05f + i) * 0.12f - (fores[i].xRot + arms[i].xRot) * 0.85f;
            chains[i].zRot += Mth.cos(age * 0.04f + i) * 0.12f + shake * 0.3f;
        }
    }
}
