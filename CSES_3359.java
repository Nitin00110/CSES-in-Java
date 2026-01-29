import java.io.*;
import java.util.*;

public class CSES_3359 {

    static final int N = 3006;
    static char[][] grid = new char[N][N];
    static boolean[][] vis = new boolean[N][N];
    static int n;
    static StringBuilder result = new StringBuilder();

    static int[] dx = {1, 0};
    static int[] dy = {0, 1};

    static void bfs() {
        ArrayDeque<int[]> fronts = new ArrayDeque<>();
        ArrayDeque<int[]> tempFronts = new ArrayDeque<>();

        result.append(grid[0][0]);
        fronts.add(new int[]{0, 0});
        vis[0][0] = true;

        while (result.length() < 2 * n - 1) {
            char best = (char) ('Z' + 1);

            while (!fronts.isEmpty()) {
                int[] cur = fronts.poll();
                int ux = cur[0], uy = cur[1];

                for (int i = 0; i < 2; i++) {
                    int vx = ux + dx[i];
                    int vy = uy + dy[i];

                    if (vx >= n || vy >= n || vis[vx][vy]) continue;
                    if (grid[vx][vy] > best) continue;

                    vis[vx][vy] = true;

                    if (grid[vx][vy] < best) {
                        best = grid[vx][vy];
                        tempFronts.clear();
                    }

                    tempFronts.add(new int[]{vx, vy});
                }
            }

            result.append(best);

            while (!tempFronts.isEmpty()) {
                fronts.add(tempFronts.poll());
            }
        }
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());

        for (int i = 0; i < n; i++) {
            String s = br.readLine();
            for (int j = 0; j < n; j++) {
                grid[i][j] = s.charAt(j);
            }
        }

        bfs();
        System.out.println(result.toString());
    }
}
