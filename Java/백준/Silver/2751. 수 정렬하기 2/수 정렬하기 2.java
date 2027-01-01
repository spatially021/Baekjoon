import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.Arrays;

class Main{
    public static void main(String[] args) throws IOException {
        Scanner scan=new Scanner(System.in);
        int count=scan.nextInt();
        ArrayList<Integer> list=new ArrayList<>();
        for(int i=0;i<count;i++){
            list.add(scan.nextInt());
        }
        StringBuffer sb=new StringBuffer();
        Collections.sort(list);
        BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
        for(int value:list){
            sb.append(value).append("\n");
        }
//        bw.write(sb+"");
        System.out.println(sb);
    }
}