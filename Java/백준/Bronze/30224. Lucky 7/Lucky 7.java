import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		
		int N=scan.nextInt();

		scan.close();

		if(N%7==0){
			if(has7(N)){
				System.out.println(3);
			}else{
				System.out.println(1);
			}
		}else{
			if(has7(N)){
				System.out.println(2);
			}else{
				System.out.println(0);
			}
		}

	}

	private static boolean has7(int N){

		while(N>0){
			int n=N%10;
			if(n==7) return true;
			N/=10;
		}

		return false;
	}
}