#include <bits/stdc++.h>

using namespace std;

long long int dp[1000001]={};


int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

   int n;
   cin>>n;

    dp[0]=0;
    dp[1]=1;
    dp[2]=1;
    for(int i=2;i<=n;++i){
        dp[i]=(dp[i-1]+dp[i-2])%1000000007;
    }

    cout<<dp[n];

    return 0;
}
