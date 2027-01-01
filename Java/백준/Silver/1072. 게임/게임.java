import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        long X=scan.nextLong(),Y=scan.nextLong();

        long Z=Y*100/X;

        int result=-1;

        if(Z<99){
            result=(int)Math.ceil((100*Y-X*(Z+1))/(double)(Z-99));
        }

        System.out.println(result);

    }
}
