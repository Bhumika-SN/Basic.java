class vv{

    int a = 1;
    float b = 2.0f;
    double c = 0.32254675643;
    long l = 2716493749812361L;
    byte d = 12;

    // Function to do operations with different data types
    static void dataTypes(int a, float b, double c, long l, byte d) {

        double p = c / b;
        double q = c / a;
        double r = b / a;
        double m = r + l;
        int s = a / d;

        // Printing all the results
        System.out.println(p + " " + q + " " + r + " " + m + " " + s);
    }

    public static void main(String[] args) {
        dataTypes(1, 2.0f, 0.32254675643, 2716493749812361L, (byte)12);
    }
}
