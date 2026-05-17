package automation;

import java.awt.Robot;
import java.awt.event.InputEvent;

public class MouseController {

    private final Robot robot;

    public MouseController(Robot robot) {
        this.robot = robot;
    }

    public void move(int x, int y) {
        robot.mouseMove(x, y);
    }

    public void clickLeft() {
        robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
        robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
    }
}