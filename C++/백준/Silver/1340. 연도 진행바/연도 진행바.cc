
#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    string month, day, time;
    int year;

    cin >> month >> day >> year >> time;

    int m = 0;
    int total = 0;
    bool flag = false;

    flag = (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);

    if (flag) {
        total = 366 * 24 * 60;
    } else {
        total = 365 * 24 * 60;
    }

    // 월 변환
    vector<string> months = {
        "January", "February", "March", "April",
        "May", "June", "July", "August",
        "September", "October", "November", "December"
    };

    for (int i = 0; i < 12; ++i) {
        if (month == months[i]) {
            m = i + 1;
            break;
        }
    }

    day.pop_back();

    istringstream iss(time);
    string token;
    vector<string> result;

    while (getline(iss, token, ':')) {
        result.push_back(token);
    }

    int current = 0;

    for (int i = 1; i < m; ++i) {
        switch (i) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                current += 31;
                break;

            case 4:
            case 6:
            case 9:
            case 11:
                current += 30;
                break;

            case 2:
                current += 28;
                if (flag) {
                    ++current;
                }
                break;
        }
    }

    current += stoi(day) - 1;
    current *= 24 * 60;

    current += stoi(result[0]) * 60 + stoi(result[1]);

    cout << fixed << setprecision(12);
    cout << (double)current / total * 100.0 << '\n';

    return 0;
}
