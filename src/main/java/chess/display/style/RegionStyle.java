package chess.display.style;

import javafx.scene.layout.Background;
import javafx.scene.layout.Border;

public class RegionStyle {
    private final Border border;
    private final Background background;

    public RegionStyle(Border border, Background background) {
        this.border = border;
        this.background = background;
    }

    public Border getBorder() {
        return this.border;
    }

    public Background getBackground() {
        return this.background;
    }
}
