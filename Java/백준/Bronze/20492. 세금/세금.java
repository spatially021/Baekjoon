import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int N=scan.nextInt();
        scan.close();
        
        System.out.println(Math.round(N*0.78f)+" "+Math.round(N*0.8f+N*0.2f*0.78f));
        
    }
}