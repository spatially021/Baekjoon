#include <bits/stdc++.h>

using namespace std;

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  int n; cin >> n;

  cout.setf(ios::fixed); cout.precision(2);
  for (int t = 0; t < n; t++) {
    double a, b; cin >> a >> b;

    double height = (2 * a) / b;
    cout << "The height of the triangle is " << height << " units\n";
  }

  return 0;
}