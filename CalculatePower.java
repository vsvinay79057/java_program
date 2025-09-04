import java.util.Scanner;
public class CalculatePower {
  public static void main(String[]args) {
	  int num,power,res=1;
	  System.out.print("Enter  number = ");
	  Scanner sc =new Scanner(System.in);
	  num=sc.nextInt();
	 
	  System.out.print("Enter power =");
	  power=sc.nextInt();
	  
	  for(int i=1;i<=power;i++) {
		  res=num*res;
	  }
	  System.out.print("Power of "+num+" is ="+res);
  }
}
