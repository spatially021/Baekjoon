import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb=new StringBuilder();

        int count=Integer.parseInt(br.readLine());
        int[] a=new int[count];
        for(int i=0;i<count;i++){
            a[i]=Integer.parseInt(br.readLine());
        }
        Arrays.sort(a);

        for(int i=0;i<count;i++){
            sb.append(a[i]).append("\n");
        }
        System.out.println(sb);
    }
}