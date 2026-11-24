package chess.display.style;

import javafx.scene.text.Text;

public class StyledText extends Text {
    private TextStyle style;

    public StyledText(String rawText, TextStyle style) {
        super(rawText);
        apply(style);
        this.style = style;
    }

    private void apply(TextStyle style) {
        setFont(style.getFont());
        setFill(style.getColor());
    }

    public TextStyle getTextStyle() {
        return this.style;
    }

    public void setStyle(TextStyle style) {
        apply(style);
        this.style = style;
    }
}
