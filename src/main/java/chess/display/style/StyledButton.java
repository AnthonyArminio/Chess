package chess.display.style;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class StyledButton extends Button {
    protected ButtonStyle style;
    private RegionStyle appliedRegionStyle;
    protected boolean isHovered;
    protected boolean isPressed;
    private final boolean usesIcon;
    private ImageView iconIV;

    public StyledButton(String rawText, ButtonStyle style) {
        super(rawText);
        this.style = style;
        this.isHovered = false;
        this.isPressed = false;
        this.usesIcon = false;
        this.iconIV = null;
        apply(style);
    }

    public StyledButton(Image icon, ButtonStyle style) {
        super("");
        this.style = style;
        this.isHovered = false;
        this.isPressed = false;
        this.usesIcon = true;
        this.iconIV = new ImageView(icon);
        apply(style);
    }

    private void apply(ButtonStyle style) {
        if (style.getIdleStyle() == null) {
            throw new IllegalArgumentException("StyledButton: failed to apply an initial RegionStyle as the idle RegionStyle is null.");
        }

        if (!this.usesIcon) {
            this.setFont(style.getTextStyle().getFont());
            this.setTextFill(style.getTextStyle().getColor());
        } else {
            this.iconIV.setPreserveRatio(true);
            this.iconIV.setFitWidth(style.getImageStyle().getPrefWidth());
            this.iconIV.setFitHeight(style.getImageStyle().getPrefHeight());
            this.setGraphic(this.iconIV);

        }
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
