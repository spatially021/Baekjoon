#include <bits/stdc++.h>
#include <cmath>

using namespace std;

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  double A;
  int B;
  cin >> A >> B;
  double cumulative = 0.0;
  double p = pow(1 - A, B);

  for (int k = 0; k <= B; ++k) {
    cumulative += p;
    if (cumulative >= 0.05) {
      cout << k;
      return 0;
    }
    if (k < B) {
      p *= (double)(B - k) / (k + 1);
      p *= A / (1 - A);
    }
  }

  return 0;
}
