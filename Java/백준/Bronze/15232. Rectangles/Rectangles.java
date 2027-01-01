import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner scan=new Scanner(System.in);
        
        int col=scan.nextInt(),row=scan.nextInt();
        scan.close();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<col;i++){
            for(int j=0;j<row;j++){
                sb.append("*");
            }
            sb.append("\n");
        }

        System.out.println(sb);

    }
}