#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int sum=300;
    for(int i=0;i<4;++i){
        int a;
        cin>>a;
        sum+=a;
    }

    if(sum<=1800){
        cout<<"Yes";
    }else{
        cout<<"No";
    }

    return 0;
}
