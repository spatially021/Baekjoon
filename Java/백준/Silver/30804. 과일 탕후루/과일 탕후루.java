import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt();

        ArrayList<Integer> arr=new ArrayList<>();

        for (int i = 0; i < N; i++) {
            arr.add(scan.nextInt());
        }

        System.out.println(slideWindow(arr));

    }

    private static int slideWindow(ArrayList<Integer> arr){
        int maxLen=0;
        Map<Integer, Integer> map=new HashMap<>();
        int left=0;

        for(int right=0;right<arr.size();right++){
            map.put(arr.get(right),map.getOrDefault(arr.get(right),0)+1);

            while (map.size()>2){
                map.put(arr.get(left),map.get(arr.get(left))-1);
                if (map.get(arr.get(left)) == 0) {
                    map.remove(arr.get(left));
                }
                left++;
            }
            maxLen=Math.max(maxLen,right-left+1);
        }

        return maxLen;
    }
}