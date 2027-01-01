import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int n1=scan.nextInt(),n2=scan.nextInt(),n12=scan.nextInt();
        
        scan.close();
        
        int N=Math.round((n1+1)*(n2+1)/(n12+1)-1);
        
        System.out.println(N);
        
    }
}