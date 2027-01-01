#include <bits/stdc++.h>

using namespace std;

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int N, K;

  cin >> N >> K;
  string *students = new string[N + 1];
  for (int i = 1; i <= N; ++i)
    cin >> students[i];

  queue<int> q[25];

  long long int ans = 0;

  for (int i = 1; i <= N; ++i) {
    int len = students[i].length();
    while (!q[len].empty() && i - q[len].front() > K) {
      q[len].pop();
    }

    ans += q[len].size();
    q[len].push(i);
  }

  cout << ans;

  return 0;
}
