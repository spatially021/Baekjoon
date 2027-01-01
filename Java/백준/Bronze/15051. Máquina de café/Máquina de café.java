import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        int a1 = scan.nextInt();
        int a2 = scan.nextInt();
        int a3 = scan.nextInt();
        scan.close();
        
        // a1이 가장 큰 값일 때
        int result1 = a2 * 2 + a3 * 4;
        // a2가 가장 큰 값일 때
        int result2 = a1 * 2 + a3 * 2;
        // a3가 가장 큰 값일 때
        int result3 = a1 * 4 + a2 * 2;
        
        System.out.println(Math.min(result1, Math.min(result2, result3)));
    }
}