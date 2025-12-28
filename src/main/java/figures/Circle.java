package figures;

public class Circle {
    private double radius;
    
    public Circle(double radius) {
        if (radius <= 0) {
            throw new RuntimeException("There is no circle with such parameters.");
        }
        this.radius = radius;
    }
    
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    @Override
    public String toString() {
        return String.format("Circle[radius=%.2f]", radius);
    }
}
