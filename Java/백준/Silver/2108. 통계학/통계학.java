import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        int sum=0;
        int middle=cnt/2;
        
        ArrayList<Integer> arr=new ArrayList<>();
        
        HashMap<Integer,Integer> map=new HashMap<>();
        
        for(int i=0;i<cnt;i++){
            int in=scan.nextInt();
            arr.add(in);

            if(map.get(in)==null) map.put(in, 1);
            else map.put(in, map.get(in)+1);
        
            sum+=in;
        }

        scan.close();

        
        StringBuilder sb=new StringBuilder();
        
        sb.append((int)Math.round(sum/(double)(cnt))).append("\n");
        
        Collections.sort(arr);
        
        sb.append(arr.get(middle)).append("\n");
        
        HashSet<Integer> max=new HashSet<>();

        int value=0;

        for(int i:arr){

            if(map.get(i)>value) {
                max.clear();
                max.add(i);
                value=map.get(i);
            }
            else if(map.get(i)==value){
                max.add(i);
            }

        }

        ArrayList<Integer> temp=new ArrayList<>(max);

        Collections.sort(temp);

        sb.append(temp.size()==1?temp.get(0):temp.get(1)).append("\n");
        
        sb.append(arr.get(cnt-1)-arr.get(0)).append("\n");
        
        System.out.println(sb);
        
    }
}