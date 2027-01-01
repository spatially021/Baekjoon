import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan=new Scanner(System.in);
        Map<String, String> map = new HashMap<>();

        map.put("CU", "see you");
        map.put(":-)", "I’m happy");
        map.put(":-(", "I’m unhappy");
        map.put(";-)", "wink");
        map.put(":-P", "stick out my tongue");
        map.put("(~.~)", "sleepy");
        map.put("TA", "totally awesome");
        map.put("CCC", "Canadian Computing Competition");
        map.put("CUZ", "because");
        map.put("TY", "thank-you");
        map.put("YW", "you’re welcome");
        map.put("TTYL", "talk to you later");

        while(true){
            String input=scan.next();

            System.out.println(map.get(input)==null?input:map.get(input));
            if(input.equals("TTYL")) break;
        }

    }

}