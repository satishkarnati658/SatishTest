public class main {

    // write a function to calculate fibonacci
    // add check n cannot be greater than 30 and add user defined exception

    public static int fibonacci(int n) {
        if (n > 30) {
            throw new IllegalArgumentException("n cannot be greater than 30");
        }
        if (n <= 0) {
            return 0;
        } else if (n == 1) {
            return 1;
        } else {
            return fibonacci(n - 1) + fibonacci(n - 2);
        }
    }


    public static void main(String[] args) {
        int n = 31;
        System.out.println("Fibonacci of " + n + " is: " + fibonacci(n));
    }


}

