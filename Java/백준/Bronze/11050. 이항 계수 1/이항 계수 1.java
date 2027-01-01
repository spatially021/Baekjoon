import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        System.out.println(combi(scan.nextInt(),scan.nextInt()));
        
        scan.close();

    }
    
    
    static int combi(int N, int K){
        int sum=1;
        int temp=N;
        for(int i=0;i<K;i++){
                sum*=temp;
                temp--;
        }

        int sum2=1;
        for(int i=1;i<=K;i++){
            sum2*=i;
        }
        return sum/sum2;
        
    }
}