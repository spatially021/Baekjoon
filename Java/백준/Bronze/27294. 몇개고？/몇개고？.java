import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int T = scan.nextInt();
		boolean drink = scan.nextInt() == 1 ? true : false;
		scan.close();

		if (drink) {
			System.out.println(280);
		} else {
			if (T >= 12 && T <= 16)
				System.out.println(320);
			else
				System.out.println(280);
		}

	}

}