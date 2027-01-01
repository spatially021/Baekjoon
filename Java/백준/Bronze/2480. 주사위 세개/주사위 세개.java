import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int[] in=new int[]{scan.nextInt(),scan.nextInt(),scan.nextInt()};
        
        if(in[0]==in[1]&&in[1]==in[2]) System.out.println(10000+1000*in[0]);
        else if(in[0]==in[1]) System.out.println(1000+100*in[0]);
        else if(in[1]==in[2]) System.out.println(1000+100*in[1]);
        else if(in[0]==in[2]) System.out.println(1000+100*in[0]);
        else{
            Arrays.sort(in);
            System.out.println(in[2]*100);
        }
        
        
    }
}