import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int N = scan.nextInt();
		int M=scan.nextInt();
		scan.close();

		System.out.println(N*100>=M?"Yes":"No");

	}

}