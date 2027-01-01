    import java.util.Scanner;

    class Main{
        public static void main(String[] args){
            
            Scanner scan=new Scanner(System.in);

            int box=scan.nextInt();
            int small=scan.nextInt();
            scan.close();

            int count=box*8+small*3;

            System.out.println(count-28);
        }
    }