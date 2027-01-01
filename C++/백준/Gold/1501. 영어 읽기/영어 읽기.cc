#include <array>
#include <iostream>
#include <map>
#include <string>
#include <sstream>
using namespace std;

int main() {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);

    int n;
    cin >> n;

    map<pair<char, char>, map<array<int, 26>,int>> dic;

    for (int i = 0; i < n; i++) {
        string c;
        cin >> c;

        pair<char,char> key = {c.front(), c.back()};
        array<int, 26> freq{}; 
        for (char s : c) {
            if ('A' <= s && s <= 'Z')
                freq[s - 'A']++;
            else if ('a' <= s && s <= 'z')
                freq[s - 'a']++; 
        }
        dic[key][freq]++;
    }

    int m;
    cin >> m;
    cin.ignore();

    while (m--) {
        string s;
        getline(cin, s);
        stringstream ss(s);
        string str;
        int cnt = 1;

        while (ss >> str) {
            pair<char,char> p = {str.front(), str.back()};
            if(dic.find(p) == dic.end()) {
                cnt = 0;
                break;
            }
        array<int, 26> freq{};  
        for (char s : str) {
            if ('A' <= s && s <= 'Z')
                freq[s - 'A']++;
            else if ('a' <= s && s <= 'z')
                freq[s - 'a']++;
        }
            cnt *= dic[p][freq];
        }

        cout << cnt << "\n";
    }

    return 0;
}
