import java.util.*;

class Main{
    public static void main(String[] args){
        
        Scanner scan=new Scanner(System.in);
        
        Deque<Integer> d=new ArrayDeque<>();
        
        int cnt=scan.nextInt();
        
        StringBuilder sb=new StringBuilder();
        
        for(int i=0;i<cnt;i++){
            int order=scan.nextInt();
            switch(order){
                case 1:
                    d.addFirst(scan.nextInt());
                    break;
                case 2:
                    d.add(scan.nextInt());
                    break;
                case 3:
                    sb.append(d.isEmpty()?-1:d.pollFirst()).append("\n");
                    break;
                case 4:
                    sb.append(d.isEmpty()?-1:d.pollLast()).append("\n");
                    break;
                case 5:
                    sb.append(d.size()).append("\n");
                    break;
                case 6:
                    sb.append(d.isEmpty()?1:0).append("\n");
                    break;
                case 7:
                    sb.append(d.isEmpty()?-1:d.getFirst()).append("\n");
                    break;
                case 8:
                    sb.append(d.isEmpty()?-1:d.getLast()).append("\n");
                    break;
                        
            }

        }
        
        System.out.println(sb);
        scan.close();
        
    }
}