import java.util.*;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        int cnt=scan.nextInt();

        int counter=0;

        ArrayList<String> arr=new ArrayList<>();
        
        arr.add("Never gonna give you up");
        arr.add("Never gonna let you down");
        arr.add("Never gonna run around and desert you");
        arr.add("Never gonna make you cry");
        arr.add("Never gonna say goodbye");
        arr.add("Never gonna tell a lie and hurt you");
        arr.add("Never gonna stop");
        scan.nextLine();

        for(int i=0;i<cnt;i++){
            String input=scan.nextLine();

            for(String s:arr){
                if(s.equals(input)){
                    counter++;
                    break;
                }
            }
        }
        scan.close();
        System.out.println(cnt==counter?"No":"Yes");

    }
}