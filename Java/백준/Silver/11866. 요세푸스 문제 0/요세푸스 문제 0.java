import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int num=scan.nextInt();
        
        int cnt=scan.nextInt();
        
        ArrayList<Integer> arr=new ArrayList<>();
        
        for(int i=1;i<=num;i++){
            arr.add(i);
        }
        
        StringBuilder sb=new StringBuilder();
        
        sb.append("<");
        
        
        int counter=cnt;



        while(arr.size()>0){
            sb.append(arr.get(counter-1)).append(", ");
            
            arr.remove(counter-1);
            
            num--;
            if(num==0) break;
            counter=(counter+cnt-1)%num!=0?(counter+cnt-1)%num:num;
            
        }
        
         sb.deleteCharAt(sb.length() - 1);
         sb.deleteCharAt(sb.length() - 1);
         sb.append(">");
     
        System.out.println(sb);

         scan.close();
    }
}