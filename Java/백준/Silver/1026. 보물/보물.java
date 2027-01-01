import java.util.*;

class Main{
    public static void main(String[] args){
        

        Scanner scan=new Scanner(System.in);

        int cnt=scan.nextInt();

        int[] A=new int[cnt];
        Integer[] B=new Integer[cnt];

        scan.nextLine();
        for(int i=0;i<cnt;i++){
            A[i]=scan.nextInt();
        }

        for(int i=0;i<cnt;i++){
            B[i]=scan.nextInt();
        }

        scan.close();

        Arrays.sort(A);
        Arrays.sort(B,Comparator.reverseOrder());

        int sum=0;

        for(int i=0;i<cnt;i++){
            sum+=A[i]*B[i];
        }

        System.out.println(sum);
        

    }
}