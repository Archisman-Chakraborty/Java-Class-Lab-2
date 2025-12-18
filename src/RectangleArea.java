class RectangleArea {
    double length, breadth;

    RectangleArea() {
        length = 0;
        breadth = 0;
    }

    RectangleArea(double l, double b) {
        length = l;
        breadth = b;
    }

    void area() {
        System.out.println("Area of Rectangle = " + (length * breadth));
    }

    public static void main(String[] args) {
        RectangleArea r1 = new RectangleArea();
        r1.area();

        RectangleArea r2 = new RectangleArea(8, 6);
        r2.area();
    }
}
