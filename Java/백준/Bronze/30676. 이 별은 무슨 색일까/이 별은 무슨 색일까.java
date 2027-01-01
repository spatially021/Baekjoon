import java.math.BigInteger;
import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
	
		int n=scan.nextInt();

		scan.close();

		if(n<425) System.out.println("Violet");
		else if(n<450) System.out.println("Indigo");
		else if(n<495) System.out.println("Blue");
		else if(n<570) System.out.println("Green");
		else if(n<590) System.out.println("Yellow");
		else if(n<620) System.out.println("Orange");
		else System.out.println("Red");
	}

}