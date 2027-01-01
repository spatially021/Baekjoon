import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int input=scan.nextInt();

        int temp= (int) Math.floor(Math.pow(input,0.5));


        System.out.printf("The largest square has side length %d.",temp);

    }

}