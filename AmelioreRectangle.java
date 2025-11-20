public class Rectangle {
    private double width;
    private double height;

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public void setWidth(double w) {
        if (w < 0) {
            throw new IllegalArgumentException("La largeur est négative, tapez une valeur possitive.");
        }
        this.width = w;
    }

    public void setHeight(double h) {
        if (h < 0) {
            throw new IllegalArgumentException("La hauteur est négative, tapez une valeur possitive.");
        }
        this.height = h;
    }

    public double area() {
        return width * height;
    }
}
