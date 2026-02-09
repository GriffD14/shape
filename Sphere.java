package shape;

public class Sphere extends Shape {

    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public double surface_area() {
        return 4.0 * Math.PI * radius * radius;
    }

    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * radius * radius * radius;
    }

    @Override
    public String toString() {
        return "Sphere"
                + "\nRadius: " + radius
                + "\nSurface Area: " + String.format("%.4f", surface_area())
                + "\nVolume: " + String.format("%.4f", volume())
                + "\n";
    }
}