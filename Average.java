import java.util.Scanner;

public class Average {
  public static void main(String[]args) {
	  int a,b,c,d,e,avg;
	  System.out.print("Enter five number = ");
	  Scanner sc = new Scanner(System.in);
	  a=sc.nextInt();
	  b=sc.nextInt();
	  c=sc.nextInt();
	  d=sc.nextInt();
	  e=sc.nextInt();
	  avg=(a+b+c+d+e)/5;
	  System.out.print("Average of five number is ="+avg);
  }
}
