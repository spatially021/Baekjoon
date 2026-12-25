#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    string str;
    cin >> str;

    string result = "";

    int cnt = 0;
    for(int i = 0; i < str.length(); ++i) {
        if(str[i] == 'X') {
            ++cnt;
            if(cnt == 4) {
                result += "AAAA";
                cnt = 0;
            }
        }
        if(str[i] == '.') {
            if(cnt == 2) {
                cnt = 0;
                result += "BB";
                result += ".";
            } else if(cnt == 0) {
                result += ".";
            } else {
                cout << "-1";
                return 0;
            }
        }
    }

    if(cnt == 2) {
        result += "BB";
        cnt = 0;
    }

    if(cnt != 0) {
        cout << "-1";
    } else {
        cout << result;
    }

    return 0;
}
