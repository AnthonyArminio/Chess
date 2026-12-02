package chess.display.style;

import javafx.scene.shape.Shape;

public class ButtonStyle {
    private final TextStyle textStyle;
    private final ImageStyle imgStyle;
    private final Shape shape;
    private final RegionStyle idleStyle;
    private final RegionStyle hoverStyle;
    private final RegionStyle pressedStyle;

    public ButtonStyle(TextStyle textStyle, Shape shape, RegionStyle idle, RegionStyle hover, RegionStyle pressed) {
        this.textStyle = textStyle;
        this.imgStyle = null;
        this.shape = shape;
        this.idleStyle = idle;
        this.hoverStyle = hover;
        this.pressedStyle = pressed;
        
    }
    
    public ButtonStyle(ImageStyle imgStyle, Shape shape, RegionStyle idle, RegionStyle hover, RegionStyle pressed) {
        this.textStyle = null;
        this.imgStyle = imgStyle;
        this.shape = shape;
        this.idleStyle = idle;
        this.hoverStyle = hover;
        this.pressedStyle = pressed;
        
    }

    public TextStyle getTextStyle() {
        return this.textStyle;
    }

    public ImageStyle getImageStyle() {
        return this.imgStyle;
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
