#include <bits/stdc++.h>

using namespace std;

int N, M;
vector<int> result;
vector<int> arr;
set<vector<int>> used;

void dfs(int before, int depth) {
    if(depth == M) {
        if(used.find(result) == used.end()) {
            for(int i : result) {
                cout << i << " ";
            }
            cout << "\n";
            used.insert(result);
        }
        return;
    }

    for(int i = before + 1; i < N; ++i) {
        result[depth] = arr[i];
        dfs(i, depth + 1);
    }
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin >> N >> M;
    for(int i = 0; i < N; ++i) {
        int a;
        cin >> a;
        arr.push_back(a);
    }

    sort(arr.begin(), arr.end());
    result.resize(M);
    for(int i = 0; i < N; ++i) {
        result[0] = arr[i];
        dfs(i, 1);
    }

    return 0;
}