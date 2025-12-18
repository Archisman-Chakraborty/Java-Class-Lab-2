class No_objects {
    static int count = 0;

    No_objects() {
        count++;
    }

    public static void main(String[] args) {
        No_objects o1 = new No_objects();
        No_objects o2 = new No_objects();
        No_objects o3 = new No_objects();

        System.out.println("Number of objects created = " + count);
    }
}
