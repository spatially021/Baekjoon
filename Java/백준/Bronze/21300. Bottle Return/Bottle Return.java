import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int sum=0;
        for(int i=0;i<6;i++){
            sum+=scan.nextInt()*5;
        }
        scan.close();
        System.out.println(sum);
        
    }
}