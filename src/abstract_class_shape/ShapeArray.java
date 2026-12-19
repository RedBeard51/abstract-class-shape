package abstract_class_shape;

public class ShapeArray {

	public static void main(String[] args) {
		Sphere sphere = new Sphere(5);
		Cylinder cylinder = new Cylinder(5, 8);
		Cone cone = new Cone(5, 8);
		System.out.println(sphere);
		System.out.println();
		System.out.println(cylinder);
		System.out.println();
		System.out.println(cone);
		System.out.println();
	}
}
