import java.io.*;

class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String input = br.readLine();
        String e = "e";

        int len = input.length();

        input =input.replaceAll("y","");

        input += e.repeat(len - 2) + "y";

        System.out.println(input);

    }
}