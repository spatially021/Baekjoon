import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        double p1 = scan.nextInt(); // 첫 번째 유리수 분자
        double q1 = scan.nextInt(); // 첫 번째 유리수 분모
        double p2 = scan.nextInt(); // 두 번째 유리수 분자
        double q2 = scan.nextInt(); // 두 번째 유리수 분모
        scan.close();
        
        double area = (p1*p2)/(q1*q2); // 2로 나누기 전의 넓이
        System.out.println(area % 2 == 0 ? 1 : 0);
    }
}