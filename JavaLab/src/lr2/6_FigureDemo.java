package lr2;

class FigureDemo {
    public static void main(String[] args) {

        Circle circle = new Circle(5);
        Square square = new Square(4);
        Triangle triangle = new Triangle(3, 4, 5);

        System.out.println("___круг___");
        System.out.println("периметр= " + circle.getPerimeter());
        System.out.println("площадь= " + circle.getArea());

        System.out.println();

        System.out.println("___квадрат___");
        System.out.println("периметр= " + square.getPerimeter());
        System.out.println("площадь= " + square.getArea());

        System.out.println();

        System.out.println("___треугольник___");
        System.out.println("периметр= " + triangle.getPerimeter());
        System.out.println("площадь= " + triangle.getArea());

    }
}


