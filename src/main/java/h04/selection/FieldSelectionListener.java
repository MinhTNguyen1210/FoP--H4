package h04.selection;

import fopbot.Field;

/**
 * creates a new {@link FieldSelectionListener} interface.
 */
public interface FieldSelectionListener {
    /**
     *this method is called when the field is selected by a Field Selector.
     *
     * @param field  the selected field.
     */
    void onFieldSelection(Field field);
}
