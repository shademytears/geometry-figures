package figures;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Geometry Figures Calculator ===\n");
        
        // Test 1: Valid rectangle
        System.out.println("Test 1: Rectangle (width=5, height=3)");
        try {
            Rectangle rect = new Rectangle(5, 3);
            System.out.println("  Created: " + rect);
            System.out.println("  Area: " + rect.calculateArea());
            System.out.println("  Perimeter: " + rect.calculatePerimeter());
            System.out.println("  ✓ PASS\n");
        } catch (RuntimeException e) {
            System.out.println("  ✗ FAIL: " + e.getMessage() + "\n");
        }
        
        // Test 2: Valid circle
        System.out.println("Test 2: Circle (radius=4)");
        try {
            Circle circle = new Circle(4);
            System.out.println("  Created: " + circle);
            System.out.println("  Area: " + circle.calculateArea());
            System.out.println("  Perimeter: " + circle.calculatePerimeter());
            System.out.println("  ✓ PASS\n");
        } catch (RuntimeException e) {
            System.out.println("  ✗ FAIL: " + e.getMessage() + "\n");
        }
        
        // Test 3: Valid triangle
        System.out.println("Test 3: Triangle (3-4-5)");
        try {
            Triangle triangle = new Triangle(3, 4, 5);
            System.out.println("  Created: " + triangle);
            System.out.println("  Area: " + triangle.calculateArea());
            System.out.println("  Perimeter: " + triangle.calculatePerimeter());
            System.out.println("  ✓ PASS\n");
        } catch (RuntimeException e) {
            System.out.println("  ✗ FAIL: " + e.getMessage() + "\n");
        }
        
        // Test 4: Invalid rectangle (negative)
        System.out.println("Test 4: Invalid rectangle (width=-5, height=3)");
        try {
            Rectangle invalidRect = new Rectangle(-5, 3);
            System.out.println("  ✗ FAIL: Should have thrown exception\n");
        } catch (RuntimeException e) {
            System.out.println("  ✓ PASS: " + e.getMessage() + "\n");
        }
        
        // Test 5: Invalid triangle (1-1-3)
        System.out.println("Test 5: Invalid triangle (1-1-3)");
        try {
            Triangle invalidTri = new Triangle(1, 1, 3);
            System.out.println("  ✗ FAIL: Should have thrown exception\n");
        } catch (RuntimeException e) {
            System.out.println("  ✓ PASS: " + e.getMessage() + "\n");
        }
        
        System.out.println("=== All tests completed ===");
    }
}
