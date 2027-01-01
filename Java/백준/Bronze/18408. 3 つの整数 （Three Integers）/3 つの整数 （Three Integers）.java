import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int counter=0;

        for(int i=0;i<3;i++){
            if(Integer.parseInt(st.nextToken())==1) counter++;
        }

     System.out.println(counter>=2?1:2);

    }

}
