import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt = scan.nextInt();

        int[][] arr=new int[cnt][2];

        for (int i = 0; i < cnt; i++) {
            arr[i][1]=scan.nextInt();
            arr[i][0]=scan.nextInt();
        }

        scan.close();

        Arrays.sort(arr,(e1,e2)->{
            if(e1[0]==e2[0]){
                return e1[1]-e2[1];
            }else{
                return e1[0]-e2[0];
            }
        });

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < cnt; i++) {
            sb.append(arr[i][1]).append(" ").append(arr[i][0]).append("\n");
        }

        System.out.println(sb);

    }
}