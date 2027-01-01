import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        ArrayList<Integer> arr=new ArrayList<>();
        ArrayList<Integer> index=new ArrayList<>();

        for(int i=0;i<cnt;i++){
            arr.add(scan.nextInt());
            index.add(i+1);
        }
        
        scan.close();

        StringBuilder sb=new StringBuilder();
        
        int counter=1;
        
        while(!arr.isEmpty()){
            sb.append(index.get(counter-1)).append(" ");
            int temp=arr.get(counter-1)>0?counter+arr.get(counter-1)-1:counter+arr.get(counter-1);
            arr.remove(counter-1);
            index.remove(counter-1);

            if(arr.size()==0) break;

            counter=temp;
            if(counter<=0){
                if(counter==0) counter=arr.size();
                while(counter<0){
                    counter =counter+arr.size()==0?arr.size():counter+arr.size();
                }
            }
            else counter=counter%arr.size()!=0?counter%arr.size():arr.size();
        }
        
        System.out.println(sb);
        
    }
}