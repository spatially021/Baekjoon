import java.util.*;

class Main{
    public static void main(String[] args){
        

        Scanner scan=new Scanner(System.in);

        int goal=scan.nextInt();
        scan.close();
        
        int counter=0;

        while (goal!=0) {

            counter+=goal%2;
            goal/=2;
            
        }

        System.out.println(counter);
    }
}