//Write a Java program to create a function sumOfDigits(int n) 
//that returns the sum of all digits of a given number.
package Day_01;
import java.util.Scanner;
public class Q2 {
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter Your Number :");
	int n= sc.nextInt();
	System.out.println(sumOfDigits(n));
}
public static int sumOfDigits(int n) {
	int sum=0;
	while(n!=0) {
		int last = n%10;
		sum=sum+last;
		n=n/10;
	}
	return sum;
}

}
