import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        br.readLine();

        char[] c1=br.readLine().toCharArray();
        char[] c2=br.readLine().toCharArray();

        int counter=0;

        for(int i=0;i<c1.length;i++){
            if(c1[i]=='C'&&c1[i]==c2[i]) counter++;
        }

        System.out.println(counter);

    }


}
