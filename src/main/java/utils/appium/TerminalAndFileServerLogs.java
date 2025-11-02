package utils.appium;


import org.apache.commons.io.output.TeeOutputStream;
import utils.common.DateTime;
import utils.common.LogsUtils;

import java.io.*;


public class TerminalAndFileServerLogs extends OutputStream  {
    private final PrintStream dualStream;

    public TerminalAndFileServerLogs() throws FileNotFoundException {
        File logFile = new File(LogsUtils.LOG_FILE_PATH + "/AppiumServerLogs " + DateTime.getDateTime() + ".log");
        FileOutputStream fileOut = new FileOutputStream(logFile, true);
        TeeOutputStream tee = new TeeOutputStream(System.out, fileOut);
        dualStream = new PrintStream(tee, true);
    }

    @Override
    public void write(int b){
        dualStream.write(b);
    }


    @Override
    public void flush() {
        dualStream.flush();
    }

    @Override
    public void close(){
        dualStream.close();
    }
}


