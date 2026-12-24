package darkorg.globalblockhardness.common.platform;

import darkorg.globalblockhardness.common.GlobalBlockHardness;
import darkorg.globalblockhardness.common.platform.services.IPlatformHelper;

import java.util.ServiceLoader;

public class Services {
    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);

    public static <T> T load(Class<T> pService) {
        final T loadedService = ServiceLoader.load(pService).findFirst().orElseThrow(() -> {
            return new NullPointerException("Failed to load service for " + pService.getName());
        });

        GlobalBlockHardness.LOGGER.debug("Loaded {} for service {}", loadedService, pService);

        return loadedService;
    }
}
