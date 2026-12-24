package darkorg.globalblockhardness.neoforge;

import darkorg.globalblockhardness.common.GlobalBlockHardness;
import net.neoforged.fml.common.Mod;

@Mod(GlobalBlockHardness.MOD_ID)
public class GlobalBlockHardnessNeoForge {
    public GlobalBlockHardnessNeoForge() {
        GlobalBlockHardness.init();
    }
}
