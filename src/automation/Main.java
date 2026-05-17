package automation;

public class Main {

    public static void main(String[] args) {

        try {
            AppConfig config = new AppConfig("config.properties");

            CommandExecutor executor = new CommandExecutor(config);
            executor.run();

            System.out.println("✅ Automation finished.");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}