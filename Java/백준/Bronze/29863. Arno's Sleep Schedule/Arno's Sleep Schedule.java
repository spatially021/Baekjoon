import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int sleep=scan.nextInt();
        int wake=scan.nextInt();
        
        scan.close();
        
		if(sleep<12){
			System.out.println(wake-sleep);
		}else{
			System.out.println(wake+24-sleep);
		}

    }
}