import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int cnt=scan.nextInt();
        
        for(int i=0;i<cnt;i++){
         
            int a=scan.nextInt();
            int b=scan.nextInt();
            
            int mul=a*b;
            
            if(a<b){
                int temp=a;
                a=b;
                b=temp;
            }
            int rest=0;
            while(true){

                if(a%b==0) {
                    rest=b;
                    break;
                }
                else {

                    int temp=b;
                    b=a%b;
                    a=temp;
                }
                
            }
            
            System.out.println(mul/rest);
            
        }
        
        
    }
    
    
}