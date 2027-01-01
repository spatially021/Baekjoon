import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int A= scan.nextInt(),B=scan.nextInt();

        int counter=0;

        for(int i=A;i<=B;i++){
            if(isUnder(i)) {
                counter++;
            }
        }

        System.out.println(counter);

    }


    private static boolean isUnder(int num){

        int counter=0;

        for(int i=2;i<=Math.sqrt(num);i++){
            while (num%i==0){
                num/=i;
                counter++;
            }
        }
        if(num!=1) counter++;


        return isPrime(counter);

    }


    private static boolean isPrime(int num){

        if(num==0||num==1) return false;
        for(int i=2;i<num;i++){
            if(num%i==0) return false;
        }
        return true;
    }


}