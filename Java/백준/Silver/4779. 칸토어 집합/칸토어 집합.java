import java.util.*;


class Main{
    
    static char[] temp;
    
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        while(scan.hasNext()){
            StringBuilder sb=new StringBuilder();
        
            int num=scan.nextInt();
            int pow=(int)Math.pow(3,num);
            char[] C=new char[pow];
            temp=new char[pow];
            Arrays.fill(C,'-');
            split(C, pow, 0);
            for(char c:C){
                sb.append(c);
            }
            System.out.println(sb);
        }
        scan.close();

    }
    
    
    static void split(char[] C,int len,int start){
         
        if(len>1){
            int t=len/3;
            for(int i=0;i<t;i++){
                C[t+i+start]=' ';
            }
            
            split(C,t,start);
            split(C,t,t*2+start);
            
         }else return;
    }
}