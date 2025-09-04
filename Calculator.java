import java.util.Scanner;

public class Calculator {
public static void main(String[]args) {
	int num1,num2,ch;
	double result;
	
	System.out.println("Enter two numbers =");
	Scanner sc =new Scanner(System.in);
	num1=sc.nextInt();
	num2=sc.nextInt();
	
	System.out.print("Select choice =");
	ch=sc.nextInt();
	
	System.out.println("1. Addition");
	System.out.println("2. Subtraction");
	System.out.println("3. Multiplication");
	System.out.println("4. Division");
	System.out.println("5. Modulo");
	
	switch(ch) {
	case 1:
		 result=num1+num2;
		 System.out.print(result);
		 break;
	case 2:
		 result=num1-num2;
		 System.out.print(result);
		 break;
	case 3:
		 result=num1*num2;
		 System.out.print(result);
		 break;
	case 4:
		 result=num1/num2;
		 System.out.print(result);
		 break;
	case 5:
		 result=num1%num2;
		 System.out.print(result);
		 break;
	default:
		System.out.println("Invalid input");
	 }
   }
}
