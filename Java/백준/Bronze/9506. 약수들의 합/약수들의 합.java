import java.util.ArrayList;
import java.util.Scanner;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);

        while(true){
            int num=scan.nextInt();
            if(num==-1) break;

            ArrayList<Integer> arr=new ArrayList<>();

            for(int i=1;i<num;i++){
                if(num%i==0) arr.add(i);
            }

            int temp=0;

            for(final int i:arr){
                temp+=i;
            }

            if(temp==num){
                System.out.print(num+" = ");
                for(int i=0;i<arr.size();i++){
                    System.out.print(arr.get(i)+" ");
                    if(i!=arr.size()-1) System.out.print("+ ");
                }
                System.out.println();
            }else System.out.println(num+" is NOT perfect.");
        }

    }
}