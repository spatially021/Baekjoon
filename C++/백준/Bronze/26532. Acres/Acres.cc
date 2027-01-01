#include <bits/stdc++.h>

using namespace std;

int main() {
  ios::sync_with_stdio(false);
  cin.tie(nullptr);

  int width, length; cin >> width >> length;

  int sqYard = width * length;

  double acreToYard = 4840.0;
  double cntCorn = 5.0;

  double acres = (double)sqYard / acreToYard;
  int bags = ceil(acres / cntCorn);

  cout << bags << "\n";

  return 0;
}