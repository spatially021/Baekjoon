import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while(true){
            float input=scan.nextFloat();
            if(input==0) break;
            float result=0;
            for(int i=0;i<5;i++){
                float temp=1;
                for(int j=0;j<i;j++){
                    temp*=input;
                }
                result+=temp;
            }
            result=Math.round(result*100)/100.0f;
            System.out.printf("%.2f\n",result);
        }



    }
}