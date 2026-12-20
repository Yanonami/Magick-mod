package com.yanonami.magick.advancement;

import com.google.gson.JsonObject;
import com.yanonami.magick.Magick;
import com.yanonami.magick.spell.SpellElement;
import net.minecraft.advancements.critereon.AbstractCriterionTriggerInstance;
import net.minecraft.advancements.critereon.ContextAwarePredicate;
import net.minecraft.advancements.critereon.DeserializationContext;
import net.minecraft.advancements.critereon.SerializationContext;
import net.minecraft.advancements.critereon.SimpleCriterionTrigger;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.GsonHelper;
import org.jetbrains.annotations.Nullable;

import java.util.Locale;

/**
 * Gatilho de conquista do mod: dispara num marco (lançar magia, desbloquear nó, patrono...). No JSON da
 * conquista pode filtrar por "element" (fire, water, ...), "kind" (o tipo do nó da árvore, ex. grade2) e
 * "grade" (grau mínimo da magia).
 */
public class MagickTrigger extends SimpleCriterionTrigger<MagickTrigger.Instance>
{
    private final ResourceLocation id;

    public MagickTrigger(String name)
    {
        id = ResourceLocation.fromNamespaceAndPath(Magick.MODID, name);
    }

    @Override
    public ResourceLocation getId()
    {
        return id;
    }

    @Override
    protected Instance createInstance(JsonObject json, ContextAwarePredicate player, DeserializationContext context)
    {
        return new Instance(id, player, GsonHelper.getAsString(json, "element", null), GsonHelper.getAsString(json, "kind", null),
                GsonHelper.getAsInt(json, "grade", 0));
    }

    public void trigger(ServerPlayer player)
    {
        trigger(player, null, null, 0);
    }

    public void trigger(ServerPlayer player, @Nullable SpellElement element, @Nullable String kind, int grade)
    {
        String el = element == null ? null : element.name().toLowerCase(Locale.ROOT);
        trigger(player, instance -> instance.matches(el, kind, grade));
    }

    public static class Instance extends AbstractCriterionTriggerInstance
    {
        private final @Nullable String element, kind;
        private final int grade;

        public Instance(ResourceLocation id, ContextAwarePredicate player, @Nullable String element, @Nullable String kind, int grade)
        {
            super(id, player);
            this.element = element;
            this.kind = kind;
            this.grade = grade;
        }

        boolean matches(@Nullable String element, @Nullable String kind, int grade)
        {
            return (this.element == null || this.element.equals(element)) && (this.kind == null || this.kind.equals(kind)) && grade >= this.grade;
        }

        @Override
        public JsonObject serializeToJson(SerializationContext context)
        {
            JsonObject json = super.serializeToJson(context);
            if (element != null)
                json.addProperty("element", element);
            if (kind != null)
                json.addProperty("kind", kind);
            if (grade > 0)
                json.addProperty("grade", grade);
            return json;
        }
    }
}
