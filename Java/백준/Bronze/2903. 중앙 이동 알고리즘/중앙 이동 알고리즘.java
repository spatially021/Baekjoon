import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        int num=scan.nextInt();
        int point=9;

        int temp=1;
        for(int i=0;i<num;i++){
            temp*=2;
        }
        temp+=1;
        point=temp*temp;

        System.out.println(point);
    }
}