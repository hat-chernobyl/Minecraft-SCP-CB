package net.lanna.scp.datagen;

import net.lanna.scp.SCP;
import net.lanna.scp.block.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagGenerator extends BlockTagsProvider {
    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, SCP.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.DOORS).
                add(ModBlocks.SDOOR.get(), ModBlocks.SKDOOR.get(), ModBlocks.DOOR860.get());
        this.tag(BlockTags.FENCES).
                add(ModBlocks.METAL1_RAIL.get());
        this.tag(BlockTags.FENCES).
                add(ModBlocks.METAL1_DARK_RAIL.get());
        this.tag(BlockTags.WALLS).
                add(ModBlocks.WHITEWALL2_WALL.get());
    }
}
