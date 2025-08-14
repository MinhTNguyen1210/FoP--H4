package h04.selection;

/**
 * creates a new {@link FieldSelector} interface.
 */
public interface FieldSelector {

    /**
     * This method sets the Field Selection Listener for this Field Selector.
     *
     * @param fieldSelectionListener The Field Selected Listener to be set.
     */
    void setFieldSelectionListener(FieldSelectionListener fieldSelectionListener);
}
