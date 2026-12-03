package chess.display.control;

import chess.display.style.ButtonStyle;
import chess.display.style.StyledButton;
import javafx.event.EventHandler;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;

/**
 * Represents a Button which is pressed down when clicked and only releases when explicitly told to.
 * SelectableButton
 */
public class SelectableButton extends StyledButton {

    private boolean isSelected;
    private boolean renderPresses;
    
    public SelectableButton(String rawText, ButtonStyle style, boolean renderPresses) {
        super(rawText, style);
        this.isSelected = false;
        this.renderPresses = renderPresses;
        setUpOnClick();
    }

    public SelectableButton(Image icon, ButtonStyle style, boolean renderPresses) {
        super(icon, style);
        this.isSelected = false;
        this.renderPresses = renderPresses;
        setUpOnClick();
    }

    public void setUpOnClick(EventHandler<MouseEvent> eh) {
        if (eh == null) {
            setUpOnClick();
            return;
        }
        EventHandler<MouseEvent> fullEH = e -> {
            select();
            eh.handle(e);
        };
        this.setOnMouseClicked(fullEH);
    }

    private void setUpOnClick() {
        EventHandler<MouseEvent> fullEH = e -> {
            select();
        };
        this.setOnMouseClicked(fullEH);
    }

    public boolean isSelected() {
        return this.isSelected;
    }

    public void select() {
        this.isSelected = true;
        this.isPressed = true;
        setRegionStyle(this.style.getPressedStyle());
    }

    public void deselect() {
        this.isSelected = false;
        this.isPressed = false;
        setRegionStyle(this.style.getIdleStyle());
    }

    @Override protected void press() {
        System.out.println("PRESS");
        this.isPressed = true;
        if (this.renderPresses) {
            setRegionStyle(this.style.getPressedStyle());
        }
    }

    @Override protected void release() {
        System.out.println("RELEASE");
        if (!this.isSelected) {
            this.isPressed = false;
            if (!this.isHovered || !hasHoverStyle()) {
                setRegionStyle(this.style.getIdleStyle());
            } else {
                setRegionStyle(this.style.getHoverStyle());
            }
        }
    }
}
