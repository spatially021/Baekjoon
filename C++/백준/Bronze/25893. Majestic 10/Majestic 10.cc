#include <bits/stdc++.h>

using namespace std;

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  int cntCase; cin >> cntCase;
  for (int c = 0; c < cntCase; c++) {
    vector<int> stats(3);

    int cntDouble = 0;
    for (int i = 0; i < 3; i++) {
      cin >> stats[i];
      if (stats[i] >= 10) cntDouble++;
    }

    string ans = "zilch";
    if (cntDouble == 1)
      ans = "double";
    else if (cntDouble == 2)
      ans = "double-double";
    else if (cntDouble == 3)
      ans = "triple-double";

    cout << stats[0] << " " << stats[1] << " " << stats[2] << "\n";
    cout << ans << "\n";
    if (c != cntCase - 1)
      cout << "\n";
    else cout << " ";

  }

  return 0;
}