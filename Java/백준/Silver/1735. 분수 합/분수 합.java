import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int as=scan.nextInt();
        int am=scan.nextInt();
        
        int bs=scan.nextInt();
        int bm=scan.nextInt();
        
        int a=am;
        int b=bm;
        
        int rest=0;
        
        int mul=a*b;
        
        if(a<b){
            int temp=a;
            a=b;
            b=temp;
        }
        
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
        
        int fm=mul/rest;
        
        int ma=fm/am;
        
        as*=ma;
        
        int mb=fm/bm;
        
        bs*=mb;
        
        int mole=as+bs;
        
        int de=fm;
        
        a=de;
        b=mole;
        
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
        
        System.out.printf("%d %d",mole/rest,de/rest);
        
    }
}