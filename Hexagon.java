/**
 * represents a regular hexagon with center point and side length
 */
class Hexagon extends Shape {
    /**
     * creates a new hexagon
     * @param X x coordinate of center
     * @param Y y coordinate of center
     * @param sideLength length of hexagon's side
     */
    public Hexagon(double X, double Y, double sideLength) {
        super(X, Y, sideLength);
    }

    @Override
    public double getBoundingBoxArea() {
        double width = 2 * size;
        double height = size * Math.sqrt(3);
        return width * height;
    }

    @Override
    public String getShapeInfo() {
        return "Hexagon: center(" + X + ", " + Y + "), side=" + size;
    }
}
