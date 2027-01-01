import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt = scan.nextInt();

        ArrayList<Integer> input = new ArrayList<>();

        for (int i = 0; i < cnt; i++) {
            input.add(scan.nextInt());
        }


        Stack<Integer> wait = new Stack<>();

        int get = 1;
        while (input.size()>0) {
            if (input.get(0) == get) {
                input.remove(0);
                get++;
            } else {
                while(true){
                    if(wait.isEmpty()){
                        wait.add(input.get(0));
                        input.remove(0);
                        break;
                    }
                    if(wait.peek()==get){
                        wait.pop();
                        get++;
                    }else{
                        if(input.get(0)==get){
                            input.remove(0);
                            get++;
                        }else{
                            wait.add(input.get(0));
                            input.remove(0);
                        }
                        break;
                    } 
                }

            }

//         System.out.println("wait:"+wait+", input:"+input);

        }

        cnt=wait.size();

        for(int i=0;i<cnt;i++){
            if(wait.peek()==get){
                wait.pop();
                get++;
            }else break;
        }

        System.out.println(wait.isEmpty()?"Nice":"Sad");



        scan.close();

    }
}