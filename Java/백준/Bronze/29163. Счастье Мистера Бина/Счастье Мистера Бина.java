import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        int even=0;
        int odd=0;
        
        int cnt=scan.nextInt();
        
        for(int i=0;i<cnt;i++){
            if(scan.nextInt()%2==0) even++;
            else odd++;
        }
        
        
        System.out.println(even>odd?"Happy":"Sad");
    }
}