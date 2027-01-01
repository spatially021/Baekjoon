import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();

        int N=Integer.parseInt(br.readLine());

        switch (N) {
            case 1:
                sb.append(11).append("\n").append("A B C D E F G H J L M");
                break;
            case 2:
            case 3:
                sb.append(9).append("\n").append("A C E F G H I L M");
                break;
            case 4:
                sb.append(9).append("\n").append("A B C E F G H L M");
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                sb.append(8).append("\n").append("A C E F G H L M");
                break;
            case 10:
                sb.append(8).append("\n").append("A B C F G H L M");


        }
        System.out.println(sb);

    }


}
