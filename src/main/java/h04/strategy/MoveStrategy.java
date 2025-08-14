package h04.strategy;

import fopbot.Field;
import fopbot.Robot;

import java.awt.*;

/**
 * Creates a new {@link MoveStrategy} interface.
 */
public interface MoveStrategy {
    /**
     * This method in this interface is called for class objects
     * that implement this interface to move the given robot to the given position.
     *
     * @param robot  the Robot to be moved.
     * @param field  the field/the place on which the robot is to be moved.
     */
    public void start (Robot robot, Field field);
}
