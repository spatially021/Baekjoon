import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N=scan.nextInt(),K=scan.nextInt();

        ArrayList<String> arr=new ArrayList<>();

        for(int i=0;i<N;i++){
            arr.add(String.valueOf(i+1));
        }

        StringBuilder sb=new StringBuilder("<");


        int counter=K;

        while (!arr.isEmpty()){

            sb.append(arr.get(counter-1)).append(", ");
            arr.remove(counter-1);
            N--;
            if(N==0) break;
            counter=(counter+K-1)%N!=0?(counter+K-1)%N:N;
        }

        sb.delete(sb.length()-2,sb.length()).append(">");

        System.out.println(sb);

    }
}
