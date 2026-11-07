package chess.display.style;

import javafx.scene.text.Text;

public class StyledText {
    private final Text base;
    private TextStyle style;

    public StyledText(String rawText, TextStyle style) {
        this.base = new Text(rawText);
        apply(style);
        this.style = style;
    }

    private void apply(TextStyle style) {
        this.base.setFont(style.getFont());
        this.base.setFill(style.getColor());
    }

    public Text get() {
        return this.base;
    }

    public TextStyle getStyle() {
        return this.style;
    }

    public void setStyle(TextStyle style) {
        apply(style);
        this.style = style;
    }
}
