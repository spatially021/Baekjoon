import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int listen=scan.nextInt();
        int seen=scan.nextInt();
        
        HashMap<String,Integer> lp=new HashMap<>();
        
        for(int i=0;i<listen;i++){
            lp.put(scan.next(),0);
        }
        
        int counter=0;
        
        String[] dbj=new String[listen];
        for(int i=0;i<seen;i++){
            String name=scan.next();
            if(lp.get(name)!=null){
                dbj[counter]=name;
                counter++;
            }
        }
        
        String[] temp=Arrays.copyOf(dbj, counter);

        System.out.println(counter);
        Arrays.sort(temp);
        
        for(String s:temp){
            System.out.println(s);
        }
        
    }
}