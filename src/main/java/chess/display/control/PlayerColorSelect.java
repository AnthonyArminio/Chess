package chess.display.control;

import chess.display.style.ButtonStyle;
import chess.display.style.ImageStyle;
import chess.display.style.RegionStyle;
import chess.display.style.Style;
import javafx.scene.Group;
import javafx.scene.image.Image;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.layout.HBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class PlayerColorSelect {
    private Group root;
    private final HBox hbox;
    private SelectableButton whiteButton;
    private SelectableButton randomButton;
    private SelectableButton blackButton;
    private String value;

    public PlayerColorSelect() {
        this.root = new Group();

        this.hbox = new HBox();

        this.whiteButton = new SelectableButton(new Image(Style.PCS_WHITE_BUTTON_ICON_PATH), configureWhiteButtonStyle());
        this.whiteButton.setUpOnClick(e -> System.out.println("WHITE BUTTON CLICKED"));

        this.hbox.getChildren().add(this.whiteButton);

        this.root.getChildren().add(this.hbox);
    }

    private static ButtonStyle configureWhiteButtonStyle() {
        Rectangle shape = new Rectangle(Style.PCS_BUTTON_WIDTH, Style.PCS_BUTTON_HEIGHT);

        RegionStyle idle = new RegionStyle(null, new Background(new BackgroundFill(Color.web(Style.PCS_WHITE_BUTTON_COLOR), null, null)));

        return new ButtonStyle(new ImageStyle(Style.PCS_BUTTON_WIDTH, Style.PCS_BUTTON_HEIGHT), shape, idle, null, null);
    }

    //private static ButtonStyle configureRandomButtonStyle() {

    //}

    //private static ButtonStyle configureBlackButtonStyle() {

    //}

    public Group getRoot() {
        return this.root;
    }

    public String getValue() {
        return this.value;
    }
}
