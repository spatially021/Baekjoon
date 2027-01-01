import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int price=scan.nextInt();
		int count=scan.nextInt();
		int vinyl=scan.nextInt();

		scan.close();

		System.out.println(price*count+vinyl);

	}

}