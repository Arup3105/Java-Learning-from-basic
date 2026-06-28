package oops.Polymorphism;

public class Shape {
    void area(){
        System.out.println("area not defined");
    }

    public static class Circle extends Shape{
        private final int r;

        Circle(int r){
            this.r = r;
        }

        @Override
        public void area(){
            System.out.println("the area of the circle is "+ (3.14*r*r));
        }
    }

    public static class Rectangle extends Shape{
        private int length;
        private int width;

        Rectangle(int length, int width){
            this.length = length;
            this.width = width;
        }
        @Override
        public void area(){
            System.out.println("the area of the rectangle is "+(length*width));
        }
    }

    public static class Triangle extends Shape{
        private int base;
        private int height;
        Triangle(int base, int height){
            this.base= base;
            this.height = height;
        }

        @Override
        public void area(){
            System.out.println("The area of the triangle is "+(0.5*base* height));
        }
    }

    public static void main(String[] args){
        Shape[] shapes= new Shape[3];
        shapes[0]= new Circle(10);
        shapes[1] = new Rectangle(10,10);
        shapes[2] = new Triangle(10,10);
        for (Shape s : shapes){
            s.area();
        }
    }
}


