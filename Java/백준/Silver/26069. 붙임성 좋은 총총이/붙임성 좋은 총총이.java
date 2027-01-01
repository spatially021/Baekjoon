import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        scan.nextLine();
        
        HashSet<String> rainbow=new HashSet<>();
        
        rainbow.add("ChongChong");
        
        for(int i=0;i<cnt;i++){
            String meet1=scan.next();
            String meet2=scan.next();
            
            if(rainbow.contains(meet1)){
                rainbow.add(meet2);
            }else if(rainbow.contains(meet2)){
                rainbow.add(meet1);
            }
            
            
        }
        
        System.out.println(rainbow.size());

        scan.close();
        
    }
}