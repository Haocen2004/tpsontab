package xyz.hellocraft.tpsontab;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(Tpsontab.MODID)
public class Tpsontab {

    public static final String MODID = "tpsontab";

    public Tpsontab() {
        MinecraftForge.EVENT_BUS.register(TpsTracker.class);
    }
}
