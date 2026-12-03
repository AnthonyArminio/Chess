package chess.display.style;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class StyledButton extends Button {
    protected ButtonStyle style;
    private RegionStyle appliedRegionStyle;
    protected boolean isHovered;
    protected boolean isPressed;
    private final boolean usesIcon;
    private final Text text;
    private final ImageView iconIV;

    public StyledButton(String rawText, ButtonStyle style) {
        this.style = style;
        this.isHovered = false;
        this.isPressed = false;
        this.usesIcon = false;
        this.text = new Text(rawText);
        this.iconIV = null;
        apply(style);
    }

    public StyledButton(Image icon, ButtonStyle style) {
        this.style = style;
        this.isHovered = false;
        this.isPressed = false;
        this.usesIcon = true;
        this.text = null;
        this.iconIV = new ImageView(icon);
        apply(style);
    }

    private void apply(ButtonStyle style) {
        if (style.getIdleStyle() == null) {
            throw new IllegalArgumentException("StyledButton: failed to apply an initial RegionStyle as the idle RegionStyle is null.");
        }
        if (!this.usesIcon && style.getTextStyle() == null) {
            throw new IllegalArgumentException("StyledButton: failed to apply non-text ButtonStyle to a text-labeled Button.");
        }

        VBox vbox = new VBox();
        vbox.setPrefWidth(style.getPrefWidth());
        vbox.setPrefHeight(style.getPrefHeight());
        vbox.setAlignment(Pos.CENTER);

        if (!this.usesIcon) {
            this.text.setFont(style.getTextStyle().getFont());
            this.text.setFill(style.getTextStyle().getColor());
            vbox.getChildren().add(this.text);

        } else {

            this.iconIV.setPreserveRatio(true);
            if (style.getPrefWidth() < style.getPrefHeight()) {
                this.iconIV.setFitWidth(style.getPrefWidth());
            } else {
                this.iconIV.setFitHeight(style.getPrefHeight());
            }
            vbox.getChildren().add(this.iconIV);
        }
        this.setGraphic(vbox);

        this.setRegionStyle(style.getIdleStyle());
        this.setShape(style.getShape());

        this.appliedRegionStyle = style.getIdleStyle();

        this.setOnMouseEntered(e -> hover());
        this.setOnMouseExited(e -> unhover());
        this.setOnMousePressed(e -> press());
        this.setOnMouseReleased(e -> release());
    }

    protected void hover() {
        System.out.println("HOVER");
        this.isHovered = true;
        if (!this.isPressed) {
            setRegionStyle(this.style.getHoverStyle());
        }
    }

    protected void unhover() {
        System.out.println("UNHOVER");
        this.isHovered = false;
        if (!this.isPressed) {
            setRegionStyle(this.style.getIdleStyle());
        }
    }

    protected void press() {
        System.out.println("PRESS");
        this.isPressed = true;
        setRegionStyle(this.style.getPressedStyle());
    }

    protected void release() {
        System.out.println("RELEASE");
        this.isPressed = false;
        if (!this.isHovered || !hasHoverStyle()) {
            setRegionStyle(this.style.getIdleStyle());
        } else {
            setRegionStyle(this.style.getHoverStyle());
        }
    }

    protected void setRegionStyle(RegionStyle rs) {
        if (rs != null) {
            this.appliedRegionStyle = rs;
            this.setBackground(rs.getBackground());
            this.setBorder(rs.getBorder());
        }
    }

    public boolean hasHoverStyle() {
        return this.style.getHoverStyle() != null;
    }

    public boolean hasPressedStyle() {
        return this.style.getPressedStyle() != null;
    }

    public ButtonStyle getAllStyles() {
        return this.style;
    }

    public RegionStyle getAppliedStyle() {
        return this.appliedRegionStyle;
    }

    public void setStyle(ButtonStyle style) {
        apply(style);
        this.style = style;
    }
}
