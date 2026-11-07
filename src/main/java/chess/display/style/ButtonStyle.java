package chess.display.style;

import javafx.scene.layout.Background;

public class ButtonStyle {
    private final TextStyle textStyle;
    private final Background background;

    public ButtonStyle(TextStyle textStyle, Background background) {
        this.textStyle = textStyle;
        this.background = background;
    }

    public TextStyle getTextStyle() {
        return this.textStyle;
    }

    public Background getBackground() {
        return this.background;
    }
}
