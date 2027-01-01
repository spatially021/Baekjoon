import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        
        int sum=1;
        
        for(int i=0;i<num;i++){
            sum*=2;
        }
        
        System.out.println(sum);
    }
}