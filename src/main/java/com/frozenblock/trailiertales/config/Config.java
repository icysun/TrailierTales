package com.frozenblock.trailiertales.config;

import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.Config.Comment;
import net.minecraftforge.common.config.Config.LangKey;
import net.minecraftforge.common.config.Config.RangeInt;
import net.minecraftforge.common.config.Config.Type;

@Config(modid = "trailiertales", name = "TrailierTales", type = Type.INSTANCE)
public class Config {

    @LangKey("config.trailiertales.blockID")
    @Comment("The ID of the custom block")
    @RangeInt(min = 0, max = 4095)
    public static int BLOCK_ID = 1000;

    @LangKey("config.trailiertales.itemID")
    @Comment("The ID of the custom item")
    @RangeInt(min = 0, max = 4095)
    public static int ITEM_ID = 1001;
}
