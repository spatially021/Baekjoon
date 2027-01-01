import java.util.Scanner;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        int N=scan.nextInt(),K=scan.nextInt();
        
        int[] arr=new int[N];
        
        for(int i=0;i<N;i++){
            arr[i]=scan.nextInt();
        }
        scan.close();

        int counter=0,max=arr[N-1];
        while(true){
            int last=0;
            for(int i:arr){

                if(K>last&&K<i){
                    counter++;
                    K-=last;
                    break;
                }else {
                    last=i;
                    if(i==max){
                        K=K>max?K-i:K-last;
                        counter++;
                    }
                }
            }

            if(K<=0) break;   
        }
        
        System.out.println(counter);
    }
}