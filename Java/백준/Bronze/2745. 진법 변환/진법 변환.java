import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);

        String str=scan.next();
        int bin=scan.nextInt();

        int temp=1;
        int sum=0;

        for(int i=str.length()-1;i>=0;i--){

            char c=str.charAt(i);

            if(c>='A'&&c<='Z'){
                sum+=(c-'A'+10)*temp;
            }else{
                sum+=(c-'0')*temp;
            }

            temp*=bin;

        }

        System.out.println(sum);

        scan.close();
    }
}