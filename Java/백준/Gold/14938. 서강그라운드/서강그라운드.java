import java.io.*;
import java.util.*;

public class Main {

    private static Node[] nodes;

    private static int n;
    private static int m;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine(), " ");

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        nodes = new Node[n + 1];

        st = new StringTokenizer(br.readLine(), " ");

        for (int i = 1; i <= n; i++) {
            nodes[i] = new Node(i);
            nodes[i].itemCount=Integer.parseInt(st.nextToken());
        }

        for(int i=0;i<r;i++){

            st=new StringTokenizer(br.readLine()," ");
            int from=Integer.parseInt(st.nextToken());
            int to=Integer.parseInt(st.nextToken());
            int distance=Integer.parseInt(st.nextToken());

            nodes[from].connected.add(new Line(to,distance));
            nodes[to].connected.add(new Line(from,distance));

        }

        int max=-1;

        for(int i=1;i<=n;i++){
            max=Math.max(max,dijkstra(i));
        }

        System.out.println(max);

    }

    private static int dijkstra(int start){

        int[] dist=new int[n+1];

        Arrays.fill(dist,Integer.MAX_VALUE);

        dist[start]=0;

        PriorityQueue<Integer> pq=new PriorityQueue<>();

        pq.add(start);

        while (!pq.isEmpty()){

            int u=pq.poll();

            for(Line l:nodes[u].connected){

                int alt=dist[u]+l.distance;

                if(alt<dist[l.to]&&alt<=m){
                    dist[l.to]=alt;
                    pq.add(l.to);
                }
            }
        }

        int cnt=0;

        for(int i=1;i<=n;i++){
            if(dist[i]!=Integer.MAX_VALUE) cnt+=nodes[i].itemCount;
        }

        return cnt;

    }

    private static class Node {

        final int index;
        ArrayList<Line> connected = new ArrayList<>();
        protected int itemCount;

        public Node(int i) {
            index = i;
        }

    }

    private static class Line{
       final int to;
       final int distance;

        private Line(int i, int distance) {
            to = i;
            this.distance = distance;
        }
    }

}
