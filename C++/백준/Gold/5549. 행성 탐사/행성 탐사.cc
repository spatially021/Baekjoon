#include <iostream>
#include <algorithm>
using namespace std;
int n,m,k;

int map_J[1001][1001];
int map_I[1001][1001];
int map_O[1001][1001];

void init(){
    cin >> n >> m;
    cin >> k;
    
    for(int i = 1;i<=n;i++){
        for(int j = 1;j<=m;j++){
            char c;
            cin >> c;
            if(c == 'J'){
                map_J[i][j] = 1;
            }
            else if(c == 'I'){
                map_I[i][j] = 1;
            }
            else if(c == 'O'){
                map_O[i][j] = 1;
            }
        }
    }
}

void psum_calculate_J(){
    
    int dp[1001][1001] = {0, };

    for(int i = 1;i<=n;i++){
        for(int j = 1;j<=m;j++){
            dp[i][j] = dp[i-1][j] + dp[i][j-1] - dp[i-1][j-1] + map_J[i][j];
            map_J[i][j] = dp[i][j];
        }
    }
}

void psum_calculate_I(){
    int dp[1001][1001] = {0, };
    for(int i = 1;i<=n;i++){
        for(int j = 1;j<=m;j++){
            dp[i][j] = dp[i-1][j] + dp[i][j-1] - dp[i-1][j-1] + map_I[i][j];
            map_I[i][j] = dp[i][j];
        }
    }
}

void psum_calculate_O(){
    int dp[1001][1001] = {0, };
    for(int i = 1;i<=n;i++){
        for(int j = 1;j<=m;j++){
            dp[i][j] = dp[i-1][j] + dp[i][j-1] - dp[i-1][j-1] + map_O[i][j];
            map_O[i][j] = dp[i][j];
        }
    }
}

int main(void){
    init();
    psum_calculate_J();
    psum_calculate_I();
    psum_calculate_O();
    
    for(int i = 0;i<k;i++){
        int x,y,x2,y2;
        scanf("%d %d %d %d",&x,&y,&x2,&y2);
        int diff_J = map_J[x2][y2] - map_J[x2][y-1] - map_J[x-1][y2] + map_J[x-1][y-1];
        int diff_O = map_O[x2][y2] - map_O[x2][y-1] - map_O[x-1][y2] + map_O[x-1][y-1];
        int diff_I = map_I[x2][y2] - map_I[x2][y-1] - map_I[x-1][y2] + map_I[x-1][y-1];
        printf("%d %d %d \n",diff_J,diff_O,diff_I);
    }
}
