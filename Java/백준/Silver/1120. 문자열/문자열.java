import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);


        String A=scan.next(),B = scan.next();

        int result=50;

        for(int i=0;i<=B.length()-A.length();i++){
            int cnt=0;
            for(int j=0;j<A.length();j++){

                if(A.charAt(j)!=B.charAt(i+j)) cnt++;

            }

            result=Math.min(result,cnt);
        }

        System.out.println(result);

    }
}
