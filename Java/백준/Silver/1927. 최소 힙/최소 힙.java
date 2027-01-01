import java.util.*;

class Main {

	public static void main(String[] args) {

		Scanner scan=new Scanner(System.in);
		StringBuilder sb=new StringBuilder();

		PriorityQueue<Integer> queue=new PriorityQueue<>((n1,n2)->n1-n2);

		int cnt=scan.nextInt();
		for(int i=0;i<cnt;i++){
			int num=scan.nextInt();
			if(num==0){

				sb.append(queue.isEmpty()?0:queue.poll()).append("\n");
			}else{
				queue.add(num);
			}
		}
		
		scan.close();
		System.out.println(sb);

	}
}
