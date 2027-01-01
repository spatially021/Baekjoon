import java.io.*;
import java.util.StringTokenizer;

class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st=new StringTokenizer(br.readLine()," ");

       int size=Integer.parseInt(st.nextToken());

       int temp=Integer.parseInt(st.nextToken());

       int h=Math.max(temp,size-temp);

       temp=Integer.parseInt(st.nextToken());

       int v=Math.max(temp,size-temp);

       System.out.println(h*v*4);

    }
}