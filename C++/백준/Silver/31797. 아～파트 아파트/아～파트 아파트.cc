#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N, M;
    cin >> N >> M;

    int person[10001] = {};

    for(int i=1; i<=M; ++i){
        int a, b;
        cin >> a >> b;

        person[a] = i;
        person[b] = i;
    }

    int index = N % (M*2);

    if(index == 0){
        index = M*2;
    }

    for(int i=1; i<=10000; ++i){
        if(person[i] == 0){
            continue;
        }

        if(--index == 0){
            cout << person[i];
            break;
        }
    }

    return 0;
}