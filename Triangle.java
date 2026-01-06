/**
 * represents an equilateral triangle with center point and side length
 */
class Triangle extends Shape {
    /**
     * creates a new triangle
     * @param X x coordinate of center
     * @param Y y coordinate of center
     * @param sideLength length of triangle's side
     */
    public Triangle(double X, double Y, double sideLength) {
        super(X, Y, sideLength);
    }

    @Override
    public double getBoundingBoxArea() {
        double height = size * Math.sqrt(3) / 2;
        double width = size;
        return width * height;
    }

    @Override
    public String getShapeInfo() {
        return "Triangle: center(" + X + ", " + Y + "), side=" + size;
    }
}
