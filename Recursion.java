package methods;

public class Recursion {
    //factorial(0)= 1
    //factorial(5)= 5 * 4 * 3 * 2 * 1 = 120
    //factorial(n)= n * factorial(n-1)

    static int factorial_recursive(int n) {
        if (n == 0 || n == 1) {
            return 1;
        } else {
            return n * factorial_recursive(n - 1);
        }
    }

    //OR

    static int factorial_iterative(int n) {
        int i;
        if (n == 0 || n == 1) {
            return 1;
        } else {
            int product = 1;
            for (i = 1; i <= n; i++) {
                product *= i;
            }
            return product;

        }
    }
    public static void main(String[] args){
        int x = 4;
        System.out.println("The value of factorial n is: " + factorial_recursive(x));
        System.out.println("The value of factorial n is: " + factorial_iterative(x));
        }
}
/**
 * Demonstrates basic Java methods
 * Author: Princess
 */
