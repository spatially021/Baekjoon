#include <bits/stdc++.h>

using namespace std;

struct Meeting {
  int start;
  int end;
  int index;

  bool operator<(const Meeting m) const { return this->end < m.end; }
};

bool compare(int i1, int i2) { return i1 > i2; }

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int N, K;

  cin >> N >> K;

  Meeting *meeting = new Meeting[N];

  for (int i = 0; i < N; ++i) {
    int a, b;
    cin >> a >> b;
    meeting[i] = {a, b, i};
  }

  sort(meeting, meeting + N);
  int cnt = 0;

  int *endTime = new int[K];
  for (int i = 0; i < K; ++i) {
    endTime[i] = -1;
  }

  for (int i = 0; i < N; ++i) {
    for (int k = 0; k < K; ++k) {
      if (endTime[k] < meeting[i].start) {
        endTime[k] = meeting[i].end;
        ++cnt;
        break;
      }
    }

    sort(endTime,endTime+K,compare);
  }

  cout << cnt;

  return 0;
}
