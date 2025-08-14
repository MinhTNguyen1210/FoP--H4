package h04.strategy;

import fopbot.Field;
import fopbot.Robot;

import java.awt.*;
/**
 * Creates a new {@link MoveByWalk} implements the {@link MoveStrategyWithCounter} interface.
 * This strategy moves the given robot to a specified field using steps and turns.
 */
public class MoveByWalk implements MoveStrategyWithCounter{
    /**
     * The count of moves made during the last invocation of the start method.
     */
    private int moveCount;

    /**
     * Moves the given Robot to the specified field using the walking strategy (using steps and turns).
     *
     * @param robot  the Robot to be moved.
     * @param field  the field/the place on which the robot is to be moved.
     */
    @Override
    public void start(Robot robot, Field field) {
        while (robot.getX() != field.getX() || robot.getY() != field.getY()){
            moveTo(robot, field.getX(), field.getY());
            moveCount++;
        }
    }

    /**
     * Creates this method to move the given robot to the specified coordinates (newX, newY).
     *
     * @param robot  the Robot to be moved
     * @param newX   the x coordinate to move the robot to
     * @param newY   the y coordinate to move the robot to
     */
    public void moveTo(Robot robot, int newX, int newY){
        /**
         * "currentX", "currentY" - get the current coordinates of the robot.
         */
        int currentX = robot.getX();
        int currentY = robot.getY();
        /**
         *the robot must orient the place where the robot should go(newX, newY),
         * then move the robot horizontally to the newX coordinate and vertically to the newY coordinate
         */
        while (currentX < newX){
            /**
             * Turn the robot to right if not already facing right and move the robot one step to the right.
             */
            while (!robot.isFacingRight()){
                robot.turnLeft();
            }
            robot.move();
            currentX++;
        }
        while (currentX > newX){
            while (!robot.isFacingLeft()){
                /**
                 * Turn the robot to left if not already facing left and move the robot one step to the left.
                 */
                robot.turnLeft();
            }
            robot.move();
            currentX--;
        }
        while (currentY < newY){
            while (!robot.isFacingUp()){
                /**
                 * Turn the robot if not already facing up and move the robot one step up
                 */
                robot.turnLeft();
            }
            robot.move();
            currentY++;
        }
        while (currentY > newY){
            while (!robot.isFacingDown()){
                /**
                 * Turn the robot if not already facing down and move the robot one step down
                 */
                robot.turnLeft();
            }
            robot.move();
            currentY--;
        }
    }

    /**
     * this method returns the number of steps taken when the "start" method was last called
     *
     * @return  the number of steps taken, or -1 if the "start" method is not called.
     */
    @Override
    public int getMoveCount() {
        return moveCount >0 ? moveCount:-1;
    }
}
