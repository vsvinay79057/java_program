import java.util.Scanner;

public class SumNaturalNumber 
{
  public static void main(String[] args) {
	  int num,sum=0;
	  System.out.print("Enter the number of term = ");
	  
	  Scanner sc = new Scanner(System.in);
	  num=sc.nextInt();
	  
	  for(int i=1;i<=num;i++) {
		  sum=sum+i;
	  }
	  System.out.println("Sum of natural no is = "+sum);
  }
}
