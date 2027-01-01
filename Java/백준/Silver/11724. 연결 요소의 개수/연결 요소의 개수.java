import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Scanner;

public class Main {
   private static List<Integer> list[];
   private static boolean check[];
   public static void main(String[] args) {
      
      Scanner scan = new Scanner(System.in);
      
      int N=scan.nextInt(),M=scan.nextInt();

      list=new ArrayList[N+1];
      check=new boolean[N+1];

      for(int i=1;i<N+1;i++){
         list[i]=new ArrayList<>();
      }

      for(int i=0;i<M;i++){
         int a=scan.nextInt(),b=scan.nextInt();

         list[a].add(b);
         list[b].add(a);
      }

      int result=0;

      for(int i=1;i<=N;i++){
         if(check[i]) continue;

         bfs(i);
         result++;

      }

      System.out.println(result);

   }

   private static void bfs(int node){

      Queue<Integer> queue=new LinkedList<>();

      queue.add(node);
      check[node]=true;

      while (!queue.isEmpty()) {
         int num1=queue.remove();
         for(int i=0;i<list[num1].size();i++){

            int num2=list[num1].get(i);

            if(!check[num2]){
               queue.add(num2);
               check[num2]=true;
            }
         
         }
      }

   }

}
