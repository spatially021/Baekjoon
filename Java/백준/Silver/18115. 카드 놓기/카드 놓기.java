import java.io.*;
import java.lang.reflect.Array;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();
        StringTokenizer st;

        int N=Integer.parseInt(br.readLine());

        st=new StringTokenizer(new StringBuilder(br.readLine()).reverse().toString()," ");

        Deque<Integer> deque=new LinkedList<>();

        for(int i=1;i<N+1;i++){
            int input=Integer.parseInt(st.nextToken());

            if(input==1) deque.addFirst(i);
            else if(input==3) deque.addLast(i);
            else{
                int top=deque.removeFirst();
                deque.addFirst(i);
                deque.addFirst(top);
            }
        }

        while (!deque.isEmpty()){
            sb.append(deque.removeFirst()).append(" ");
        }

        System.out.println(sb);
    }

}
