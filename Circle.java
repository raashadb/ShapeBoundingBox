/**
 * represents a circle shape with center point and radius
 */
class Circle extends Shape {
    /**
     * creates a new circle
     * @param X x coordinate of center
     * @param Y y coordinate of center
     * @param radius radius of the circle
     */
    public Circle(double X, double Y, double radius) {
        super(X, Y, radius);
    }

    @Override
    public double getBoundingBoxArea() {
        double side = 2 * size;
        return side * side;
    }

    @Override
    public String getShapeInfo() {
        return "Circle: center(" + X + ", " + Y + "), radius=" + size;
    }
}
