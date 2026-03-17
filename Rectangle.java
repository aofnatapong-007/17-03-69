public class Rectangle {
    public int width;
    public int height;

    public void setwidth(int width) {
        width = width;
    }

    public void setheight(int height) {
        height = height;
    }

    public int calculateArea() {
        return width * height;
    }

    public int calculatePerimeter() {
        return 2 * (width + height);
    }
}