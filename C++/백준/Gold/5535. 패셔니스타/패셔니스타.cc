#include <algorithm>
#include <bits/stdc++.h>
#include <cstdlib>
#include <cstring>
#include <iostream>
#include <utility>
using namespace std;

int *flam, *temperture, D, N;
pair<int, int> *clothes;

bool canPuton(int temp, pair<int, int> clo) {
  return temp >= clo.first && temp <= clo.second;
}

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  cin >> D >> N;

  temperture = new int[D];

  for (int i = 0; i < D; ++i)
    cin >> temperture[i];

  clothes = new pair<int, int>[N];
  flam = new int[N];

  for (int i = 0; i < N; ++i) {
    int a, b;
    cin >> a >> b;
    clothes[i] = {a, b};
    cin >> flam[i];
  }

  int **dp = new int *[D];
  for (int i = 0; i < D; ++i) {
    dp[i] = new int[N];
    memset(dp[i], -1, sizeof(int)*N);
  }
  for (int i = 0; i < N; ++i) {
    if (canPuton(temperture[0], clothes[i])) {
      dp[0][i] = 0;
    }
  }

  for (int d = 1; d < D; ++d) {
    for (int i = 0; i < N; ++i) {
      if (canPuton(temperture[d], clothes[i])) {
        for (int j = 0; j < N; ++j) {
          if (dp[d - 1][j]==-1)
            continue;
          dp[d][i] = std::max(dp[d][i], dp[d - 1][j] + abs(flam[i] - flam[j]));
        }
      }
    }
  }

  int result = -1;

  for (int i = 0; i < N; ++i) {
    result = std::max(result, dp[D - 1][i]);
  }

  cout << result;

  return 0;
}