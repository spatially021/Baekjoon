#include <bits/stdc++.h>

using namespace std;

vector<string> str;

struct datum {
    string str;
    int mask;
    int f, b;
    bool operator==(const datum &other) const {
        return str == other.str && mask == other.mask && f == other.f &&
               b == other.b;
    }
};

struct DatumHash {
    size_t operator()(const datum &d) const {
        return hash<string>{}(d.str) ^ (hash<int>{}(d.mask) << 1) ^
               (hash<int>{}(d.f) << 2) ^ (hash<int>{}(d.b) << 3);
    }
};

unordered_set<datum, DatumHash> used;

int N;
bool visited[9] = {};

int result = 2100000000;

int getMask() {
    int mask = 0;
    for(int i = 0; i < N; ++i) {
        if(visited[i]) {
            mask |= (1 << i);
        }
    }
    return mask;
}

bool isUsed(const string &s, int f, int b) {
    return used.find({s, getMask(), f, b}) != used.end();
}

void solve(string base, int depth, int front, int back) {

    if(base.length() >= result) {
        return;
    }

    if(depth == N) {
        result = std::min(static_cast<int>(base.length()), result);
        return;
    }

    for(int i = 0; i < N; ++i) {
        if(!visited[i]) {
            visited[i] = true;

            string s = str[i];
            int len = s.length();
            int bLen = base.length();
            bool f1 = false;
            bool f2 = false;
            for(int j = min(len, bLen); j > 0; --j) {
                if(!f1) {
                    if(j <= front) {
                        string b = base;
                        string s1 = s.substr(0, j);
                        string s2 = b.substr(b.length() - j, j);
                        if(s1 == s2) {
                            string add = "";
                            for(int k = j; k < len; ++k) {
                                add += s[k];
                            }
                            b += add;
                            if(!isUsed(b, len, back)) {
                                used.insert({b, getMask(), len, back});
                                solve(b, depth + 1, len, back);
                            }
                            f1 = true;
                        }
                    }
                }

                if(!f2) {
                    if(j <= back) {
                        string b = base;
                        string s1 = s.substr(len - j, j);
                        string s2 = b.substr(0, j);
                        if(s1 == s2) {
                            string add = "";
                            for(int k = 0; k < len - j; ++k) {
                                add += s[k];
                            }
                            b = add + b;
                            if(!isUsed(b, front, s.length())) {
                                used.insert({b, getMask(), front, s.length()});
                                solve(b, depth + 1, front, s.length());
                            }
                            f2 = true;
                        }
                    }
                }
            }
            visited[i] = false;
        }
    }
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin >> N;

    for(int i = 0; i < N; ++i) {
        string s;
        cin >> s;
        str.push_back(s);
    }

    for(int i = 0; i < N; ++i) {
        visited[i] = true;
        solve(str[i], 1, str[i].length(), str[i].length());
        visited[i] = false;
    }

    cout << result;

    return 0;
}