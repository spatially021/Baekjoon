import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        int cnt=scan.nextInt();
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            
            int a=scan.nextInt();
            int b=scan.nextInt();

            sb.append(reminder(a, b)).append("\n");

        }
        scan.close();
        
        System.out.println(sb);
    }

    private static int reminder(int base,int index){
        int r=1;
        
        for(int i=0;i<index;i++){
            r=(r*base)%10;
        }
        return r==0?10:r;
    }
}