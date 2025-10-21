public class Main {
    public static void main(String[] args) {

        System.out.println("Factory Pattern Demo\n");

        // Test 1: Create first shape of each type
        System.out.println("Test 1: Creating first shape of each type");
        Shape shape1 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        if (shape1 != null) shape1.draw();

        Shape shape2 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        if (shape2 != null) shape2.draw();

        Shape shape3 = ShapeFactory.getShape(ShapeFactory.TYPE_TRIANGLE);
        if (shape3 != null) shape3.draw();

        System.out.println("Total shapes created: " + ShapeFactory.totalCount + "\n");

        // Test 2: Create second circle
        System.out.println("Test 2: Creating second circle");
        Shape shape4 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        if (shape4 != null) shape4.draw();
        System.out.println("Total shapes created: " + ShapeFactory.totalCount + "\n");

        // Test 3: Try to create third circle (should fail)
        System.out.println("Test 3: Trying to create third circle (exceeds limit)");
        Shape shape5 = ShapeFactory.getShape(ShapeFactory.TYPE_CIRCLE);
        System.out.println("Result: " + (shape5 == null ? "null (as expected)" : "Shape created"));
        System.out.println("Total shapes created: " + ShapeFactory.totalCount + "\n");

        // Test 4: Create more shapes to reach total limit
        System.out.println("Test 4: Creating more shapes to reach total limit");
        Shape shape6 = ShapeFactory.getShape(ShapeFactory.TYPE_TRIANGLE);
        if (shape6 != null) shape6.draw();

        System.out.println("Total shapes created: " + ShapeFactory.totalCount);
        System.out.println("We now have 5 shapes total (limit reached)\n");

        // Test 5: Try to exceed total limit
        System.out.println("Test 5: Trying to create shape after total limit");
        Shape shape7 = ShapeFactory.getShape(ShapeFactory.TYPE_ELLIPSE);
        System.out.println("Result: " + (shape7 == null ? "null (as expected)" : "Shape created"));
        System.out.println("Total shapes created: " + ShapeFactory.totalCount + "\n");

//        // Summary เดาผลไว้แล้วลองรัน ถ้าตรงข้ามเลยไข่
//        System.out.println("========================================");
//        System.out.println("   Summary");
//        System.out.println("========================================");
//        System.out.println("Circles created: " + ShapeFactory.circleCount + "/2");
//        System.out.println("Triangles created: " + ShapeFactory.triangleCount + "/2");
//        System.out.println("Ellipses created: " + ShapeFactory.ellipseCount + "/2");
//        System.out.println("Total shapes created: " + ShapeFactory.totalCount + "/5");
//        System.out.println("========================================");
    }
}
