import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);

        int[] ac=new int[]{1,2,3,4,5,6,7,8};
        int[] de=new int[]{8,7,6,5,4,3,2,1};

        boolean ascending=true,descending=true;

        for(int i=0;i<8;i++){
            int input=scan.nextInt();
            if(input!=ac[i]) ascending=false;
            if(input!=de[i]) descending=false;
        }

        scan.close();

        if(ascending) System.out.println("ascending");
        else if(descending) System.out.println("descending");
        else System.out.println("mixed");
        
    }
}