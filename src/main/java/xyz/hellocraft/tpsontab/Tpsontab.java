package xyz.hellocraft.tpsontab;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(Tpsontab.MODID)
public class Tpsontab {

    public static final String MODID = "tpsontab";

    public Tpsontab(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.register(TpsTracker.class);
    }
}
