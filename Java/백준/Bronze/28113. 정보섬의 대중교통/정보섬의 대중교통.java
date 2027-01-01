import java.util.*;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int N = scan.nextInt();
		int A=scan.nextInt();
		int B=scan.nextInt();
		scan.close();

		if(B-N<0) System.out.println("Bus");
		else{
			System.out.println(A<B?"Bus":A==B?"Anything":"Subway");
		}

	}

}