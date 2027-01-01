import java.util.Scanner;

class Main{

    static   int[] a = new int[30];


    public static void main(String[] args) {
        a[0]=0;
        a[1]=1;
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        for (int i = 0; i <= num; i++) {
            ar(i);
        }
        System.out.println(a[num]);
    }
    static void ar(int in){
        if(in<2){

        }else{
            a[in]=a[in-1]+a[in-2];

        }
    }
}