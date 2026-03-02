package methods;

public class method_overloading {
    static void telljoke() {
        System.out.println("I invented a new word!\n" +
                "Plagiarism!");
    }
    //For case 1:
    static void change(int a) {
        a =98;
    }
    //For case 1:
    static void change2(int [] arr) {
        arr[0] =98;
    }
    static void foo(){
        System.out.println("Good morning bro!");
    }
    static void foo(int a){
        System.out.println("Good morning " +a+" bro!");
    }
    static void foo(int a, int b){
        System.out.println("Good morning " +a+" bro!");
        System.out.println("Good morning " +b+" bro!");
    }
    static int foo(int a, int b, int c){
        System.out.println("Good morning " +a+" bro!");
        System.out.println("Good morning " +b+" bro!");
        return 3;
    }



    public static void main(String[] args) {

        telljoke();

        //Case 1: Changing the integer
        int x=45;
        change(x);
        System.out.println("the value of x after  running change is= "+ x);

        //Case 2: Changing the array
        int[] marks = {52, 73, 77, 89, 98, 94};
        change2(marks);
        System.out.println("the value of marks[0] after  running change is= "+ marks[0]);

        //Method overloading
        foo();
        foo( 3000);
        foo(20,40);
        //Arguments are actual

    }
}
/**
 * Demonstrates basic Java methods
 * Author: Princess
 */