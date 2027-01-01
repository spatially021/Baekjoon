import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int L=scan.nextInt(),R=scan.nextInt();

        int counter=0;

        int temp=R;

        long len=1;

        while (temp>0){
            temp/=10;
            len*=10;
        }
        int cnt=0;
        len/=10;
        while (len>0){
            long l=(L/len)%10;
            long r=(R/len)%10;
            len/=10;

            if(l!=r) break;
            else{
                if(l == 8) counter++;
            }
            cnt++;
        }

        System.out.println(counter);

    }
}