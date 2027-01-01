import java.util.Scanner;
import java.util.HashMap;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int in=scan.nextInt();
        int out=scan.nextInt();
        
        HashMap<String,Integer> dic=new HashMap<>();
        HashMap<Integer,String> dic_=new HashMap<>();

        for(int i=0;i<in;i++){
        String name=scan.next();

            dic.put(name,i+1);
            dic_.put(i+1, name);
        }
        
        for(int i=0;i<out;i++){
            String input=scan.next();
            
            if(input.chars().allMatch(Character::isDigit)){
                int num=Integer.parseInt(input);
                System.out.println(dic_.get(num));
                
            }else{
             System.out.println(dic.get(input));   
            }
        }
        
    }
}