#include <bits/stdc++.h>
using namespace std;

bool isPrim[1000001];

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(NULL);

  int T;
  cin >> T;

  fill(begin(isPrim), end(isPrim), true);
  isPrim[0] = isPrim[1] = false;
  for (int i = 2; i * i <= 1000000; i++) {
    if (!isPrim[i])
      continue;
    for (int j = i * i; j <= 1000000; j += i)
      isPrim[j] = false;
  }

  while (T--) {
    int N, a, b;
    cin >> N >> a >> b;

    static bool visited[3000001];
    fill(begin(visited), end(visited), false);

    queue<pair<int, int>> q;
    q.push({N, 0});
    visited[N] = true;

    pair<int, int> result = {0, -1};

    while (!q.empty()) {
      auto [cur, step] = q.front();
      q.pop();

      if (cur >= a && cur <= b && cur <= 1000000 && isPrim[cur]) {
        result = {cur, step};
        break;
      }

      int X[] = {cur / 2, cur / 3, cur + 1, cur - 1};
      for (int x : X) {
        if (x < 0 || x > 1000000)
          continue;
        if (!visited[x]) {
          visited[x] = true;
          q.push({x, step + 1});
        }
      }
    }

    cout << result.second << "\n";
  }

  return 0;
}
