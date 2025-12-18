class Subtract {

    int subtract(int a, int b) {
        return a - b;
    }

    int subtract(int a, int b, int c) {
        return a - b - c;
    }

    double subtract(double a, double b) {
        return a - b;
    }

    public static void main(String[] args) {
        Subtract obj = new Subtract();

        System.out.println("Subtract two integers: " + obj.subtract(10, 5));
        System.out.println("Subtract three integers: " + obj.subtract(20, 5, 3));
        System.out.println("Subtract two doubles: " + obj.subtract(10.5, 2.5));
    }
}
