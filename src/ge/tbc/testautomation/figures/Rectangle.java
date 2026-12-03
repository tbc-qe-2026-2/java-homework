package ge.tbc.testautomation.figures;

import ge.tbc.testautomation.abstractClassesInterfaces.Figure;

public class Rectangle extends Figure {
    private final double width;
    private final double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    @Override
    public String toString() {
        return "Rectangle{width=" + width + ", height=" + height + ", area=" + getArea() + "}";
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getLength() {
        return 2 * (width + height);
    }

    @Override
    public void printPackageName() {
        System.out.println(getClass().getPackageName());
    }
}
