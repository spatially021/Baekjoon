import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int[] input=new int[4];

        for(int i=0;i<4;i++){
            input[i]=scan.nextInt();
        }

        System.out.println(Math.abs((input[0]+input[3])-(input[1]+input[2])));

    }

}