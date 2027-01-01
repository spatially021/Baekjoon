import java.util.Scanner;

class Main{
    private static int counter=0;
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        scan.close();
        StringBuilder sb=new StringBuilder();
        fib(cnt);
        sb.append(counter).append(" ");
        counter=0;
        fibonacci(cnt);
        sb.append(counter);
    
        System.out.println(sb);
    }

    
    private static int fibonacci(int n){
        int[] arr=new int[n];
        arr[0]=0;
        arr[1]=1;
        
        for(int i=2;i<n;i++){
            arr[i]=arr[i-1]+arr[i-2];
            counter++;
            
        }
        return arr[n-1];
    }

    private static int fib(int n){
        if(n==1||n==2){
            counter++;
            return 1;
        }else {
            return fib(n-1)+fib(n-2);
        }

    }
}