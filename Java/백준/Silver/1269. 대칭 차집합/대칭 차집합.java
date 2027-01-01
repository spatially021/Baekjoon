import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int a=scan.nextInt();
        int b=scan.nextInt();
        
        HashMap<Integer,Integer> setA=new HashMap<>();
        ArrayList<Integer> setA_=new ArrayList<>();
        
        HashMap<Integer,Integer> setB=new HashMap<>();
        ArrayList<Integer> setB_=new ArrayList<>();
        
        for(int i=0;i<a;i++){
            int t=scan.nextInt();
            setA.put(t,0);
            setA_.add(t);
        }
        
        for(int i=0;i<b;i++){
            int t=scan.nextInt();
            setB.put(t,0);
            setB_.add(t);
        }
        
        int counter=0;
        
        for(int i:setA_){
            if(setB.get(i)==null) counter++;
        }
        
        for(int i:setB_){
            if(setA.get(i)==null) counter++;
        }
        
        System.out.println(counter);
        
    }
}