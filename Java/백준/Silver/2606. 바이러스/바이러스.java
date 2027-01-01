import java.util.*;

class Main {
	static boolean[] infected;
	static Node[] nodes;

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);

		int com = scan.nextInt();
		int link = scan.nextInt();

		nodes = new Node[com];
		infected = new boolean[com];

		for(int i=0;i<com;i++){
			nodes[i]=new Node();
		}

		for (int i = 0; i < link; i++) {
			int a=scan.nextInt(),b=scan.nextInt();
			nodes[a-1].addLink(b);
			nodes[b-1].addLink(a);
		}
		scan.close();

		infect(1);
		int counter=0;
		for(boolean b:infected){
			if(b) counter++;
		}

		System.out.println(infected[0]?counter-1:counter);
	}

	private static void infect(int num) {
		int n=num-1;
		if(infected[n]) return;
		infected[n]=true;
		for (int i : nodes[n].get()) {
			infect(i);
		}
	}
}

class Node {
	private ArrayList<Integer> connect = new ArrayList<>();

	void addLink(int i) {
		connect.add(i);
	}

	ArrayList<Integer> get(){
		return connect;
	}

}