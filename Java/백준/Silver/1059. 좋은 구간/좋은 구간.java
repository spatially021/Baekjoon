import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int L = scan.nextInt();
        int[] arr = new int[L];

        for (int i = 0; i < L; i++) {
            arr[i] = scan.nextInt();
        }

        int n = scan.nextInt();

        Arrays.sort(arr);

        int min = -1, max = arr[arr.length-1];

        for (int i : arr) {

            if (n > i) min = i;
            else {
                max = i;
                break;
            }
        }

        int counter=0;
        min=min==-1?1:min+1;
        for(int i=min;i<max;i++){
            for(int j=i+1;j<max;j++){
                if(i<=n&&n<=j) counter++;
            }
        }

        System.out.println(counter);

    }
}
