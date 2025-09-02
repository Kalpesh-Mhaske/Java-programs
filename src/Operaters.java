 class OperatorsExample {
    public static void main(String[] args) {
        int a = 10, b = 5;
        System.out.println("a > b? " + (a > b));

        // Logical
        System.out.println("a > 0 && b > 0? " + (a > 0 && b > 0));

        // Assignment
        a += 3;  // a = a + 3
        System.out.println("a after += : " + a);

        // Ternary
        int max = (a > b) ? a : b;
        System.out.println("Max value: " + max);
    }
}
