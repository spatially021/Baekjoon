#include <iostream>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int n;
    cin >> n;

    int **matrix = new int *[n + 1];
    for (int i = 0; i <= n; ++i) {
        matrix[i] = new int[n + 1]();
    }

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {
            cin >> matrix[i][j];
        }
    }

    int ***dp = new int **[n + 1];
    for (int i = 0; i <= n; i++) {
        dp[i] = new int *[n + 1];
        for (int j = 0; j <= n; j++) {
            dp[i][j] = new int[11]();
        }
    }

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {
            int target = matrix[i][j];
            for (int k = 1; k < 11; k++) {
                dp[i][j][k] += dp[i - 1][j][k] + dp[i][j - 1][k] - dp[i - 1][j - 1][k];
            }
            dp[i][j][target]++;
        }
    }

    int q;
    cin >> q;

    while (q--) {
        int x1, y1, x2, y2;
        cin >> x1 >> y1 >> x2 >> y2;

        int ans = 0;

        for (int k = 1; k < 11; k++) {
            if (dp[x2][y2][k] - dp[x2][y1 - 1][k] - dp[x1 - 1][y2][k] + dp[x1 - 1][y1 - 1][k])
                ans++;
        }

        cout << ans << '\n';
    }

    return 0;
}
