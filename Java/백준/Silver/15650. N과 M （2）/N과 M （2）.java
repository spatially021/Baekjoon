import java.util.Scanner;

class Main{
    
    private static int[] arr;
    private static boolean[] visit;
   
    
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int N=scan.nextInt(),M=scan.nextInt();
        scan.close();
        arr=new int[M];
        visit=new boolean[N];
        dfs(N, M, 0);
    }
    
    private static void dfs(int N, int M,int depth){
        if(depth==M){
            for(int i:arr){
                System.out.print(i+" ");
            }
            System.out.println();
            return;
        }
        
        for(int i=0;i<N;i++){
            if(!visit[i]){
                if(depth==0){
                    arr[depth]=i+1;
                    visit[i]=true;
                    dfs(N,M,depth+1);
                    visit[i]=false;                    
                }else{
                    if(arr[depth-1]<i+1){
                        arr[depth]=i+1;
                         visit[i]=true;
                         dfs(N,M,depth+1);
                         visit[i]=false;
                     }
                }

            }
        }
        
        
    }
}