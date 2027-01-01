import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

		int price=scan.nextInt();

		scan.close();

		System.out.println(price*10/11);

    }
}