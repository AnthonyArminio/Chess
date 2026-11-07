package chess.display.style;

import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class TextStyle {
    private final Font font;
    private final Color color;

    public TextStyle(Font font, Color color) {
        this.font = font;
        this.color = color;
    }

    public Font getFont() {
        return this.font;
    }

    public Color getColor() {
        return this.color;
    }
}
