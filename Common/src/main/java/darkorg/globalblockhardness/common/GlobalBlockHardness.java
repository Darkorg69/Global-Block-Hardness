package darkorg.globalblockhardness.common;

import darkorg.globalblockhardness.common.config.GlobalBlockHardnessConfig;
import darkorg.globalblockhardness.common.platform.Services;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GlobalBlockHardness {
    public static final String MOD_ID = "globalblockhardness";
    public static final String MOD_NAME = "Global Block Hardness";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_NAME);

    public static void init() {
        GlobalBlockHardness.LOGGER.debug("Hello from Common init on {}! we are currently in a {} environment!",
                Services.PLATFORM.getPlatformName(), Services.PLATFORM.getEnvironmentName());
        GlobalBlockHardnessConfig.registerAll();
    }
}
