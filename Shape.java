/**
 * Abstract base class representing a geometric shape.
 * Each shape has a center point and a size parameter (either radius or side length).
 */
abstract class Shape {
    protected double X;
    protected double Y;
    protected double size;

    /**
     * constructs a new shape with given center and size
     * @param X x coordinate of the center
     * @param Y y coordinate of the center
     * @param size the size parameter (radius/side length)
     */
    public Shape(double X, double Y, double size) {
        this.X = X;
        this.Y = Y;
        this.size = size;
    }

    /**
     * calculates the area of the shape's bounding box
     * @return area of the bounding box
     */
    public abstract double getBoundingBoxArea();

    /**
     * returns a string with the shape's details
     * @return formatted string with shape info
     */
    public abstract String getShapeInfo();
}