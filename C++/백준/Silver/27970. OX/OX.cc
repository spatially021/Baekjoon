#include <iostream>

using namespace std;

const long long int mod=1e9+7;

int main(void) {
    string str;
    cin>>str;
    
    int len=str.length();

    long long int ans=0, mul=1;

    for(int i=0;i<str.size();i++){
        if(str[i]=='O') ans+=mul;
        mul*=2;
        ans%=mod;
        mul%=mod;
    }

    cout<<ans;
    
    return 0;
}