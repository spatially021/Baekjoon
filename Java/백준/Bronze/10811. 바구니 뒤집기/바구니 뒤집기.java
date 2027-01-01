import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int len = scan.nextInt();
        int cnt = scan.nextInt();

        int[] arr = new int[len];

        for (int i = 0; i < len; i++) {
            arr[i] = i + 1;
        }

        for (int i = 0; i < cnt; i++) {

            int start = scan.nextInt();
            int end = scan.nextInt();

            int re = (end - start + 1) / 2;

            for (int n = 0; n < re; n++) {
                int temp = arr[start + n - 1];
                arr[start + n - 1] = arr[end - n - 1];
                arr[end - n - 1] = temp;
            }

        }

        StringBuilder sb=new StringBuilder();

        for(int i:arr){
            sb.append(i).append(" ");
        }

        System.out.println(sb);

    }
}