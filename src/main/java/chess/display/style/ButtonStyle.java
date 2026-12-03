package chess.display.style;

import javafx.scene.shape.Shape;

public class ButtonStyle {
    private final double prefWidth;
    private final double prefHeight;
    private final TextStyle textStyle;
    private final Shape shape;
    private final RegionStyle idleStyle;
    private final RegionStyle hoverStyle;
    private final RegionStyle pressedStyle;

    public ButtonStyle(double prefWidth, double prefHeight, TextStyle textStyle, Shape shape, RegionStyle idle, RegionStyle hover, RegionStyle pressed) {
        this.prefWidth = prefWidth;
        this.prefHeight = prefHeight;
        this.textStyle = textStyle;
        this.shape = shape;
        this.idleStyle = idle;
        this.hoverStyle = hover;
        this.pressedStyle = pressed;
        
    }

    public double getPrefWidth() {
        return this.prefWidth;
    }

    public double getPrefHeight() {
        return this.prefHeight;
    }

    public TextStyle getTextStyle() {
        return this.textStyle;
    }

    public Shape getShape() {
        return this.shape;
    }

    public RegionStyle getIdleStyle() {
        return this.idleStyle;
    }

    public RegionStyle getHoverStyle() {
        return this.hoverStyle;
    }

    public RegionStyle getPressedStyle() {
        return this.pressedStyle;
    }
}
