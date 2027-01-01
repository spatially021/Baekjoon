import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        scan.nextLine();
        String input=scan.nextLine();
        String[] S=input.split("");
        scan.close();
        int counter=0;
        
        for(String s:S){
            if(s.equals("a")||s.equals("i")||s.equals("u")||s.equals("e")||s.equals("o")) counter++;
        }
        System.out.println(counter);
    }
}