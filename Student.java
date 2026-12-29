class Student {
    static double gpa(int a, int b, int c) {
        return (a + b + c) / 3.0;
    }

    public static void main(String[] args) {
        double result = gpa(90, 80, 70);
        System.out.println(result == 80.0 ? "OK: GPA = " + result : "ERROR: GPA = " + result);
    }
}
