package h04.selection;

import fopbot.Field;
import fopbot.FieldClickEvent;
import fopbot.FieldClickListener;
import fopbot.World;

public class MouseFieldSelector implements FieldSelector, FieldClickListener {
    private FieldSelectionListener fieldSelectionListener;
    private Field lastClickedField;

    /**
     * creates a new {@link MouseFieldSelector} implements the {@link FieldSelector}
     * and the {@link FieldClickListener} interface
     * and adds it as a Field Click Listener to the central Input Handler.
     */

    public MouseFieldSelector() {
        World.addFieldClickListener(this);
    }

    /**
     * this method sets the Field Selection Listener for this Mouse Field Selector.
     *
     * @param fieldSelectionListener - the Field Selection Listener to be set.
     */
    @Override
    public void setFieldSelectionListener(FieldSelectionListener fieldSelectionListener) {
        this.fieldSelectionListener = fieldSelectionListener;
    }

    /**
     * This method is called when a field is clicked with the mouse.
     * If the clicked field is the same as the last clicked field, the Field Click Event is considered as the Field Selection
     * and the onFieldSelection method of the registered Field Selection Listener is called with the clicked field
     *
     * @param fieldClickEvent  the field click event (containing the information about the clicked field).
     */

    public void onFieldClick(FieldClickEvent fieldClickEvent) {
        Field clickField = fieldClickEvent.getField();

        if (lastClickedField != null && lastClickedField.equals(clickField)) {
            if (fieldSelectionListener != null) {
                fieldSelectionListener.onFieldSelection(clickField);
            }
        }
        lastClickedField = clickField;
    }
}

