import java.util.Scanner;

class Main{
    static int rest=1;
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        int a=scan.nextInt();
        int result=-1;
        if(a==0) result=1;
        else{
            for(int i=1;i<=a;i++){
                result=factorial(i);
                rest=result;
            }
        }
        System.out.println(result);
    }

    static int factorial(int in){
        return in*rest;
    }
}
