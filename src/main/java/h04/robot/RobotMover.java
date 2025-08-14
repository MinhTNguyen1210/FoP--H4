package h04.robot;

import fopbot.Field;
import fopbot.Robot;
import h04.selection.FieldSelectionListener;
import h04.strategy.MoveStrategy;

import java.awt.*;


public class RobotMover implements FieldSelectionListener {
    private MoveStrategy moveStrategy;
    private fopbot.Robot[] robots;
    private int robotCount;

    /**
     * Creates a new {@link RobotMover} implements the{@link FieldSelectionListener} interface with the given parameters.
     *
     * @param moveStrategy  The MoveStrategy to be used for moving the robots.
     */
    public RobotMover(MoveStrategy moveStrategy){
        this.moveStrategy = moveStrategy;
        this.robots = new fopbot.Robot[10];
        this.robotCount = 0;
    }

    /**
     * Creates/ add a (new) robot to the RobotMover
     *
     * @param robot  the robot to be added.
     */
    public void addRobot(Robot robot){
        if (robotCount < robots.length){
            robots[robotCount] = robot;
            robotCount++;
        }
    }

    /**
     * This method calls the "MoveStrategy start method" for each added robot and selected field
     * and this method is called when the field is selected by a Field Selector.
     *
     * @param field  the selected field.
     */
    @Override
    public void onFieldSelection(Field field) {
        for (int i = 0; i < robotCount; i++){
            moveStrategy.start(robots[i], field);
        }
    }
}
