import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int cnt=scan.nextInt();
        StringBuilder sb=new StringBuilder();

        for(int q=0;q<cnt;q++){
            int cnt2=scan.nextInt();
            HashMap<String, Integer> map=new HashMap<>();
            for(int p=0;p<cnt2;p++){
                String s=scan.next();
                s=scan.next();
                if(map.containsKey(s)) map.put(s, map.get(s)+1);
                else map.put(s,1);
            }

            int counter=1;

            for(int i:map.values()){
                counter*=i+1;
            }

            sb.append(counter-1).append("\n");   
        }

        scan.close();
        System.out.println(sb);
    }

}