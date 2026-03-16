package com.frozenblock.trailiertales.block;

import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class BlockRegistry {

    public static final Block MY_CUSTOM_BLOCK = new Block(Material.ROCK).setUnlocalizedName("my_custom_block").setCreativeTab(CreativeTabs.BUILDING_BLOCKS);

    public static void init() {
        GameRegistry.register(MY_CUSTOM_BLOCK, new ResourceLocation("trailiertales", "my_custom_block"));
        GameRegistry.registerItem(new ItemBlock(MY_CUSTOM_BLOCK).setUnlocalizedName("item.my_custom_block")), "my_custom_block");
        ModelLoader.setCustomModelResourceLocation(Item.getItemFromBlock(MY_CUSTOM_BLOCK), 0, new ModelResourceLocation("trailiertales:my_custom_block", "inventory"));
    }
}
