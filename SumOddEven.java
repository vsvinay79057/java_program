import java.util.Scanner;

public class SumOddEven {
  public static void main(String[] args) {
	  int num,i,sum=0;
	  System.out.print("Enter the range = ");
	  
	  Scanner sc = new Scanner(System.in);
	  num=sc.nextInt();
	  
	  if(num%2==0) {
		  for( i=0;i<=num;i=i+2) {
			  sum=sum+i;
		  }
		  System.out.print("Sum of even no. = "+sum);
	  }
	  else {
		  for(i=1;i<=num;i=i+2) {
			  sum=sum+i;
		  }
		  System.out.print("Sum of odd no. = "+sum);
	  }
  }
}
