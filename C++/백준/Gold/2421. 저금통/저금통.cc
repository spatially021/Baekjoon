#include <bits/stdc++.h>

using namespace std;

int changeNum(int a, int b){
    return std::stoi((to_string(a))+(to_string(b)));
}
    
int dp[1000][1000]={};  

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N;
    cin>>N;

    int maxNum=changeNum(N,N);
    vector<bool> isPrim(maxNum+1,true);
    isPrim[0]=false;
    isPrim[1]=false;

    
    for(int i=2;i*i<=maxNum;++i){
        if(isPrim[i]){
            for(int j=i*i;j<=maxNum;j+=i){
                isPrim[j]=false;
            }
        }
    }

    for(int i=1;i<=N;++i){
        for(int j=1;j<=N;++j){
            int num=changeNum(i,j);
            dp[i][j]=std::max(dp[i-1][j],dp[i][j-1]);
            if(isPrim[num]){
                ++dp[i][j];
            }
        }
    }

    cout<<dp[N][N]-1;

    return 0;
}
