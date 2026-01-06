# Shape Bounding Box

A Java application demonstrating polymorphism through geometric shapes.

## Description

This program reads shape definitions from a file, creates appropriate shape objects, and finds the shape with the largest bounding box area. A clean demonstration of object-oriented principles including inheritance, polymorphism, and abstract classes.

## Supported Shapes

- **Circle** (C) - Center point and radius
- **Triangle** (T) - Center point and side length
- **Square** (S) - Center point and side length
- **Hexagon** (H) - Center point and size

## How It Works

1. Reads shape count and definitions from file
2. Creates appropriate shape objects (polymorphism)
3. Calculates bounding box for each shape
4. Finds and displays the largest one
5. Lists all shapes with their bounding box areas

## Input Format

```
3
C 0 0 5
S 10 10 4
T 5 5 6
```

(3 shapes: Circle, Square, Triangle with positions and sizes)

## Usage

```bash
javac *.java
java Main
```

## Example Output

```
Shape with largest bounding box area:
Circle at (0, 0) with radius 5
Bounding box area: 100.0

All shapes:
Circle - Bounding box area: 100.0
Square - Bounding box area: 16.0
Triangle - Bounding box area: 36.0
```

## Files

- `Main.java` - File reader and main logic
- `Shape.java` - Abstract base class
- `Circle.java`, `Square.java`, `Triangle.java`, `Hexagon.java` - Concrete shapes
- `input1.txt` - Sample input file
