import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		int middle=scan.nextInt();
		int last=scan.nextInt();

		scan.close();

		System.out.println(middle>=last*0.5f?"E":"H");

	}
}