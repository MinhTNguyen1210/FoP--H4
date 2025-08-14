package h04.strategy;

import fopbot.Field;
import fopbot.Robot;

import java.awt.*;

/**
 * creates a new {@link MoveByTeleport} implements the{@link MoveStrategy} interface.
 * This strategy teleports the given robot to the specified field.
 */
public class MoveByTeleport implements MoveStrategy{
    /**
     *Moves/teleports the given robot to the specified field by setting its coordinates.
     *
     * @param robot  the Robot to be moved/teleported.
     * @param field  the field/the place on which the robot is to be moved/teleported.
     */
    @Override
    public void start(Robot robot, Field field) {
        robot.setX(field.getX());
        robot.setY(field.getY());
    }
}
