import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

        StringBuilder sb=new StringBuilder();
        int index=1;
        while(true){
            String input=scan.nextLine();
            if(input.equals("0"))break;
            sb.append("Case ").append(index).append(": Sorting... done!\n");
            index++;
        }
        scan.close();
        System.out.println(sb);
    }
}