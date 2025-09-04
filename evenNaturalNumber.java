import java.util.Scanner;

public class evenNaturalNumber {
  public static void main(String[] args) {
	  int num;
	  System.out.print("Enter the number of term = ");
	  
	  Scanner sc = new Scanner(System.in);
	  num=sc.nextInt();
	  
	  for(int i=0; i<=num;i=i+2) {
		  System.out.print(i+ " ");
	  }
  }
}
