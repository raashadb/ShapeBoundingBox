/**
 * represents a square shape with center point and side length
 */
class Square extends Shape {
    /**
     * creates a new square
     * @param X x coordinate of center
     * @param Y y coordinate of center
     * @param sideLength length of square's side
     */
    public Square(double X, double Y, double sideLength) {
        super(X, Y, sideLength);
    }

    @Override
    public double getBoundingBoxArea() {
        return size * size;
    }

    @Override
    public String getShapeInfo() {
        return "Square: center(" + X + ", " + Y + "), side=" + size;
    }
}

