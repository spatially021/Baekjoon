import java.util.Scanner;
import java.util.HashMap;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        HashMap<String,Integer> set=new HashMap<>();
        
        int fCnt=scan.nextInt();
        int sCnt=scan.nextInt();
        scan.nextLine();
        
        int counter=0;
        
        for(int i=0;i<fCnt;i++){
            set.put(scan.nextLine(),0);
        }
        
        for(int i=0;i<sCnt;i++){
            if(set.get(scan.nextLine())!=null) counter++;
        }
        
        System.out.println(counter);
        
    }
}