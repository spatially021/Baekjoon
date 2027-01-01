import java.util.Scanner;

class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] color = new String[3];

        for (int i = 0; i < 3; i++) {
            color[i] = scan.next();
        }

        scan.close();
        long sum = 0;
        for (int i = 0; i < 3; i++) {

            switch (color[i]) {
                case "black":
                    if (i == 2) {
                        sum *= 1;
                    } else {
                        sum += 0 * Math.pow(10, 1 - i);
                    }
                    break;
                case "brown":
                    if (i == 2) {
                        sum *= 10;
                    } else {
                        sum += 1 * Math.pow(10, 1 - i);
                    }
                    break;
                case "red":
                    if (i == 2) {
                        sum *= 100;
                    } else {
                        sum += 2 * Math.pow(10, 1 - i);
                    }
                    break;
                case "orange":
                    if (i == 2) {
                        sum *= 1000;
                    } else {
                        sum += 3 * Math.pow(10, 1 - i);
                    }
                    break;
                case "yellow":
                    if (i == 2) {
                        sum *= 10000;
                    } else {
                        sum += 4 * Math.pow(10, 1 - i);
                    }
                    break;
                case "green":
                    if (i == 2) {
                        sum *= 100000;
                    } else {
                        sum += 5 * Math.pow(10, 1 - i);
                    }
                    break;
                case "blue":
                    if (i == 2) {
                        sum *= 1000000;
                    } else {
                        sum += 6 * Math.pow(10, 1 - i);
                    }
                    break;
                case "violet":
                    if (i == 2) {
                        sum *= 10000000;
                    } else {
                        sum += 7 * Math.pow(10, 1 - i);
                    }
                    break;
                case "grey":
                    if (i == 2) {
                        sum *= 100000000;
                    } else {
                        sum += 8 * Math.pow(10, 1 - i);
                    }
                    break;
                case "white":
                    if (i == 2) {
                        sum *= 1000000000;
                    } else {
                        sum += 9 * Math.pow(10, 1 - i);
                    }
            }

        }

        System.out.println(sum);

    }
}