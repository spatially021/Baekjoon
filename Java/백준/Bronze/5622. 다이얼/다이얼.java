import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String input=scan.next();

        int sum=0;

        int[] arr=new int[]{3, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 6, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 10, 10, 10, 10 };

        for(int i=0;i<input.length();i++){
            
            sum+=arr[(input.charAt(i)-'A')];
            
        }

        System.out.println(sum);
        scan.close();
    }
}