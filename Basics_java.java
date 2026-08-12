import java.util.*;
public class Basics_java {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int n=sc.nextInt();
		int orijinal=n;
		int rev=0;
		while(n>0) {
			int digit=n%10;
			rev=(rev*10)+digit;
			n=n/10;
			
		}
		if(rev==orijinal) {
			System.out.println("Yes");
		}
		else {
			System.out.println("No");

		}

	}

}
