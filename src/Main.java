public class Main {

    // Task 1: Print digits
    public static void printDigits(int n) {
        if (n == 0) return;
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    // Task 2: Sum (for average)
    public static int sum(int[] arr, int n) {
        if (n == 0) return 0;
        return arr[n - 1] + sum(arr, n - 1);
    }

    // Task 3: Prime check
    public static boolean isPrime(int n, int i) {
        if (n <= 2) return true;
        if (n % i == 0) return false;
        if (i * i > n) return true;
        return isPrime(n, i + 1);
    }

    // Task 4: Factorial
    public static int factorial(int n) {
        if (n == 0) return 1;
        return n * factorial(n - 1);
    }

    // Task 5: Fibonacci
    public static int fibonacci(int n) {
        if (n == 0) return 0;
        if (n == 1) return 1;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // Task 6: Power
    public static int power(int a, int n) {
        if (n == 0) return 1;
        return a * power(a, n - 1);
    }

    // Task 7: Reverse print
    public static void reversePrint(int[] arr, int n) {
        if (n == 0) return;
        System.out.print(arr[n - 1] + " ");
        reversePrint(arr, n - 1);
    }

    // Task 8: Check digits in string
    public static boolean isDigits(String s, int index) {
        if (index == s.length()) return true;
        if (!Character.isDigit(s.charAt(index))) return false;
        return isDigits(s, index + 1);
    }

    // Task 9: Count characters
    public static int countChars(String s) {
        if (s.isEmpty()) return 0;
        return 1 + countChars(s.substring(1));
    }

    // Task 10: GCD
    public static int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }

    public static void main(String[] args) {

        // Task 1
        System.out.println("Task 1:");
        printDigits(9073);

        // Task 2
        System.out.println("\nTask 2:");
        int[] arr = {5, 7, 9, 3, 6};
        double avg = (double) sum(arr, arr.length) / arr.length;
        System.out.println("Average: " + avg);

        // Task 3
        System.out.println("\nTask 3:");
        System.out.println(isPrime(11, 2) ? "Prime" : "Composite");
        System.out.println(isPrime(15, 2) ? "Prime" : "Composite");

        // Task 4
        System.out.println("\nTask 4:");
        System.out.println(factorial(6));

        // Task 5
        System.out.println("\nTask 5:");
        System.out.println(fibonacci(6));
        System.out.println(fibonacci(8));

        // Task 6
        System.out.println("\nTask 6:");
        System.out.println(power(3, 4));

        // Task 7
        System.out.println("\nTask 7:");
        int[] arr2 = {9, 1, 5, 7};
        reversePrint(arr2, arr2.length);

        // Task 8
        System.out.println("\n\nTask 8:");
        System.out.println(isDigits("987654", 0) ? "Yes" : "No");
        System.out.println(isDigits("98b76", 0) ? "Yes" : "No");

        // Task 9
        System.out.println("\nTask 9:");
        System.out.println(countChars("java"));
        System.out.println(countChars("recursion"));

        // Task 10
        System.out.println("\nTask 10:");
        System.out.println(gcd(81, 27));
        System.out.println(gcd(14, 5));
    }
}