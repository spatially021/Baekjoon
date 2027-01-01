import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] input1=scan.next().split("");
        String[] input2=scan.next().split("");

        long[] num1=new long[input1.length];
        long[] num2=new long[input2.length];

        long sum=0;

        for(int i=0;i<input1.length;i++){
            num1[i]=Integer.parseInt(input1[i]);
        }

        for(int i=0;i<input2.length;i++){
            num2[i]=Integer.parseInt(input2[i]);
        }
        for(long i:num1){
            for(long j:num2){
                sum+=i*j;
            }
        }

        System.out.println(sum);

    }
}

