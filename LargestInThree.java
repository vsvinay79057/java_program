import java.util.Scanner;

public class LargestInThree {
  public static void main(String[] args) {
	  int num1,num2,num3,Max;
	  Scanner sc =new Scanner(System.in);
	  
	  System.out.print("Enter first number =");
	  num1=sc.nextInt();
	  System.out.print("Enter second number =");
	  num2=sc.nextInt();
	  System.out.print("Enter third number =");
	  num3=sc.nextInt();
	  
	  Max=(num1>num2)?(num1>num3?num1:num3):(num2>num3?num2:num3);
	  System.out.println("Largest number is ="+Max);
  }
}
