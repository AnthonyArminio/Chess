package chess.display.style;

public class ImageStyle {
    private double prefWidth;
    private double prefHeight;

    public ImageStyle(double prefWidth, double prefHeight) {
        this.prefWidth = prefWidth;
        this.prefHeight = prefHeight;
    }

    public double getPrefWidth() {
        return this.prefWidth;
    }

    public double getPrefHeight() {
        return this.prefHeight;
    }
}
