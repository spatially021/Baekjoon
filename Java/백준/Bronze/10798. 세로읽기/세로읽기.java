import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String[] temp = new String[5];
        int max = -1;
        for (int i = 0; i < 5; i++) {
            temp[i] = scan.nextLine();
            if (temp[i].length() > max) max = temp[i].length();
        }
        String[][] str = new String[5][max];

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < temp[i].length(); j++) {
                str[i][j] = String.valueOf(temp[i].charAt(j));
            }
        }

        for (int i = 0; i < max; i++) {
            for (int j = 0; j < 5; j++) {
                if (str[j][i] != null) System.out.print(str[j][i]);
            }
        }


    }
}