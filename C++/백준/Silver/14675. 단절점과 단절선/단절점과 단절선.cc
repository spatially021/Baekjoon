#include <bits/stdc++.h>
using namespace std;

int degreeCnt[100002];

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  int n;
  cin >> n;

  for (int i = 0; i < n - 1; i++) {
    int a, b;
    cin >> a >> b;
    degreeCnt[a]++;
    degreeCnt[b]++;
  }

  int q;
  cin >> q;

  while (q--) {
    int t, k;
    cin >> t >> k;
    if (t == 1) {
      cout << (degreeCnt[k] >= 2 ? "yes" : "no") << "\n";
    } else {
      cout << "yes\n";
    }
  }
}
