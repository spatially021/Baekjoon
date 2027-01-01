import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int N = scan.nextInt(), get = scan.nextInt();
        long P = scan.nextLong();

        Long[] ranks = new Long[N];

        for (int i = 0; i < N; i++) {
            ranks[i] = scan.nextLong();
        }

        int rank = 1;
        int temp = 1;
        long last=-1;

        boolean same = false;

        for (long i : ranks) {
            last=i;
            if(get>i) break;
            else if(get==i){
                same=true;
                temp++;
            }else{
                if(same) {
                    rank=temp;
                    same=false;
                    break;
                }
                rank++;
                temp++;
            }
        }

        if(rank>P) System.out.println(-1);
        else if(rank==P){
            System.out.println(same?-1:rank);
        }else{
            if(last==get && same) {
                System.out.println(N>=P?-1:rank);
            }
            else System.out.println(rank);
        }

    }
}