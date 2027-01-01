import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        String[] S=new String[cnt];
        scan.nextLine();
        for(int i=0;i<cnt;i++){
            S[i]=scan.nextLine();
        }
        scan.close();
        int len=S[0].length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<len;i++){
            String str=Character.toString(S[0].charAt(i));
            boolean dif=false;
            for(String s:S){
                if(!str.equals(Character.toString(s.charAt(i)))){
                    dif=true;
                    break;
                }
            }

            sb.append(dif?"?":str);
        }

        System.out.println(sb);

    }
}