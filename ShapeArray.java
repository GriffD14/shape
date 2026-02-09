package shape;

public class ShapeArray {

    public static void main(String[] args) {

        Shape s1 = new Sphere(2.5);
        Shape s2 = new Cylinder(4.0, 2.0);
        Shape s3 = new Cone(5.0, 10.0);

        Shape[] shapeArray = { s1, s2, s3 };

        for (int i = 0; i < shapeArray.length; i++) {
            System.out.println(shapeArray[i].toString());
        }
    }
}