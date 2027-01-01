import java.util.*;

public class Main {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        String[] begin = new String[5]; // 운행시작 시간을 받아줄 배열
        String[] end = new String[5]; // 운행끝 시간을 받아줄 배열
        
        for(int i=0; i<5; i++){
            begin[i] = scan.next(); // ":" 때문에 String으로 받음
        }
        for(int i=0; i<5; i++){
            end[i] = scan.next();
        }
        scan.close();
        
        int beginHour = Integer.parseInt(begin[0]) * 3600; // 시작 시 > 초
        int beginMin = Integer.parseInt(begin[2]) * 60; // 시작 분 > 초
        int beginSecTot = beginHour + beginMin + Integer.parseInt(begin[4]); // 초로 변환한 값
        
        int endHour = Integer.parseInt(end[0]) * 3600; // 운행 끝 시 > 초
        int endMin = Integer.parseInt(end[2]) * 60; // 운행 끝 분 > 초
        int endSecTot = endHour + endMin + Integer.parseInt(end[4]); // 초로 변환한 값
        
        int result = endSecTot - beginSecTot;
        
        // result값이 0보다 작으면 24시를 넘어서 운행한 것이므로 그만큼 더해주면 된다.
        System.out.println(result > 0 ? result : result + 24 * 3600);
    }
}