import java.util.*;

public class Main {


    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        ArrayList<Coor> arr=new ArrayList<>();

        for(int i=0;i<cnt;i++){
            arr.add(new Coor(scan.nextInt(),i));
        }

        arr.sort((o1, o2) -> o1.num - o2.num);

        int before=arr.get(0).num;
        arr.get(0).num=0;
        int index=0;
        for(int i=1;i<cnt;i++) {

            if (arr.get(i).num > before) {
                index++;
                before = arr.get(i).num;
                arr.get(i).num = index;
            } else {
                arr.get(i).num = index;
            }
        }

        arr.sort((o1,o2)->o1.index-o2.index);

        for(Coor c:arr){
            sb.append(c.num).append(" ");
        }

        System.out.println(sb);

    }
}

class Coor{
    int num;
    int index;

    Coor(int num, int index){
        this.num=num;
        this.index=index;
    }


}