#include <bits/stdc++.h>
#include <queue>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(NULL);
  cout.tie(NULL);

  int n, m;
  cin >> n >> m;

  int board[101][101];

  for (int i = 0; i < n; i++)
    for (int j = 0; j < m; j++)
      cin >> board[i][j];

  int x;
  cin >> x;

  queue<pair<int, int>> q;
  q.push({0, 0});
  int target = board[0][0];
  bool visited[101][101] = {};
  visited[0][0] = true;

  if (board[n - 1][m - 1] != target) {
    cout << "DEAD";
    return 0;
  }

  while (!q.empty()) {
    pair<int, int> p = q.front();
    q.pop();

    for (int i = 0; i <= x; i++) {
      for (int j = 0; j + i <= x; j++) {
        int dx[4] = {1, 1, -1, -1};
        int dy[4] = {1, -1, 1, -1};

        for (int i = 0; i <= x; i++) {
          for (int j = 0; j + i <= x; j++) {
            for (int d = 0; d < 4; d++) {
              int nx = p.first + dx[d] * i;
              int ny = p.second + dy[d] * j;

              if (0 <= nx && nx < n && 0 <= ny && ny < m) {
                if (board[nx][ny] == target && !visited[nx][ny]) {
                  visited[nx][ny] = true;
                  q.push({nx, ny});
                }
              }
            }
          }
        }
      }
    }
  }

  cout << (visited[n - 1][m - 1] ? "ALIVE" : "DEAD");

  return 0;
}
