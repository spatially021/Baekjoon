#include <bits/stdc++.h>
using namespace std;

#define MAX 1000000000

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int N, M;
  cin >> N >> M;

  int **dp = new int *[N];
  int **t = new int *[N];

  for (int i = 0; i < N; i++) {
    dp[i] = new int[M];
    t[i] = new int[M];
  }

  for (int i = 0; i < N; i++)
    for (int j = 0; j < M; j++)
      cin >> t[i][j];

  for (int i = 0; i < M; i++)
    dp[0][i] = t[0][i];

  for (int i = 1; i < N; i++) {
    for (int j = 0; j < M; j++) {
      int min = MAX;
      for (int k = 0; k < M; k++) {
        if (j == k)
          continue;
        min = (min > dp[i - 1][k] ? dp[i - 1][k] : min);
      }
      dp[i][j] = min + t[i][j];
    }
  }

  int min = MAX;
  for (int i = 0; i < M; i++)
    min = (min > dp[N - 1][i] ? dp[N - 1][i] : min);

  cout << min;

  return 0;
}