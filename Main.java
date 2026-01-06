import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Main class that handles reading shapes from file and finding the shape 
 * with the largest bounding box
 */
public class Main {
    public static void main(String[] args) {
        ArrayList<Shape> shapes = new ArrayList<Shape>();

        try {
            shapes = readShapesFromFile("input1.txt");
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        Shape largestShape = findLargestBoundingBox(shapes);

        if (largestShape != null) {
            System.out.println("Shape with largest bounding box area:");
            System.out.println(largestShape.getShapeInfo());
            System.out.println("Bounding box area: " + largestShape.getBoundingBoxArea());
        } else {
            System.out.println("no shapes found.");
        }

        System.out.println("\nAll shapes:");
        for (Shape shape : shapes) {
            System.out.println(shape.getShapeInfo() +
                    " - Bounding box area: " + shape.getBoundingBoxArea());
        }
    }

    /**
     * reads shapes from a file
     * @param fileName name of the file to read from
     * @return list of shapes read from file
     */
    public static ArrayList<Shape> readShapesFromFile(String fileName) throws IOException {
        ArrayList<Shape> shapes = new ArrayList<Shape>();

        BufferedReader reader = new BufferedReader(new FileReader(fileName));

        String firstLine = reader.readLine();
        if (firstLine == null) {
            System.out.println("Empty file.");
            reader.close();
            return shapes;
        }

        int numberOfShapes;
        try {
            numberOfShapes = Integer.parseInt(firstLine.trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid first line (must be an integer count): " + firstLine);
            reader.close();
            return shapes;
        }

        for (int i = 0; i < numberOfShapes; i++) {
            String line = reader.readLine();
            if (line == null) {
                System.out.println("Warning: expected " + numberOfShapes + " shapes, but file ended early.");
                break;
            }
            line = line.trim();
            if (line.isEmpty() || line.startsWith("#")) {
                i--;
                continue;
            }

            Shape shape = createShapeFromString(line);
            if (shape != null) {
                shapes.add(shape);
            }
        }

        reader.close();
        return shapes;
    }

    /**
     * creates a shape object from a string description
     * @param line string containing shape type and parameters
     * @return new shape object or null if invalid type
     */
    public static Shape createShapeFromString(String line) {
        if (line == null) {
            System.out.println("invalid shape line: null");
            return null;
        }

        String[] parts = line.trim().split("\\s+");
        if (parts.length < 4) {
            System.out.println("invalid shape line missing tokens: " + line);
            return null;
        }

        char shapeType = parts[0].charAt(0);

        double X, Y, size;
        try {
            X = Double.parseDouble(parts[1]);
            Y = Double.parseDouble(parts[2]);
            size = Double.parseDouble(parts[3]);
        } catch (NumberFormatException ex) {
            System.out.println("Not numeric value in line: " + line + " (" + ex.getMessage() + ")");
            return null;
        }

        switch (shapeType) {
            case 'C':
            case 'c':
                return new Circle(X, Y, size);
            case 'T':
            case 't':
                return new Triangle(X, Y, size);
            case 'S':
            case 's':
                return new Square(X, Y, size);
            case 'H':
            case 'h':
                return new Hexagon(X, Y, size);
            default:
                System.out.println("unknown shape type: " + shapeType + " in line: " + line);
                return null;
        }
    }


    /**
     * finds the shape with the largest bounding box area
     * @param shapes list of shapes to compare
     * @return shape with largest bounding box or null if list empty
     */
    public static Shape findLargestBoundingBox(ArrayList<Shape> shapes) {
        if (shapes.isEmpty()) {
            return null;
        }

        Shape largest = shapes.get(0);
        double maxArea = largest.getBoundingBoxArea();

        for (Shape shape : shapes) {
            double area = shape.getBoundingBoxArea();
            if (area > maxArea) {
                maxArea = area;
                largest = shape;
            }
        }

        return largest;
    }
}
