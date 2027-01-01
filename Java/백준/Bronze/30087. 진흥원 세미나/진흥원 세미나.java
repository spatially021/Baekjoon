import java.util.Scanner;

class Main {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		StringBuilder sb = new StringBuilder();

		int cnt = scan.nextInt();

		for (int i = 0; i < cnt; i++) {
			switch (scan.next()) {
				case "Algorithm":
					sb.append(204);
					break;
				case "DataAnalysis":
					sb.append(207);
					break;
				case "ArtificialIntelligence":
					sb.append(302);
					break;
				case "CyberSecurity":
					sb.append("B101");
					break;
				case "Network":
					sb.append(303);
					break;
				case "Startup":
					sb.append(501);
					break;
				case "TestStrategy":
					sb.append(105);
					break;
			}

			sb.append("\n");
		}

		scan.close();

		System.out.println(sb);

	}
}