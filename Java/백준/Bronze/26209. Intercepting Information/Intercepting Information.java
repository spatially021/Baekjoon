import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        boolean succeed=true;

        for(int i=0;i<8;i++){
            int n=scan.nextInt();
            if(n!=0&&n!=1){
                succeed=false;
                break;
            }
        }
        scan.close();
        System.out.println(succeed?"S":"F");
    }
}