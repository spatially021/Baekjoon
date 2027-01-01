import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        sb.append("Gnomes:").append("\n");

        int cnt = scan.nextInt();

        for (int i = 0; i < cnt; i++) {


            Integer[] arr = new Integer[3];

            for (int n = 0; n < 3; n++) {
                arr[n] = scan.nextInt();
            }

            if(arr[0]<arr[1]&&arr[1]<arr[2]||arr[0]>arr[1]&&arr[1]>arr[2]) sb.append("Ordered").append("\n");
            else sb.append("Unordered").append("\n");

        }

        System.out.println(sb);

    }
}