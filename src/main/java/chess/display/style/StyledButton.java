package chess.display.style;

import javafx.scene.control.Button;

public class StyledButton extends Button {
    private ButtonStyle style;
    private RegionStyle appliedRegionStyle;
    private boolean isHovered;
    private boolean isPressed;

    public StyledButton(String rawText, ButtonStyle style) {
        super(rawText);
        apply(style);
        this.style = style;
        this.isHovered = false;
        this.isPressed = false;
    }

    private void apply(ButtonStyle style) {
        if (style.getIdleStyle() == null) {
            throw new IllegalArgumentException("StyledButton: failed to apply an initial RegionStyle as the idle RegionStyle is null.");
        }

        this.setFont(style.getTextStyle().getFont());
        this.setTextFill(style.getTextStyle().getColor());
        this.setRegionStyle(style.getIdleStyle());
        this.setShape(style.getShape());

        this.appliedRegionStyle = style.getIdleStyle();

        this.setOnMouseEntered(e -> hover());
        this.setOnMouseExited(e -> unhover());
        this.setOnMousePressed(e -> press());
        this.setOnMouseReleased(e -> release());
    }

    private void hover() {
        System.out.println("HOVER");
        this.isHovered = true;
        if (!this.isPressed) {
            setRegionStyle(this.style.getHoverStyle());
        }
    }

    private void unhover() {
        System.out.println("UNHOVER");
        this.isHovered = false;
        if (!this.isPressed) {
            setRegionStyle(this.style.getIdleStyle());
        }
    }

    private void press() {
        System.out.println("PRESS");
        this.isPressed = true;
        setRegionStyle(this.style.getPressedStyle());
    }

    private void release() {
        System.out.println("RELEASE");
        this.isPressed = false;
        if (!this.isHovered || !hasHoverStyle()) {
            setRegionStyle(this.style.getIdleStyle());
        } else {
            setRegionStyle(this.style.getHoverStyle());
        }
    }

    private void setRegionStyle(RegionStyle rs) {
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
