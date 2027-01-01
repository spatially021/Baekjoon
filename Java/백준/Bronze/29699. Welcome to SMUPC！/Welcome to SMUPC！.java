import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        String s="WelcomeToSMUPC";
        int input=scan.nextInt();
        int N=input%s.length()==0?s.length():input%s.length();
        
        System.out.println(Character.toString(s.charAt(N-1)));
        
    }
}