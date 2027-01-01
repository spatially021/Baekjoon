import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int after=scan.nextInt();

		scan.close();

		while(after>=7){
			after-=7;
		}

		System.out.println(after==2?1:0);

	}

}