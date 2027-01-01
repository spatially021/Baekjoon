import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        
        num--;
        
        HashSet<String> data=new HashSet<>();
        
        scan.next();
        
        int counter=0;
        for(int i=0;i<num;i++){
            String input=scan.next();
            if(input.equals("ENTER")){
                counter+=data.size();
                data=new HashSet<>();
            }else data.add(input);
        }
        
        counter+=data.size();

        System.out.println(counter);
        scan.close();
        
    }
}