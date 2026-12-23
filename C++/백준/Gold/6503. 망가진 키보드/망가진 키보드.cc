#include <bits/stdc++.h>

using namespace std;

int used[126] = {};

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    while(true) {
        int m;
        cin >> m;
        if(m == 0) {
            break;
        }

        int end = 0;
        int result = 0;

        int cnt = 0;
        string str;
        cin.ignore(numeric_limits<streamsize>::max(), '\n');
        getline(cin, str);

        int len = str.length();
        for(int i = 0; i < len; ++i) {
            while(end < len && (cnt < m || used[str[end]] > 0)) {
                if(used[str[end]] == 0) {
                    ++cnt;
                }
                ++used[str[end]];
                ++end;
            }
            result = max(result, end - i);
            --used[str[i]];
            if(used[str[i]] == 0) {
                --cnt;
            }
        }

        cout << result << "\n";
        std::fill(used, used + 126, 0);
    }

    return 0;
}
