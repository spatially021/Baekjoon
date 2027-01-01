import java.util.Scanner;

class Main { 

    public static void main(String[] args)  {

        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        String input=scan.next();

        for(char c:input.toCharArray()){
            if(c>=65&&c<=90) sb.append(Character.toString(c+32));
            else sb.append(Character.toString(c-32));
        }

        System.out.println(sb   );

        scan.close();

    }
}