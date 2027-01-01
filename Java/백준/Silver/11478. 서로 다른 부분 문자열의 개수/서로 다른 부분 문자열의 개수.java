import java.util.*;

class Main{
    public static void main(String[] args){

        Scanner scan=new Scanner(System.in);
        
        String input=scan.next();
        
        int num=input.length();
        

        HashSet<String> value=new HashSet<>();

        
        for(int i=1;i<num;i++){
            
            for(int j=0;j+i<=num;j++){
                
                value.add(input.substring(j, j+i));
            
            }
            
        }
        
        System.out.println(value.size()+1);


        scan.close();
        
    }
}