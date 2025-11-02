package utils.appium;

import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import utils.common.LogsUtils;

import java.io.FileNotFoundException;
import java.net.URL;

public class ServerManager {
    private static AppiumDriverLocalService instance;


    private static AppiumDriverLocalService getInstance() {
        if (instance == null) {
            AppiumServiceBuilder builder = new AppiumServiceBuilder()
                    .withArgument(() -> "--allow-insecure", "*:get_server_logs")
                    .withArgument(() -> "--log-no-colors")
                    .withArgument(() -> "--log-timestamp");
                instance = builder.build();
            try {
                instance.addOutPutStream(new ServerLogs().getFileOut());
            } catch (FileNotFoundException e) {
                LogsUtils.error("Server log file could not be created: " + e.getMessage());
                LogsUtils.info("Continuing with default server logging...");
            }
        }
        return instance;
    }

    public static void startService() {
        getInstance().start();
    }

    public static void stopService() {
        getInstance().stop();
    }

    public static URL getServiceUrl() {
        return getInstance().getUrl();
    }
}
