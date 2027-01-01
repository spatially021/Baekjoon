import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        while(true){

            float weight=scan.nextFloat();

            if(weight==-1) break;

            sb.append("Objects weighing ").append(String.format("%.2f", weight)).append(" on Earth will weigh ").append(String.format("%.2f",weight*0.167f)).append(" on the moon.").append("\n");

        }

        System.out.println(sb);

    }
}