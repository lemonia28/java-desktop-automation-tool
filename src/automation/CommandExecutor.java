package automation;

import java.awt.Robot;
import java.io.BufferedReader;
import java.io.FileReader;

public class CommandExecutor {

    private final MouseController mouse;
    private final KeyboardController keyboard;
    private final AppConfig config;

    public CommandExecutor(AppConfig config) throws Exception {
        this.config = config;

        Robot robot = new Robot();
        this.mouse = new MouseController(robot);
        this.keyboard = new KeyboardController(robot);
    }

    public void run() throws Exception {

        BufferedReader reader = new BufferedReader(new FileReader(config.getCommandFile()));

        String line;
        while ((line = reader.readLine()) != null) {

            line = line.trim();

            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }

            if (line.startsWith("WAIT")) {
                int ms = Integer.parseInt(line.split(" ")[1]);
                Thread.sleep(ms);
            }

            else if (line.startsWith("MOVE")) {
                String[] parts = line.split(" ");
                int x = Integer.parseInt(parts[1]);
                int y = Integer.parseInt(parts[2]);
                mouse.move(x, y);
            }

            else if (line.equals("CLICK")) {
                mouse.clickLeft();
            }

            else if (line.equals("CTRL_A")) {
                keyboard.pressCtrlA();
            }

            else if (line.equals("CTRL_C")) {
                keyboard.pressCtrlC();
            }

            else if (line.equals("CTRL_V")) {
                keyboard.pressCtrlV();
            }

            else if (line.equals("CTRL_S")) {
                keyboard.pressCtrlS();
            }

            else if (line.equals("ALT_F4")) {
                keyboard.altF4();
            }

            else {
                System.out.println("⚠️ Unknown command: " + line);
            }
        }

        reader.close();
    }
}