#include <bits/stdc++.h>
#include <numeric>
#include <unordered_set>
// https://www.acmicpc.net/problem/29759
using namespace std;
int N;
int **board;
unordered_set<int> *row;
unordered_set<int> *col;
unordered_set<int> **square;

bool isPrim[1000001] = {};

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  cin >> N;

  memset(isPrim, true, sizeof(isPrim));

  for (int i = 2; i < 1000001; i++) {
    if (isPrim[i]) {
      for (int j = i * 2; j < 1000001; j += i) {
        isPrim[j] = false;
      }
    }
  }

  board = new int *[N * N];
  row = new unordered_set<int>[N * N];
  col = new unordered_set<int>[N * N];
  square = new unordered_set<int> *[N];

  for (int i = 0; i < N * N; i++) {
    board[i] = new int[N * N];
  }

  for (int i = 0; i < N; i++) {
    square[i] = new unordered_set<int>[N];
  }

  for (int i = 0; i < N * N; i++) {
    for (int j = 0; j < N * N; j++) {
      cin >> board[i][j];
      if (board[i][j] != 0) {
        row[i].insert(board[i][j]);
        col[j].insert(board[i][j]);
        square[i / N][j / N].insert(board[i][j]);
      }
    }
  }

  int k=1;

  for (int i = 0; i < N * N; i++) {
    for (int j = 0; j < N * N; j++) {
      if (board[i][j] == 0) {
        while (true) {
          if(!isPrim[++k]) continue;
          bool flag=true;
          for (auto n : row[i]) {
            if (gcd(k, n) != 1) {
              flag = false;
              break;
            }
          }
          if (!flag)
            continue;
          for (auto n : col[j]) {
            if (gcd(k, n) != 1) {
              flag = false;
              break;
            }
          }
          if (!flag)
            continue;

          for (auto n : square[i/N][j/N]) {
            if (gcd(k, n) != 1) {
              flag = false;
              break;
            }
          }
          if (!flag)
            continue;

          board[i][j] = k;
          break;
          }

      }
    }
  }

  for (int i = 0; i < N * N; i++) {
    for (int j = 0; j < N * N; j++) {
      cout << board[i][j] << " ";
    }
    cout << "\n";
  }

  return 0;
}