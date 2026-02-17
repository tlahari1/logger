public class Main {
    public static void main(String[] args) {

        MyLogger.info("App Started");
        MyLogger.warning("Low Battery");
        MyLogger.error("Database Down");
        MyLogger.end("App Closed");
    }
}