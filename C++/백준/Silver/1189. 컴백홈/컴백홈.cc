#include <bits/stdc++.h>

using namespace std;

int R, C, K;

int graph[6][6];
bool visited[6][6] = {};

int DX[4] = {1, 0, -1, 0};
int DY[4] = {0, 1, 0, -1};

int result = 0;

void dfs(int x, int y, int d) {
    if(d == K) {
        if(x == 1 && y == C) {
            ++result;
        }
        return;
    }

    for(int i = 0; i < 4; ++i) {
        int dx = x + DX[i];
        int dy = y + DY[i];
        if(dx > 0 && dx <= R && dy > 0 && dy <= C && !visited[dx][dy] &&
           graph[dx][dy] != -1) {
            visited[dx][dy] = true;
            dfs(dx, dy, d + 1);
            visited[dx][dy] = false;
        }
    }
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin >> R >> C >> K;

    for(int i = 1; i <= R; ++i) {
        string s;
        cin >> s;
        for(int j = 1; j <= C; ++j) {
            if(s[j - 1] == '.') {
                graph[i][j] = 0;
            } else {
                graph[i][j] = -1;
            }
        }
    }

    visited[R][1] = true;
    dfs(R, 1, 1);

    cout << result;

    return 0;
}