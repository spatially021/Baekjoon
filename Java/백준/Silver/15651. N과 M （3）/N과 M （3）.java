import java.util.*;

class Main{
    
    private static int[] arr;
    private static StringBuilder sb;
    
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        sb=new StringBuilder();
        
        int N=scan.nextInt(),M=scan.nextInt();
        scan.close();
        arr=new int[M];

        dfs(N, M, 0);
        System.out.println(sb);
    }
    
    private static void dfs(int N, int M,int depth){
        if(depth==M){
            for(int i:arr){
                sb.append(i).append(" ");
            }
            sb.append("\n");
            return;
        }
        
        for(int i=0;i<N;i++){
            arr[depth]=i+1;
            dfs(N,M,depth+1);
        }
    }
}