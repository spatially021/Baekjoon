import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        while (scan.hasNext()) {
            int a=scan.nextInt();
            int shape=scan.nextInt();
    
            sb.append(shape/(a+1)).append("\n");
                
        }


        System.out.println(sb);

        scan.close();

    }
}