package com.yanonami.magick.world;

import com.yanonami.magick.Magick;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.structure.StructureType;
import net.minecraft.world.level.levelgen.structure.pieces.StructurePieceType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

/** O tipo de estrutura do mod (todas usam o mesmo, escolhido pelo "kind" do JSON) e a sua peça. */
public final class ModStructures
{
    private ModStructures() {}

    public static final DeferredRegister<StructureType<?>> TYPES = DeferredRegister.create(Registries.STRUCTURE_TYPE, Magick.MODID);
    public static final DeferredRegister<StructurePieceType> PIECES = DeferredRegister.create(Registries.STRUCTURE_PIECE, Magick.MODID);

    public static final RegistryObject<StructureType<MagickStructure>> MAGICK = TYPES.register("magick", () -> () -> MagickStructure.CODEC);
    public static final RegistryObject<StructurePieceType> PIECE = PIECES.register("piece", () -> MagickPiece::new);

    public static void register(IEventBus bus)
    {
        TYPES.register(bus);
        PIECES.register(bus);
    }
}
