#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    long long int N;
    cin >> N;

    if(N * N > 100000000) {
        cout << "Time limit exceeded";
    } else {
        cout << "Accepted";
    }

    return 0;
}