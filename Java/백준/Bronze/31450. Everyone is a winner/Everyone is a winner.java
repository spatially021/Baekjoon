import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int M = scan.nextInt();
		int K = scan.nextInt();

		scan.close();

		System.out.println(M%K==0?"Yes":"No");

	}

}