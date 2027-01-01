import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        int cnt=scan.nextInt();
        int[] num=new int[cnt];

        for(int i=0;i<cnt;i++){
            num[i]=scan.nextInt();
        }

        int com=scan.nextInt();

        int counter=0;

        for(int i:num){
            if(com==i) counter++;
        }

        System.out.println(counter);
    }
}