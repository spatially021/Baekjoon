#include <algorithm>
#include <iostream>

using namespace std;

int L, C;
char c[16];

char vols[5] = {'a', 'e', 'i', 'o', 'u'};

bool isVowel(char ch) {
    for (int i = 0; i < 5; i++) {
        if (ch == vols[i]) return true;
    }
    return false;
}

void find(int depth, char before[], int index, int vowelCount, int consCount) {
    if (depth == L) {
        if (vowelCount >= 1 && consCount >= 2) {
            for (int i = 0; i < L; i++) cout << before[i];
            cout << "\n";
        }
        return;
    }

    for (int i = index + 1; i < C; i++) {
        before[depth] = c[i];
        if (isVowel(c[i])) {
            find(depth + 1, before, i, vowelCount + 1, consCount);
        } else {
            find(depth + 1, before, i, vowelCount, consCount + 1);
        }
    }
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    cin >> L >> C;
    for (int i = 0; i < C; i++) {
        cin >> c[i];
    }

    sort(c, c + C);

    char temp[16];
    find(0, temp, -1, 0, 0);

    return 0;
}
