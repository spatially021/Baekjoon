import java.math.BigInteger;
import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		StringBuilder sb=new StringBuilder();

		while (true) {
			BigInteger l=scan.nextBigInteger();

			if(l.compareTo(new BigInteger("0"))==0) break;

			sb.append(l.remainder(new BigInteger("42")).compareTo(new BigInteger("0"))==0?"PREMIADO":"TENTE NOVAMENTE").append("\n");

		}

		scan.close();

		System.out.println(sb);

	}

}