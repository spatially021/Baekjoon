#include <bits/stdc++.h>

using namespace std;

struct Node {
    vector<int> connected;
};

Node nodes[10001];
bool visited[10001] = {};
vector<int> results;

int dfs(int index) {
    visited[index] = true;
    int cnt = 1;
    for(int i : nodes[index].connected) {
        if(!visited[i]) {
            cnt += dfs(i);
        }
    }
    return cnt;
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N, M;
    cin >> N >> M;

    for(int i = 0; i < M; ++i) {
        int a, b;
        cin >> a >> b;
        nodes[b].connected.push_back(a);
    }

    int m = 0;
    for(int i = 1; i <= N; ++i) {
        if(nodes[i].connected.empty()) {
            continue;
        }
        fill(visited, visited + 10001, false);
        int count = dfs(i);
        if(count > m) {
            m = count;
            results.clear();
            results.push_back(i);
        } else if(m == count) {
            results.push_back(i);
        }
    }

    for(int i : results) {
        cout << i << " ";
    }

    return 0;
}