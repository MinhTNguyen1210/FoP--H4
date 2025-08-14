package h04.robot;

import fopbot.Field;
import fopbot.Robot;
import h04.selection.FieldSelectionListener;
import h04.strategy.MoveStrategy;
import h04.strategy.MoveStrategyWithCounter;

import java.awt.*;


public class MoveableRobot extends Robot implements FieldSelectionListener {
    private MoveStrategy moveStrategy;

    /**
     * Creates a new {@link MoveableRobot}, extending the{@link Robot} class
     * and implements from {@link  FieldSelectionListener} with the given parameters.
     * Places the robot at the initial position (0,0) using the constructor from the base class.
     *
     * @param moveStrategy  The moveStrategy to be used for moving the robot.
     */
    public MoveableRobot( MoveStrategy moveStrategy){
        super(0, 0);
        this.moveStrategy = moveStrategy;
    }

    /**
     * This method is called when a field is selected by a Field Selector
     * and invokes the MoveStrategy's start method with the current robot.
     * Then check if the moveStrategy implements {@link MoveStrategyWithCounter},
     * then the robot is rotated based on the number of steps taken by the MoveStrategy.
     *
     * @param field  the selected field.
     */
    @Override
    public void onFieldSelection(Field field) {
        moveStrategy.start(this, field);
        if (moveStrategy instanceof MoveStrategyWithCounter){
            MoveStrategyWithCounter msw = (MoveStrategyWithCounter) moveStrategy;
            int moveCount = msw.getMoveCount();
            for (int i = 0; i < moveCount; i++){
                turnLeft();
            }
        }
    }
}
