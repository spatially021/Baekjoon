import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] a = new int[9];
        int x = 0;
        int y = 0;
        int result = 0;
        for (int i = 0; i < 9; i++) {
            a[i] = scan.nextInt();
        }
        while (true) {
            if (a[x] >= a[y]) y++;
            else if (a[x] < a[y]) x++;
            if(x==8||y==8) break;
        }
        if (a[x] > a[y]) result = x;
        else result = y;
        System.out.println(a[result]);
        System.out.println(result+1);

    }
}