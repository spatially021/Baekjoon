import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);

        int[] arr=new int[4];

        for(int i=0;i<4;i++){
            arr[i]= scan.nextInt();
        }

        boolean rise=true;
        boolean dive=true;
        boolean cons=true;

        int before=arr[0];

        for(int i=1;i<4;i++){
            if(before<arr[i]){
                cons=false;
                dive=false;
            }else if(before>arr[i]){
                cons=false;
                rise=false;
            }else{
                rise=false;
                dive=false;
            }
            before=arr[i];
        }

        if(rise) System.out.println("Fish Rising");
        else if(dive) System.out.println("Fish Diving");
        else if(cons) System.out.println("Fish At Constant Depth");
        else System.out.println("No Fish");

    }
}