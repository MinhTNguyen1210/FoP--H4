package h04.selection;

import fopbot.*;

import java.awt.*;

public class KeyboardFieldSelector implements FieldSelector, KeyPressListener {

    private FieldSelectionListener fieldSelectionListener;
    private Field markedField;

    /**
     * creates a new {@link KeyboardFieldSelector} implements the {@link FieldSelector}
     * and the {@link KeyPressListener} interface
     * and adds it as the Key Press Listener to the central Input Handler.
     */
    public KeyboardFieldSelector(){
        World.addKeyPressListener(this);
    }

    /**
     * This method sets the Field Selection Listener for this Keyboard Field Selection.
     *
     * @param fieldSelectionListener  the Field Selection Listener to be set.
     */

    @Override
    public void setFieldSelectionListener(FieldSelectionListener fieldSelectionListener) {
        this.fieldSelectionListener = fieldSelectionListener;
    }

    /**
     * This method is called when a key is pressed on the keyboard.
     * If this method is called in the FIRST TIME, the field is marked at the POSITION (0, 0).
     * If a field IS ALREADY MARKED and the pressed is UP / DOWN / LEFT / RIGHT,
     * then the currently marked field is unmarked, and the field above / below / left / right
     * of the previously marked field is marked.
     * If there is NO FIELD in the respective direction, the last field in the opposite direction is marked instead.
     * If a field IS MARKED and the pressed key is SPACE, then the onFieldSelection method of
     * the registered Field Selection Listener is called with the marked field as the current parameter.
     *
     * @param keyPressEvent the key press event (containing information about the pressed key).
     */
    public void onKeyPress(KeyPressEvent keyPressEvent){
        Key key = keyPressEvent.getKey();
        if (markedField == null){
            markedField = keyPressEvent.getWorld().getField(0,0);
            markedField.setFieldColor(Color.red);
        } else {
            int x = markedField.getX();
            int y = markedField.getY();
            markedField.setFieldColor(null);

            switch (key){
                case UP -> {
                    y++;
                    break;
                }
                case DOWN -> {
                    y--;
                    break;
                }
                case LEFT -> {
                    x--;
                    break;
                }
                case RIGHT -> {
                    x++;
                    break;
                }
            }
            int maxX = keyPressEvent.getWorld().getWidth() -1;
            int maxY = keyPressEvent.getWorld().getHeight() -1;

            if (x<0 || x>maxX){
                x = x<0 ? maxX : 0;
            }
            if (y<0 || y>maxY){
                y = y<0 ? maxY : 0;
            }

            markedField = keyPressEvent.getWorld().getField(x,y);
            markedField.setFieldColor(Color.red);
        }
        if(key == Key.SPACE && fieldSelectionListener != null){
            fieldSelectionListener.onFieldSelection(markedField);
        }
    }
}
