import java.util.Scanner;

class Handling {

    static void tiMethod(int n) {
        try {
            System.out.println("10000");
            ti1Method(n);
            System.out.println("Coders");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    static void ti1Method(int n) {
        try {
            int result = 10 / n;
            System.out.println("Completed");
        } catch (ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } finally {
            System.out.println("Finally");
        }
    }
}

class Test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();
        Handling.tiMethod(input);
    }
}