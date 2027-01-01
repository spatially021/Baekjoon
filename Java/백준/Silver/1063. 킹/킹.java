/*gpt 최적화 버전*/
import java.util.*;

public class Main {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        String[] input = scan.next().split("");
        Pos king = new Pos(input[0].charAt(0) - 'A' + 1, Integer.parseInt(input[1]));
        input = scan.next().split("");
        Pos stone = new Pos(input[0].charAt(0) - 'A' + 1, Integer.parseInt(input[1]));
        int cnt = scan.nextInt();

        Map<String, int[]> directionMap = new HashMap<>();
        directionMap.put("R", new int[]{1, 0});
        directionMap.put("L", new int[]{-1, 0});
        directionMap.put("T", new int[]{0, 1});
        directionMap.put("B", new int[]{0, -1});
        directionMap.put("RT", new int[]{1, 1});
        directionMap.put("LT", new int[]{-1, 1});
        directionMap.put("RB", new int[]{1, -1});
        directionMap.put("LB", new int[]{-1, -1});

        for (int i = 0; i < cnt; i++) {
            String move = scan.next();
            int[] dir = directionMap.get(move);
            Pos toMove = new Pos(king.x + dir[0], king.y + dir[1]);

            if (check(toMove)) {
                if (toMove.equals(stone)) {
                    Pos stoneMove = new Pos(stone.x + dir[0], stone.y + dir[1]);
                    if (check(stoneMove)) {
                        king = toMove;
                        stone = stoneMove;
                    }
                } else {
                    king = toMove;
                }
            }
        }

        System.out.println((char) (king.x + 'A' - 1) + "" + king.y);
        System.out.println((char) (stone.x + 'A' - 1) + "" + stone.y);
    }

    private static boolean check(Pos pos) {
        return pos.x > 0 && pos.x < 9 && pos.y > 0 && pos.y < 9;
    }
}

class Pos {
    int x;
    int y;

    Pos(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pos pos = (Pos) o;
        return x == pos.x && y == pos.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
