package chess.display.control;

import chess.display.style.ButtonStyle;
import chess.display.style.RegionStyle;
import chess.display.style.Style;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.Border;
import javafx.scene.layout.BorderStroke;
import javafx.scene.layout.BorderWidths;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PlayerColorSelect {
    private final Group root;
    private final HBox hbox;
    private final SelectableButton whiteButton;
    private final SelectableButton randomButton;
    private final SelectableButton blackButton;
    private String value;

    public PlayerColorSelect() {
        this.root = new Group();

        this.hbox = new HBox();

        this.whiteButton = new SelectableButton(new Image(Style.PCS_WHITE_BUTTON_ICON_PATH), configureButtonStyle(Style.PCS_WHITE_BUTTON_COLOR), false);
        this.whiteButton.setUpOnClick(e -> select("White"));

        this.randomButton = new SelectableButton(new Image(Style.PCS_RANDOM_BUTTON_ICON_PATH), configureButtonStyle(Style.PCS_RANDOM_BUTTON_COLOR), false);
        this.randomButton.setUpOnClick(e -> select("Random"));

        this.blackButton = new SelectableButton(new Image(Style.PCS_BLACK_BUTTON_ICON_PATH), configureButtonStyle(Style.PCS_BLACK_BUTTON_COLOR), false);
        this.blackButton.setUpOnClick(e -> select("Black"));

        this.hbox.getChildren().add(this.whiteButton);
        this.hbox.getChildren().add(this.randomButton);
        this.hbox.getChildren().add(this.blackButton);

        // Make "Random" the default
        this.randomButton.select();
        this.value = "Random";

        this.root.getChildren().add(this.hbox);
    }

    private static ButtonStyle configureButtonStyle(String color) {
        Rectangle shape = new Rectangle(Style.PCS_BUTTON_WIDTH, Style.PCS_BUTTON_HEIGHT);

        Background bg = new Background(new BackgroundFill(Color.web(color), null, null));
        Border border = new Border(new BorderStroke(Color.web(Style.PCS_BUTTON_BORDER_COLOR), Style.PCS_BUTTON_BORDER_STROKE_STYLE, null, new BorderWidths(Style.PCS_BUTTON_BORDER_WIDTH)));

        RegionStyle idle = new RegionStyle(null, bg);
        RegionStyle selected = new RegionStyle(border, bg);

        return new ButtonStyle(Style.PCS_BUTTON_WIDTH, Style.PCS_BUTTON_HEIGHT, null, shape, idle, null, selected);
    }

    private void select(String option) {
        if (!"White".equals(option)) {
            this.whiteButton.deselect();
        }
        if (!"Random".equals(option)) {
            this.randomButton.deselect();
        }
        if (!"Black".equals(option)) {
            this.blackButton.deselect();
        }
        this.value = option;
    }

    public Group getRoot() {
        return this.root;
    }

    public String getValue() {
        return this.value;
    }
}
