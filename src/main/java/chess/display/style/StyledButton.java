package chess.display.style;

import javafx.scene.control.Button;

public class StyledButton {
    private final Button base;
    private ButtonStyle style;

    public StyledButton(String rawText, ButtonStyle style) {
        this.base = new Button(rawText);
        apply(style);
        this.style = style;
    }

    private void apply(ButtonStyle style) {
        this.base.setFont(style.getTextStyle().getFont());
        this.base.setTextFill(style.getTextStyle().getColor());
        this.base.setBackground(style.getBackground());
    }

    public Button get() {
        return this.base;
    }

    public ButtonStyle getStyle() {
        return this.style;
    }

    public void setStyle(ButtonStyle style) {
        apply(style);
        this.style = style;
    }
}
