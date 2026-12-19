package abstract_class_shape;

public class ShapeArray {

	public static void main(String[] args) {
		Sphere sphere = new Sphere(5);
		Cylinder cylinder = new Cylinder(5, 8);
		Cone cone = new Cone(5, 8);
		Shape[] shapeArray = {sphere, cylinder, cone};
		
		for (Shape shape : shapeArray) {
			System.out.println(shape);
			System.out.println();
		}
	}
}
