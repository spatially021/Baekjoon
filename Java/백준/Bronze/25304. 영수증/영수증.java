import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int sum=scan.nextInt();
        
        int cnt=scan.nextInt();
        
        int calc=0;
        
        for(int i=0;i<cnt;i++){
            calc+=scan.nextInt() * scan.nextInt();
        }
        if(sum==calc) System.out.println("Yes");
        else System.out.println("No");
    }
}