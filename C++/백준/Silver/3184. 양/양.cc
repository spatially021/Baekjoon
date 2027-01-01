#include <bits/stdc++.h>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(NULL);
  cout.tie(NULL);

  int R, C;
  cin >> R >> C;

  char map[251][251] = {};

  bool visited[251][251] = {};

  for (int i = 0; i < R; i++)
    for (int j = 0; j < C; j++) {
      char c;
      cin >> c;
      map[i][j] = c;
      if (c == '#')
        visited[i][j] = true;
    }

  int DX[] = {1, 0, -1, 0};
  int DY[] = {0, 1, 0, -1};

  pair<int, int> result = {};

  for (int i = 0; i < R; i++) {
    for (int j = 0; j < C; j++) {
      if (!visited[i][j]) {
        int sheep = 0, wolf = 0;
        queue<pair<int, int>> q;
        q.push({i, j});
        visited[i][j] = true;

        while (!q.empty()) {
          pair<int, int> p = q.front();
          q.pop();

          if (map[p.first][p.second] == 'o')
            sheep++;
          if (map[p.first][p.second] == 'v')
            wolf++;

          for (int k = 0; k < 4; k++) {
            if (p.first + DX[k] < R && p.first + DX[k] >= 0 &&
                p.second + DY[k] < C && p.second + DY[k] >= 0 &&
                !visited[p.first + DX[k]][p.second + DY[k]]) {
              visited[p.first + DX[k]][p.second + DY[k]] = true;
              q.push({p.first + DX[k], p.second + DY[k]});
            }
          }
        }

        if (sheep > wolf)
          result.first += sheep;
        else
          result.second += wolf;
      }
    }
  }

  cout << result.first << " " << result.second;

  return 0;
}
