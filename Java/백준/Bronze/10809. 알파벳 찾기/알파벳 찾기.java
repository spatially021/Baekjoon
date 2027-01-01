import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String input=scan.next();

        int[] arr=new int['z'-'a'+1];

        Arrays.fill(arr,-1);


        for(int i='a';i<'z'+1;i++){

            for(int n=0;n<input.length();n++){
                if(input.charAt(n)==i){
                    arr[i-'a']=n;
                    break;
                }
            }
        }

        StringBuilder sb=new StringBuilder();

        for(int i:arr){
            sb.append(i).append(" ");
        }

        System.out.println(sb);

        scan.close();
    }
}