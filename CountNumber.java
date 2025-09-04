import java.util.Scanner;
public class CountNumber {
  public static void main(String[] args) {
	  int num,count=0;
	  System.out.print("Enter any number =");
	  Scanner sc= new Scanner(System.in);
	  num=sc.nextInt();
	  
	  while(num>0) {
		  num=num/10;
		  count++;
	  }
	  System.out.print(count);
  }
}
