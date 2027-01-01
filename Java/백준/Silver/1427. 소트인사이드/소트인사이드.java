import java.util.Scanner;
import java.util.Arrays;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        String input=scan.nextLine();
        int len=input.length();
        int[] num=new int[len];
        
        for(int i=0;i<len;i++){
            num[i]=input.charAt(i)-'0';
        }
        Arrays.sort(num);
        
        for(int i=len-1;i>=0;i--){
            System.out.print(num[i]);
        }
        
    }
}