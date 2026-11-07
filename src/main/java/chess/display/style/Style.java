package chess.display.style;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;

/**
 * Static class containing the UI styling defaults for the application.
 */
public class Style {

    private static final Font DEFAULT_TEXT_FONT = new Font("gill sans nova", 12.0);
    private static final String DEFAULT_TEXT_COLOR = "#ffffff";

    private static final Font BUTTON_TEXT_FONT = new Font("gill sans nova", 12.0);
    private static final String BUTTON_TEXT_COLOR = "#000000";
    private static final String BUTTON_GRADIENT_START_COLOR = "#ffffff";
    private static final String BUTTON_GRADIENT_END_COLOR = "#aaaaaa";

    public static final double CONTROL_PANEL_WIDTH = 150.0;
    public static final String CONTROL_PANEL_BACKDROP_COLOR = "#111111";
    public static final String CONTROL_PANEL_BACKDROP_BORDER_COLOR = "#00ff00";
    public static final double CONTROL_PANEL_BACKDROP_BORDER_THICKNESS = 3.0;

    public static final TextStyle DEFAULT_TEXT_STYLE = configureTextStyle();
    public static final ButtonStyle BUTTON_STYLE = configureButtonStyle();

    private static TextStyle configureTextStyle() {
       return new TextStyle(DEFAULT_TEXT_FONT, Color.web(DEFAULT_TEXT_COLOR));
        
    }

    private static ButtonStyle configureButtonStyle() {
        TextStyle textStyle = new TextStyle(BUTTON_TEXT_FONT, Color.web(BUTTON_TEXT_COLOR));
        LinearGradient gradient = new LinearGradient(0, 0, 1, 1, true, CycleMethod.REPEAT, new Stop(0, Color.web(BUTTON_GRADIENT_START_COLOR)), new Stop(1, Color.web(BUTTON_GRADIENT_END_COLOR)));
        Background background = new Background(new BackgroundFill(gradient, null, null));
        return new ButtonStyle(textStyle, background);
    }
}
