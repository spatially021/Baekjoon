import java.lang.reflect.Array;
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int cnt= scan.nextInt();

        String[] arr=new String[cnt];

        for(int i=0;i<cnt;i++){
            arr[i]=scan.next();
        }

        int max=arr[0].length();
        int index=max;
        while(true){

            String[] temp=new String[cnt];

            for(int i=0;i<cnt;i++){
                temp[i]=arr[i].substring(max-index);
            }


            List<String> list=Arrays.asList(temp);

            HashSet<String> set=new HashSet<>(list);

            if(set.size()!=cnt) break;
            else index--;
        }

        System.out.println(index+1);

    }
}