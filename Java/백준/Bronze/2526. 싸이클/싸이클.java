import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        int N=scan.nextInt(),P=scan.nextInt();
        scan.close();
        int num=N;
        HashSet<Integer> hashset=new HashSet<>();
        
        hashset.add(N);
        
        StringBuilder sb=new StringBuilder();

        sb.append(N).append(",");

        StringBuilder temp=new StringBuilder();
        int start=-1;
        
        while(true){
            
            num=num*N%P;
            sb.append(num).append(",");



            if(hashset.contains(num)){
                if(start==-1) {
                    start=num;
                    temp.append(num).append(",");
                }
                else {
                    if(start==num){
                        String s=sb.toString();
                        if(s.contains(temp.toString())){
                            break;
                        }else{
                            temp.delete(0, temp.length());
                            start=-1;
                        }
                    }else{
                        temp.append(num).append(",");
                    }
                }
            }

            hashset.add(num);

        }

  

        String[] S=temp.toString().split(",");

        System.out.println(S.length);
    }
}