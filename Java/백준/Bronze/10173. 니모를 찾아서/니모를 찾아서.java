import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        StringBuilder sb=new StringBuilder();

        while(true){
            
            String[] input=scan.nextLine().split(" ");
            
            if(input[0].equals("EOI")) break;
            boolean end=false;
            for(String s:input){
                s=s.replaceAll("[^ㄱ-ㅎㅏ-ㅣ가-힣a-zA-Z0-9]", "");
                s=s.toLowerCase();
                if(s.equals("nemo")){
                    sb.append("Found").append("\n");
                    end=true;
                    break;
                }
            }
           if(!end) sb.append("Missing").append("\n");
            
        }
        scan.close();
        System.out.println(sb);
        
    }
}