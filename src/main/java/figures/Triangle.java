package figures;

public class Triangle {
    private double sideA;
    private double sideB;
    private double sideC;
    
    public Triangle(double sideA, double sideB, double sideC) {
        // Проверка на существование треугольника
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new RuntimeException("There is no triangle with such parameters.");
        }
        if (sideA + sideB <= sideC || 
            sideA + sideC <= sideB || 
            sideB + sideC <= sideA) {
            throw new RuntimeException("There is no triangle with such parameters.");
        }
        
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }
    
    public double calculateArea() {
        // Формула Герона
        double s = calculatePerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }
    
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }
    
    // Геттеры
    public double getSideA() {
        return sideA;
    }
    
    public double getSideB() {
        return sideB;
    }
    
    public double getSideC() {
        return sideC;
    }
    
    @Override
    public String toString() {
        return String.format("Triangle[sides=%.2f, %.2f, %.2f]", sideA, sideB, sideC);
    }
}
