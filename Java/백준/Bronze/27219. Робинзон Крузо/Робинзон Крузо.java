import java.util.*;

 class Main {
	public static void main(String[] args) {
	
		Scanner scan=new Scanner(System.in);
		int N=scan.nextInt();
		scan.close();
		StringBuilder sb=new StringBuilder();
		while(N>0){
			if(N>=5){
				sb.append("V");
				N-=5;
			}else{
				sb.append("I");
				N-=1;
			}
		}

		System.out.println(sb);
        
	}
	
}