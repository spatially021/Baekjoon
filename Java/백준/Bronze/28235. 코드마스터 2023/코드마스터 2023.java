import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		String s = scan.next();
		scan.close();



		switch (s) {
			case "SONGDO":
			System.out.println("HIGHSCHOOL");
				break;

			case "CODE":
			System.out.println("MASTER");
				break;

			case "2023":
			System.out.println("0611");
				break;

			case "ALGORITHM":
			System.out.println("CONTEST");
				break;

			default:
				break;
		}

	}

}