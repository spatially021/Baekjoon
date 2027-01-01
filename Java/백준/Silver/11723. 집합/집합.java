import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        HashSet<Integer> set=new HashSet<>();
        
        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            
            String input=scan.next();
            
            switch(input){
                case "add":
                    set.add(scan.nextInt());
                    break;
                case "remove":
                    set.remove(scan.nextInt());
                    break;
                case "check":
                    sb.append(set.contains(scan.nextInt())?1:0).append("\n");
                    break;
                case "toggle":
                    int num=scan.nextInt();
                    if(set.contains(num)) set.remove(num);
                    else set.add(num);
                    break;
                case "all":
                    set.clear();
                    for(int n=0;n<20;n++){
                        set.add(n+1);
                    }
                    break;
                case "empty":
                    set.clear();
                    break;
                        
            }
            
        }
        scan.close();
        
        System.out.println(sb);

    }
}