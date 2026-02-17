import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
public class MyLogger {

    private static final String FILE_NAME = "data/log.txt";
    private static void log(String level, String msg) {

        if (msg == null) {
            msg = "null";
        }

        String output =
                LocalDateTime.now() + " [" + level + "] " + msg+"\n";

        if (level.equals("ERROR")) {
            System.err.println(output);
        } else {
            System.out.println(output);
        }
        try (FileWriter fw = new FileWriter(FILE_NAME,true)) {
            fw.write(output);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void error(String msg) {
        log("ERROR", msg);
    }

    public static void warning(String msg){
        log("WARNING", msg);
    }

    public static void info(String msg){
        log("INFO", msg);
    }

    public static void end(String msg) {
        log("END", msg);
    }
}