#include <iostream>
#include <string>

using namespace std;


int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    long long int ** dp;
    int R,C;

    cin>>R>>C;
    dp=new long long int*[R];

    for(int i=0;i<R;++i){
        dp[i]=new long long int[C];
        for(int j=0;j<C;++j){
            dp[i][j]=0;
        }
    }

    int K;
    cin>>K;

    while(K--){
        int i,j;
        cin>>i>>j;
        dp[i-1][j-1]=-1;
    }

    for(int i=0;i<C;++i){
        if(dp[0][i]==-1) break;
        dp[0][i]=1;
    }
    
    
    for(int i=1;i<R;++i){
        for(int j=0;j<C;++j){
            if(dp[i][j]==-1){continue;}
            if(i-1>=0){
                if(dp[i-1][j]!=-1){
                    dp[i][j]+=dp[i-1][j];
                }
            }
            if(j-1>=0){
                if(dp[i][j-1]!=-1){
                    dp[i][j]+=dp[i][j-1];
                }
            }
        }
    }

    cout<<dp[R-1][C-1];

    return 0;
}

