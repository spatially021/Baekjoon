import java.util.Scanner;

class Main{
    public static void main(String[] args){
        int sum=0;
        Scanner scan=new Scanner(System.in);
        for(int i=0;i<5;i++){
            int score=scan.nextInt();
            sum+=score>40?score:40;
        }
        
        System.out.println(sum/5);
        
    }
}