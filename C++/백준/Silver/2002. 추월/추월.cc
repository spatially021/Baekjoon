#include <bits/stdc++.h>
#include <map>
#include <vector>
using namespace std;
// https://www.acmicpc.net/problem/2002
int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(NULL);
  cout.tie(NULL);

  int n;
  cin >> n;

  map<string, int> m;

  for (int i = 0; i < n; i++) {
    string str;
    cin >> str;
    m.insert({str, i});
  }

  int result = 0;

  vector<string> keys;

  for (int i = 0; i < n; i++) {
    string str;
    cin >> str;
    keys.push_back(str);
  }

  for (int i = 0; i < n; i++) {
    int current = m.find(keys[i])->second;
    for (int j = i + 1; j < n; j++) {
      int next = m.find(keys[j])->second;
      if (current > next) {
        result++;
        break;
      }
    }
  }

  cout << result;

  return 0;
}
