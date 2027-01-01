import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        int pos=0;
        
        for(int i=0;i<cnt;i++){
            pos+=scan.nextInt();
        }
        
        System.out.println(pos>0?"Right":pos==0?"Stay":"Left");
        
    }
}