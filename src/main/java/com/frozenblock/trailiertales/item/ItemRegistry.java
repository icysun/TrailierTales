package com.frozenblock.trailiertales.item;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.Item;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.registry.GameRegistry;

public class ItemRegistry {

    public static final Item MY_CUSTOM_ITEM = new Item().setUnlocalizedName("my_custom_item").setCreativeTab(CreativeTabs.MISC);

    public static void init() {
        GameRegistry.register(MY_CUSTOM_ITEM, new ResourceLocation("trailiertales", "my_custom_item"));
        ModelLoader.setCustomModelResourceLocation(MY_CUSTOM_ITEM, 0, new ModelResourceLocation("trailiertales:my_custom_item", "inventory"));
    }
}
