#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int a, b, n;
    cin >> a >> b >> n;

    int r = a % b;
    int ans = 0;
    for(int i = 0; i < n; i++) {
        ans = (r * 10) / b;
        r = (r * 10) % b;
    }

    cout << ans << '\n';

    return 0;
}
