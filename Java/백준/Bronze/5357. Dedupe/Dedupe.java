import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        StringBuilder sb=new StringBuilder();

        int cnt=scan.nextInt();

        for(int q=0;q<cnt;q++){

            String s=scan.next();
            char before='a';

            StringBuilder temp=new StringBuilder();

            for(char c:s.toCharArray()){
                if(c!=before){
                    temp.append(Character.toString(c));
                    before=c;
                }
            }

            sb.append(temp).append("\n");

        }

        System.out.println(sb);

    }
}