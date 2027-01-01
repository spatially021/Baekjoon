import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

        String input=scan.next();

        System.out.println((input.equals("N")||input.equals("n"))?"Naver D2":"Naver Whale");

        scan.close();


    }
}