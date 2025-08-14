package h04.strategy;

/**
 * creates a new interface {@link MoveStrategyWithCounter}, extending the {@link MoveStrategy} interface.
 */
public interface MoveStrategyWithCounter extends MoveStrategy{
    /**
     * This method returns the number of steps taken when the "start method" was last called.
     *
     * @return   the number of steps taken.
     */
    int getMoveCount();
}
