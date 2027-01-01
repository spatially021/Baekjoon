import java.math.BigInteger;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int cnt = scan.nextInt();/*timetable's count*/

        Timetable[] timetable=new Timetable[cnt];

        for(int i=0;i<cnt;i++){
            timetable[i]=new Timetable(scan.nextInt(),scan.nextInt());/*initiate variables*/
        }

        scan.close();

        Arrays.sort(timetable, new Comparator<Timetable>() {
            @Override
            public int compare(Timetable o1, Timetable o2) {
                if(o1.end==o2.end) return o1.start-o2.start;
                return o1.end-o2.end;
            }
        });/*sorting array to compare easily*/

        int counter=0;
        int end=-1;

        for(int i=0;i<cnt;i++){
            if(end<=timetable[i].start){
                end=timetable[i].end;
                counter++;
            }
        }

        System.out.println(counter);

    }
}

class Timetable{
    int start;
    int end;
    Timetable(int start,int end){
        this.start=start;
        this.end=end;
    }
}
