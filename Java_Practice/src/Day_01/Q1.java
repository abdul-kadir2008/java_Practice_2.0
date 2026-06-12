//Write a Java program to create a function isEven(int n) 
//that checks whether a given number is even or odd.
package Day_01;
import java.util.Scanner;
public class Q1 {
public static void main(String[] args)
{
	Scanner sc = new Scanner(System.in);
	
	System.out.print("Enter YOur number : ");
	int n =sc.nextInt();
	isEven( n);
}
public static void isEven(int a) {
	if(a%2==0) {
		System.out.println("Given number is Even number :");
	}
	
	else {
		System.out.println("Given Number is Odd Number : ");
	}
}
	
}
