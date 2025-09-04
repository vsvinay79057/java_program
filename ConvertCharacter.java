import java.util.Scanner;

public class ConvertCharacter {
 public static void main(String[]args) {
	 char ch,ch1;
	 System.out.print("Enter any character !!!!!!!!!");
	 Scanner sc = new Scanner(System.in);
	 ch=sc.next().charAt(0);
	 
	 if(ch=='A' && ch=='Z') {
		 ch1=Character.toLowerCase(ch);
		 System.out.println(ch1);
	 }
	 else {
		 ch1=Character.toLowerCase(ch);
		 System.out.println(ch1);
	 }
 }
}
