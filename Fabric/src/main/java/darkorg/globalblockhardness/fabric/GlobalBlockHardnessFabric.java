package darkorg.globalblockhardness.fabric;

import darkorg.globalblockhardness.common.GlobalBlockHardness;
import net.fabricmc.api.ModInitializer;

public class GlobalBlockHardnessFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        GlobalBlockHardness.init();
    }
}
