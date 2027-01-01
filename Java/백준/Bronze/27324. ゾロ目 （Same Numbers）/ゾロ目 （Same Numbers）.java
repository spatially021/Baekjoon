import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int num = scan.nextInt();
		scan.close();

		int a=num/10;
		int b=num%10;

		if(a==b) System.out.println(1);
		else System.out.println(0);

	}

}