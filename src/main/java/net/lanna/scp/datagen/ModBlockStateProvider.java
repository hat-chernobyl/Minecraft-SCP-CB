package net.lanna.scp.datagen;

import net.lanna.scp.SCP;
import net.lanna.scp.block.ModBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.*;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider {
    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, SCP.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        //regular blocks
        blockWithItem(ModBlocks.TREE860);
        blockWithItem(ModBlocks.LUKA);
        blockWithItem(ModBlocks.FORESTFLOOR);
        blockWithItem(ModBlocks.FORESTPATH);
        blockWithItem(ModBlocks.PDFLOOR);
        blockWithItem(ModBlocks.PDMOSS);
        blockWithItem(ModBlocks.PDMOSSRED);
        blockWithItem(ModBlocks.PDWALL1);
        blockWithItem(ModBlocks.PDWALL2);
        blockWithItem(ModBlocks.PDWALL3);
        blockWithItem(ModBlocks.TILE_FLOOR);
        blockWithItem(ModBlocks.LCZ1);
        blockWithItem(ModBlocks.LCZ2);
        blockWithItem(ModBlocks.LCZ3);
        blockWithItem(ModBlocks.LCZ3_VENT);
        blockWithItem(ModBlocks.LCZ4);
        blockWithItem(ModBlocks.EZ1);
        blockWithItem(ModBlocks.EZ2);
        blockWithItem(ModBlocks.CONCRETEMOSS1);
        blockWithItem(ModBlocks.CONCRETEMOSS2);
        blockWithItem(ModBlocks.CONCRETEMOSS3);
        blockWithItem(ModBlocks.MB);
        blockWithItem(ModBlocks.WHITEWALL1);
        blockWithItem(ModBlocks.WHITEWALL2);
        blockWithItem(ModBlocks.WHITEWALL3);
        blockWithItem(ModBlocks.CONCRETE);
        blockWithItem(ModBlocks.CONCRETE2);
        blockWithItem(ModBlocks.CONCRETE3);
        blockWithItem(ModBlocks.CEILING1);
        blockWithItem(ModBlocks.CEILING2);
        blockWithItem(ModBlocks.METAL1_RED1);
        blockWithItem(ModBlocks.METAL1_RED2);
        blockWithItem(ModBlocks.METAL1_RED3);
        blockWithItem(ModBlocks.METAL1_DARK);
        blockWithItem(ModBlocks.METAL1);
        blockWithItem(ModBlocks.METAL2);
        blockWithItem(ModBlocks.METALPANELS1);
        blockWithItem(ModBlocks.METALPANELS2);
        blockWithItem(ModBlocks.METALPANELS3);
        blockWithItem(ModBlocks.MONITER);
        blockWithItem(ModBlocks.CORROSION);
        blockWithItem(ModBlocks.KEYBOARD);
        blockWithItem(ModBlocks.PANELTOP);
        blockWithItem(ModBlocks.ELECPANEL);
        blockWithItem(ModBlocks.ELECPANEL2);
        blockWithItem(ModBlocks.WARNINGFLOOR);
        blockWithItem(ModBlocks.CTWALL1);
        blockWithItem(ModBlocks.CTWALL2);
        blockWithItem(ModBlocks.BLOOD);
        blockWithItem(ModBlocks.TEST);
//

        simpleBlock(ModBlocks.LAMP.get(), new ModelFile.UncheckedModelFile(modLoc("block/lamp")));
        simpleBlock(ModBlocks.METALGRATE.get(), new ModelFile.UncheckedModelFile(modLoc("block/metalgrate")));
        simpleBlock(ModBlocks.SCP012HOLD.get(), new ModelFile.UncheckedModelFile(modLoc("block/scp012hold")));
        simpleBlock(ModBlocks.LAMPDIM.get(), new ModelFile.UncheckedModelFile(modLoc("block/lamp")));
        simpleBlock(ModBlocks.LAMP_OFF.get(), new ModelFile.UncheckedModelFile(modLoc("block/lamp_off")));

        //trapdoors
        trapdoorBlockWithRenderType(((TrapDoorBlock) ModBlocks.VENT.get()), modLoc("block/vent"), true, "cutout");

        //stairs
        stairsBlock(((StairBlock) ModBlocks.LCZ3_STAIRS.get()), blockTexture(ModBlocks.LCZ3.get()));
        stairsBlock(((StairBlock) ModBlocks.TILE_FLOOR_STAIRS.get()), blockTexture(ModBlocks.TILE_FLOOR.get()));
        stairsBlock(((StairBlock) ModBlocks.WHITEWALL2_STAIRS.get()), blockTexture(ModBlocks.WHITEWALL2.get()));
        stairsBlock(((StairBlock) ModBlocks.CONCRETE_STAIRS.get()), blockTexture(ModBlocks.CONCRETE.get()));
        stairsBlock(((StairBlock) ModBlocks.METAL1_STAIRS.get()), blockTexture(ModBlocks.METAL1.get()));
        stairsBlock(((StairBlock) ModBlocks.METAL1_DARK_STAIRS.get()), blockTexture(ModBlocks.METAL1_DARK.get()));
        stairsBlock(((StairBlock) ModBlocks.METAL2_STAIRS.get()), blockTexture(ModBlocks.METAL2.get()));

        //slabs
        slabBlock(((SlabBlock) ModBlocks.LCZ3_SLAB.get()), blockTexture(ModBlocks.LCZ3.get()), blockTexture(ModBlocks.LCZ3.get()));
        slabBlock(((SlabBlock) ModBlocks.TILE_FLOOR_SLAB.get()), blockTexture(ModBlocks.TILE_FLOOR.get()), blockTexture(ModBlocks.TILE_FLOOR.get()));
        slabBlock(((SlabBlock) ModBlocks.WHITEWALL2_SLAB.get()), blockTexture(ModBlocks.WHITEWALL2.get()), blockTexture(ModBlocks.WHITEWALL2.get()));
        slabBlock(((SlabBlock) ModBlocks.CONCRETE_SLAB.get()), blockTexture(ModBlocks.CONCRETE.get()), blockTexture(ModBlocks.CONCRETE.get()));
        slabBlock(((SlabBlock) ModBlocks.METAL1_DARK_SLAB.get()), blockTexture(ModBlocks.METAL1_DARK.get()), blockTexture(ModBlocks.METAL1_DARK.get()));
        slabBlock(((SlabBlock) ModBlocks.METAL1_SLAB.get()), blockTexture(ModBlocks.METAL1.get()), blockTexture(ModBlocks.METAL1.get()));
        slabBlock(((SlabBlock) ModBlocks.METAL2_SLAB.get()), blockTexture(ModBlocks.METAL2.get()), blockTexture(ModBlocks.METAL2.get()));
        slabBlock(((SlabBlock) ModBlocks.CORROSION_SLAB.get()), blockTexture(ModBlocks.CORROSION.get()), blockTexture(ModBlocks.CORROSION.get()));

        //walls
        wallBlock(((WallBlock) ModBlocks.WHITEWALL2_WALL.get()), blockTexture(ModBlocks.WHITEWALL2.get()));

        //fences
        fenceBlock(((FenceBlock) ModBlocks.METAL1_DARK_RAIL.get()), blockTexture(ModBlocks.METAL1_DARK.get()));
        fenceBlock(((FenceBlock) ModBlocks.METAL1_RAIL.get()), blockTexture(ModBlocks.METAL1.get()));
    }
    private void blockWithItem(RegistryObject<Block> blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
}

