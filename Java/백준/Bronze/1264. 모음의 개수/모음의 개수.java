import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        StringBuilder sb=new StringBuilder();
        
        while(true){
            String input=scan.nextLine();
            if(input.equals("#")) break;
            String[] S=input.split("");
            int counter=0;
            for(String s:S){
                if(s.equals("a")||s.equals("e")||s.equals("o")
                   ||s.equals("u")||s.equals("i")
                   ||s.equals("A")||s.equals("E")||s.equals("O")||s.equals("U")||s.equals("I")){
                    counter++;
                }
            }
            
            sb.append(counter).append("\n");
        }
        
        System.out.println(sb);
        
    }
}