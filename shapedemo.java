abstract class Shape 
{
    int dim1,dim2;
    Shape(int a, int b)
    {
        dim1 = a;
        dim2 = b;
    }
    abstract void printArea();
}
class Rectangle extends Shape
{
    Rectangle(int length, int breadth)
    {
        super(length, breadth);
    }
    void printArea()
    {
        System.out.println("Area of rectangle :"+ (dim1*dim2));
    }
}
class Triangle extends Shape
{
    Triangle(int base, int height)
    {
        super(base, height);
    }
    void printArea()
    {
        System.out.println("Area of triangle:"+ (dim1 * dim2 *0.5));
    }
}
class Circle extends Shape
{
    Circle(int radius)
    {
        super(radius,0);
    }
    void printArea()
    {
        System.out.printf("Area of circle : %.2f%n", Math.PI * dim1 * dim1);
    }
}
public class shapedemo
{
    public static void main(String[] args)
    {
        Shape s;
        s = new Rectangle(5,4);
        s.printArea();
        s = new Triangle(4,3);
        s.printArea();
        s = new Circle(6);
        s.printArea();
    }
}