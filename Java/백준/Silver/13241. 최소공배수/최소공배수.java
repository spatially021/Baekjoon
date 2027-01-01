import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        
         
            long a=scan.nextInt();
            long b=scan.nextInt();
            
            long mul=a*b;
            
            if(a<b){
                long temp=a;
                a=b;
                b=temp;
            }
            long rest=0;
            while(true){

                if(a%b==0) {
                    rest=b;
                    break;
                }
                else {

                    long temp=b;
                    b=a%b;
                    a=temp;
                }
                
            }
            
            System.out.println(mul/rest);
            
        
        
    }
    
    
}