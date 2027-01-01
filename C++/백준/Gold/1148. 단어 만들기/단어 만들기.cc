#include <iostream>
#include <cstring>
#include <vector>

using namespace std;

int main() {    
    ios::sync_with_stdio(false);
    cin.tie(nullptr);
    cout.tie(nullptr);

    int i,j,min_f,max_f;
    vector<string> dic;
    vector<string> puz;
    string input = "";
    string ans = "";

    while(1) {
        cin >> input;
        if(input == "-")
            break;
        dic.push_back(input);
    }

    while(1) {
        cin >> input;
        if(input == "#")
            break;
        puz.push_back(input);
    }

    for(string s : puz) {
        int have[26] = {};
        int freq[26] = {};
        for(char c : s) {
            have[c-'A']++;
        }

        for(string word : dic) {
            int w[26] = {};
            for(char c : word) {
                w[c-'A']++;
            }

            for(i=0;i<26;i++) {
                if(have[i] < w[i]) { // can't make
                    break;
                }
                if(i == 25) { // can make
                    for(j=0;j<26;j++) {
                        if(w[j] > 0)
                            freq[j]++;
                    }
                }
            }
        }

        min_f = 200000;
        max_f = freq[0];
        for(i=0;i<26;i++) {
            if(freq[i] < min_f && have[i] != 0)
                min_f = freq[i];
            if(freq[i] > max_f)
                max_f = freq[i];
        }

        for(i=0;i<26;i++) {
            if(freq[i] == min_f && have[i] != 0)
                ans += i+'A';
        }
        ans += " " + to_string(min_f) + " ";

        for(i=0;i<26;i++) {
            if(freq[i] == max_f && have[i] != 0)
                ans += i+'A';
        }
        ans += " " + to_string(max_f) + "\n";
    }

    cout << ans;

    return 0;
}