import java.util.*;
public class g1 {
    public static int minChance(long num){
        
        double d = (Math.log(num)/Math.log(3));  // here we use the key logic for finding the least way of finding the defect ball.
        // System.out.println(d);  // Simply  it's Log(base 3)(number): because the core aspect of solving this problem is splitting it is three parts for every session.
        return (int)Math.ceil(d); // 
}
public static void main(String[] args) {
   Scanner ip= new Scanner(System.in); 
    try {
        System.out.print("Enter the Quantity of balls: ");
        long num = ip.nextLong();
        if (num>0)
        System.out.println("Minimum measures: "+minChance(num));
        else
        System.out.println("Invalid data");
        // System.out.println("\t\"You are supposed to enter a data of Positive Integer,Double type.\" \n \t>>Ex: 10,20,450,8970.");
    } catch (Exception e) {
        System.out.println("Invalid data");
        // System.out.println("\t\"You are supposed to enter a data of Positive Integer,Double type.\" \n \t>>Ex: 10,20,450,8970.");
        
    }
    ip.close();
}
}


