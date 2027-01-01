#include <algorithm>
#include <bits/stdc++.h>
#include <cstdlib>

using namespace std;

struct City {
  bool special;
  int x, y;
};

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int N, T;
  cin >> N >> T;

  City *cites = new City[N + 1];

  for (int i = 0; i < N; ++i) {
    int s, x, y;
    cin >> s >> x >> y;
    cites[i + 1] = {s == 1, x, y};
  }

  int **distance = new int *[N + 1];
  for (int i = 0; i <= N; ++i) {
    distance[i] = new int[N + 1];
  }

  for (int i = 1; i <= N; ++i) {
    for (int j = 1; j <= N; ++j) {
      if (cites[i].special && cites[j].special) {
        distance[i][j] =
            min(T, abs(cites[i].x - cites[j].x) + abs(cites[i].y - cites[j].y));
      } else {
        distance[i][j] =
            abs(cites[i].x - cites[j].x) + abs(cites[i].y - cites[j].y);
      }
    }
  }

  for (int k = 1; k <= N; ++k) {
    for (int i = 1; i <= N; ++i) {
      for (int j = 1; j <= N; ++j) {
        distance[i][j] = min(distance[i][j], distance[i][k] + distance[k][j]);
      }
    }
  }

  int m;
  cin >> m;

  while (m--) {
    int a, b;
    cin >> a >> b;
    cout << distance[a][b] << "\n";
  }

  return 0;
}
