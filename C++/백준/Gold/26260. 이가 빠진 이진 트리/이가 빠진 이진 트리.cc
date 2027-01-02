#include <bits/stdc++.h>

using namespace std;

int N;
int *arr;

void dfs(int n, int d) {
    if(n == 0) {
        return;
    }

    int t = n / 2;
    dfs(t, d);
    dfs(t, t + d + 1);
    cout << arr[t + d] << " ";
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin >> N;

    arr = new int[N];

    int k;

    for(int i = 0; i < N; ++i) {
        int a;
        cin >> a;
        if(a == -1) {
            k = i;
            continue;
        }
        arr[i] = a;
    }

    cin >> arr[k];

    sort(arr, arr + N);

    dfs(N, 0);

    return 0;
}