package abstract_class_shape;

public class Cone extends Shape {
	private final double radius;
	private final double height;

	public Cone(double radius, double height) {
		this.radius = radius;
		this.height = height;
	}

	@Override
	public double surface_area() {
		double slantHeight = Math.hypot(radius, height);
		return (Math.PI * Math.pow(radius, 2)) + (Math.PI * radius * slantHeight);
	}

	@Override
	public double volume() {
		return (1.0 / 3) * Math.PI * Math.pow(radius, 2) * height;
	}

	@Override
	public String toString() {
		return String.format("CONE%nSurface Area: %.2f%nVolume: %.2f", surface_area(), volume());
	}
}

