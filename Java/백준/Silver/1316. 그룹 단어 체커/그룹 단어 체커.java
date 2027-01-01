import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        int counter=0;
        
        for(int i=0;i<cnt;i++){
            String input=scan.next();
            String before="";
            HashSet<String> set=new HashSet<>();
            
            boolean is=true;
            for(int j=0;j<input.length();j++){
                String s=String.valueOf(input.charAt(j));
                if(set.contains(s)){
                    if(!before.equals(s)){
                        is=false;
                        break;
                    }
                }else{
                    set.add(s);
                }
                before=s;
            }

            if(is) counter++;
            
        }
        scan.close();
        System.out.println(counter);
        
    }
}