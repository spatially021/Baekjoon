import java.util.Scanner;

class Main{

    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        int count=scan.nextInt();
        int limit=scan.nextInt();
        int[] a=new int[count];
        int r1,r2;
        int m1,m2;
        for(int i=0;i<count;i++){
            a[i]=scan.nextInt();
        }
        r1=a[0]+a[1]+a[2];
        for(int i=1;i<count-2;i++){
            for(int j=2;j<count-1;j++){
                for(int h=3;h<count;h++){
                    if(i<j&&j<h) {
                        m1 = limit - r1;
                        r2 = a[i] + a[j] + a[h];
                        m2 = limit - r2;
                        if (m1 >= 0 && m2 >= 0) {
                            if (m1 >= m2) r1 = r2;
                        } else if (m1 < 0) r1 = r2;
                    }
                }
            }
        }
        System.out.println(r1);
    }
}