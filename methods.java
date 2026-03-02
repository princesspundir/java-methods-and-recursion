package methods;

public class methods {
    // METHOD INVOCATION USING STATIC
    static int logic(int x,int y){
        int z;
        if(x>y){
            z=x+y;
        }
        else{
            z=(x+y)*5;
        }
        return z;
    }
    public static void main(String[] args){
        int a=2;
        int b=1;
        int c;
        c=logic(a,b);
        System.out.println(c);


    /*
    // METHOD INCOVATION USING OBJECT CREAION
    int logic(int x,int y){
        int z;
        if(x>y){
            z=x+y;
        }
        else{
            z=(x+y)*5;
        }
        return z;

    }
    public static void main(String[] args){
        int a=2;
        int b=1;
        int c;
        methods obj=new methods();
        c= obj.logic(a,b);

        System.out.println(c);
        int a1=5;
        int b1=6;
        int c1;

        c1= obj.logic(a1,b1);
        System.out.println(c1);
     */



    }
}
/**
 * Demonstrates basic Java methods
 * Author: Princess
 */
