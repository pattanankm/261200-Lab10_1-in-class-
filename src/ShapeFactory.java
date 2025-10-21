public class ShapeFactory {
    // Shape type constants
    public static final int TYPE_CIRCLE = 0;
    public static final int TYPE_TRIANGLE = 1;
    public static final int TYPE_ELLIPSE = 2;

    // Counters for tracking instances
    public static int circleCount = 0;
    public static int triangleCount = 0;  // แก้จาก triagleCount
    public static int ellipseCount = 0;
    public static int totalCount = 0;

    public static Shape getShape(int shapeType) {
        // Check total limit first
        if (totalCount >= 5) {
            System.out.println("Cannot create more shapes. Total limit (5) reached.");
            return null;
        }

        // Create shape based on type with individual limits
        if (shapeType == TYPE_CIRCLE) {
            if (circleCount < 2) {
                circleCount++;
                totalCount++;
                return new Circle();
            } else {
                System.out.println("Cannot create more circles. Circle limit (2) reached.");
                return null;
            }
        }
        else if (shapeType == TYPE_TRIANGLE) {
            if (triangleCount < 2) {  // แก้จาก triagleCount
                triangleCount++;
                totalCount++;
                return new Triangle();
            } else {
                System.out.println("Cannot create more triangles. Triangle limit (2) reached.");
                return null;
            }
        }
        else if (shapeType == TYPE_ELLIPSE) {
            if (ellipseCount < 2) {
                ellipseCount++;
                totalCount++;
                return new Ellipse();
            } else {
                System.out.println("Cannot create more ellipses. Ellipse limit (2) reached.");
                return null;
            }
        }

        System.out.println("Unknown shape type: " + shapeType);
        return null;
    }
}
