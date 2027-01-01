import java.util.Scanner;

class Main{
    
    static int counter=0;
    
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            String input=scan.next();
            sb.append(isPalindrome(input)).append(" ").append(counter).append("\n");
            
            counter=0;
        }
        scan.close();        
        System.out.println(sb);


        
    }
    
    public static int recursion(String s, int l, int r){
        counter++;
        if(l >= r) return 1;
        else if(s.charAt(l) != s.charAt(r)) return 0;
        else return recursion(s, l+1, r-1);
    }
    public static int isPalindrome(String s){
        return recursion(s, 0, s.length()-1);
    }
}