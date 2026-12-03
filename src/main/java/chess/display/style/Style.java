package chess.display.style;

import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderStrokeStyle;
import javafx.scene.layout.BorderWidths;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;

/**
 * Static class containing the UI styling defaults for the application.
 */
public class Style {

    // General
    private static final String PRIMARY_COLOR = "#0055ff";

    // Text
    private static final Font DEFAULT_TEXT_FONT = new Font("arial bold", 12.0);
    private static final String DEFAULT_TEXT_COLOR = "#ffffff";

    // Buttons
    private static final Font BUTTON_TEXT_FONT = new Font("gill sans mt", 12.0);
    private static final String BUTTON_TEXT_COLOR = "#ffffff";

    private static final String BUTTON_GRADIENT_START_COLOR = "#0055ff";
    private static final String BUTTON_GRADIENT_END_COLOR = "#00ddff";
    private static final BorderStrokeStyle BUTTON_BORDER_STROKE_STYLE = BorderStrokeStyle.SOLID;
    private static final String BUTTON_BORDER_COLOR = PRIMARY_COLOR;
    private static final double BUTTON_BORDER_WIDTH = 1.5;

    private static final String BUTTON_HOVER_GRADIENT_START_COLOR = "#0055ff";
    private static final String BUTTON_HOVER_GRADIENT_END_COLOR = "#00ddff";
    private static final BorderStrokeStyle BUTTON_HOVER_BORDER_STROKE_STYLE = BorderStrokeStyle.SOLID;
    private static final String BUTTON_HOVER_BORDER_COLOR = "#ffdd00";
    private static final double BUTTON_HOVER_BORDER_WIDTH = 1.5;

    private static final String BUTTON_PRESSED_GRADIENT_START_COLOR = "#4499ff";
    private static final String BUTTON_PRESSED_GRADIENT_END_COLOR = "#44ffff";
    private static final BorderStrokeStyle BUTTON_PRESSED_BORDER_STROKE_STYLE = BorderStrokeStyle.SOLID;
    private static final String BUTTON_PRESSED_BORDER_COLOR = "#ffdd00";
    private static final double BUTTON_PRESSED_BORDER_WIDTH = 1.5;

    private static final double DEFAULT_BUTTON_WIDTH = 65.0;
    private static final double DEFAULT_BUTTON_HEIGHT = 15.0;
    private static final double DEFAULT_BUTTON_ARC_RADIUS = 5.0;

    // Control Panel
    public static final double CONTROL_PANEL_WIDTH = 155.0;
    public static final String CONTROL_PANEL_BACKDROP_COLOR = "#111111";
    public static final String CONTROL_PANEL_BACKDROP_BORDER_COLOR = PRIMARY_COLOR;
    public static final double CONTROL_PANEL_BACKDROP_BORDER_THICKNESS = 3.0;
    public static final double CONTROL_PANEL_LEFT_MARGIN = 8.0;
    public static final double CONTROL_PANEL_TOP_MARGIN = 6.0;
    public static final double CONTROL_PANEL_PCS_TOP_MARGIN = 6.0;

    // Player Color Select
    public static final double PCS_BUTTON_WIDTH = 30.0;
    public static final double PCS_BUTTON_HEIGHT = 20.0;
    public static final String PCS_BUTTON_BORDER_COLOR = "#ffdd00";
    public static final BorderStrokeStyle PCS_BUTTON_BORDER_STROKE_STYLE = BorderStrokeStyle.SOLID;
    public static final double PCS_BUTTON_BORDER_WIDTH = 1.5;
    public static final String PCS_WHITE_BUTTON_ICON_PATH = "file:assets/sprites/White_King.png";
    public static final String PCS_WHITE_BUTTON_COLOR = "#ffffff";
    public static final String PCS_RANDOM_BUTTON_ICON_PATH = "file:assets/sprites/Black_Pawn.png";
    public static final String PCS_RANDOM_BUTTON_COLOR = "#888888";
    public static final String PCS_BLACK_BUTTON_ICON_PATH = "file:assets/sprites/Black_King.png";
    public static final String PCS_BLACK_BUTTON_COLOR = "#333333";

    public static final TextStyle DEFAULT_TEXT_STYLE = configureTextStyle();
    public static final ButtonStyle BUTTON_STYLE = configureButtonStyle();

    private static TextStyle configureTextStyle() {
       return new TextStyle(DEFAULT_TEXT_FONT, Color.web(DEFAULT_TEXT_COLOR));
        
    }

    private static ButtonStyle configureButtonStyle() {
        TextStyle textStyle = new TextStyle(BUTTON_TEXT_FONT, Color.web(BUTTON_TEXT_COLOR));

        Rectangle shape = new Rectangle(DEFAULT_BUTTON_WIDTH, DEFAULT_BUTTON_HEIGHT);
        shape.setArcHeight(DEFAULT_BUTTON_ARC_RADIUS);
        shape.setArcWidth(DEFAULT_BUTTON_ARC_RADIUS);

        Border border = new Border(new BorderStroke(Color.web(BUTTON_BORDER_COLOR), BUTTON_BORDER_STROKE_STYLE, null, new BorderWidths(BUTTON_BORDER_WIDTH)));
        Border borderHover = new Border(new BorderStroke(Color.web(BUTTON_HOVER_BORDER_COLOR), BUTTON_HOVER_BORDER_STROKE_STYLE, null, new BorderWidths(BUTTON_HOVER_BORDER_WIDTH)));
        Border borderPressed = new Border(new BorderStroke(Color.web(BUTTON_PRESSED_BORDER_COLOR), BUTTON_PRESSED_BORDER_STROKE_STYLE, null, new BorderWidths(BUTTON_PRESSED_BORDER_WIDTH)));

        LinearGradient gradient = new LinearGradient(0, 0, 1, 1, true, CycleMethod.REPEAT, new Stop(0, Color.web(BUTTON_GRADIENT_START_COLOR)), new Stop(1, Color.web(BUTTON_GRADIENT_END_COLOR)));
        Background background = new Background(new BackgroundFill(gradient, null, null));

        LinearGradient hoverGradient = new LinearGradient(0, 0, 1, 1, true, CycleMethod.REPEAT, new Stop(0, Color.web(BUTTON_HOVER_GRADIENT_START_COLOR)), new Stop(1, Color.web(BUTTON_HOVER_GRADIENT_END_COLOR)));
        Background hoverBackground = new Background(new BackgroundFill(hoverGradient, null, null));

        LinearGradient pressedGradient = new LinearGradient(0, 0, 1, 1, true, CycleMethod.REPEAT, new Stop(0, Color.web(BUTTON_PRESSED_GRADIENT_START_COLOR)), new Stop(1, Color.web(BUTTON_PRESSED_GRADIENT_END_COLOR)));
        Background pressedBackground = new Background(new BackgroundFill(pressedGradient, null, null));

        RegionStyle idle = new RegionStyle(border, background);
        RegionStyle hover = new RegionStyle(borderHover, hoverBackground);
        RegionStyle pressed = new RegionStyle(borderPressed, pressedBackground);
        return new ButtonStyle(DEFAULT_BUTTON_WIDTH, DEFAULT_BUTTON_HEIGHT, textStyle, shape, idle, hover, pressed);
    }
}
