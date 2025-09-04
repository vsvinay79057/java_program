import java.util.Scanner;

public class SwapTwoNumber {
  public static void main(String[] args) {
	  int num1,num2,temp;
	  System.out.println("enter two number !!!!!!");
	  Scanner sc=new Scanner(System.in);
	  num1=sc.nextInt();
	  num2=sc.nextInt();
	  
	  System.out.println("*********** -before swapping- ****************");
	  System.out.println("first number is ="+num1);
	  System.out.println("Second number is = "+num2);
	  
	  System.out.println();
	  System.out.println("*******************- after swapping- *********");
	  
//	  temp=num2;
//	  num2=num1;
//	  num1=temp;
	  
	  num2=num1+num2;
	  num1=num2-num1;
	  num2=num2-num1;
	  System.out.println("first number is ="+num1);
	  System.out.println("Second number is = "+num2);
  }
}
