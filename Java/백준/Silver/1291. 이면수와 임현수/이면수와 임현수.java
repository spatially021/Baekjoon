import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int num=scan.nextInt();
        scan.close();
        boolean le=isLe(num);
        boolean lem=isLem(num);

        if(le&&lem) System.out.println(4);
        else if(le) System.out.println(1);
        else if(lem) System.out.println(2);
        else System.out.println(3);

    }

    private static boolean isLe(int num){

        if(num==5||num<4) return false;

        int digit=0;
        int temp=num;

        while(temp>0){
            digit+=temp%10;
            temp/=10;
        }

        return digit % 2 != 0;
    }

    private static boolean isLem(int num){

        if(num==2||num==4) return true;
        if(isPrime(num)) return false;
        int factor=factors(num);

        return factor % 2 == 0;

    }

    private static boolean isPrime(int num){
        for(int i=2;i<Math.pow(num,0.5);i++){
            if(num%i==0) return false;
        }
        return true;
    }

    private static int factors(int num){
        Set<Integer> set=new HashSet<>();
        for(int i = 2; i <= Math.sqrt(num); i++) {	// 또는 i * i <= N
            while(num % i == 0) {
                num /= i;
                set.add(i);
            }
        }

        if(num != 1) {
            set.add(num);
        }

        return set.size();
    }
}