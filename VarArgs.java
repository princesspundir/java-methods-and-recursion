package methods;

public class VarArgs {
    /*
    static int sum(int a , int b){
        return a+b;
    }
    static int sum(int a , int b,int c){
        return a+b+c;
    }
    static int sum(int a , int b,int c, int d){
        return a+b+c+d;
    }
     */

    //Ninja Technique using varargs
   public static int sum(int ...arr){
      //Available as int [] arr;
        int result=0;
        for (int a: arr){
            result += a;
        }
        return result;

    }
    /*
    //CASE:2 =here 1 argument is necessary
    static int sum(int x, int ...arr){
    int result=x;
        for (int a: arr){
            result += a;
        }
        return result;
     */

    public static void main(String[] args){
        System.out.println("Welcome to VarArgs tutorial");
        System.out.println("the sum of 4 and 5 is: "+ sum());
        //IN THE UPPER STATEMENT IF WE USE CASE 2 IT WILL SHOW ERROR COZ 1 INTEGER IS NECESSARY.
        System.out.println("the sum of 4 and 5 is: "+ sum(4,5));
        System.out.println("the sum of 4 ,3 and 5 is: "+ sum(4,3,5));
        System.out.println("the sum of 4 ,3,5 and 2 is: "+ sum(4,3,5,2));

    }
}
/**
 * Demonstrates basic Java methods
 * Author: Princess
 */
