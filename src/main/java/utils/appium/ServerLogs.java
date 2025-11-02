package utils.appium;



import utils.common.DateTime;
import java.io.*;


public class ServerLogs {
    public static final String SERVER_LOG_DIR = "test_outputs/logs/AppiumServerLogs";
    private final FileOutputStream fileOut;

    public ServerLogs() throws FileNotFoundException {
        File logFile = new File(SERVER_LOG_DIR + "/AppiumServerLogs " + DateTime.getDateTime() + ".log");
        fileOut = new FileOutputStream(logFile, true);
    }

    public FileOutputStream getFileOut() {
        return fileOut;
    }

}


