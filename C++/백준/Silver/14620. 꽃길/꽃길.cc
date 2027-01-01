#include <iostream>
#include <vector>

using namespace std;

int n;
int ans=100000000;
vector<vector<int>> matrix;
vector<vector<int>> used;

int DX[5]={0,1,0,-1,0},DY[5]={0,0,1,0,-1};

void find(int cost,int depth){

    if(cost>ans) return;
    
    if(depth==3){
        if(cost<ans){
            ans=cost;
        }
        return;
    }
    
    for(int i=1;i<n-1;i++){
        for(int j=1;j<n-1;j++){
            int flag=1;
            for(int k=0;k<5;k++){
                if(used[i+DX[k]][j+DY[k]]==1){
                    flag=0;
                    break;
                }
            }
        
            if(flag){
                int sum=0;
                for(int k=0;k<5;k++){
                    used[i+DX[k]][j+DY[k]]=1;
                    sum+=matrix[i+DX[k]][j+DY[k]];
                }
                find(cost+sum,depth+1);
                for(int k=0;k<5;k++){
                    used[i+DX[k]][j+DY[k]]=0;
                }
            }
            
        }
    }
}

int main() {
    cin>>n;
    
    matrix.resize(n, vector<int>(n));
    used.resize(n, vector<int>(n, 0));
    
    for(int i=0;i<n;i++){
        for(int j=0;j<n;j++){
            cin>>matrix[i][j];
        }
    }

    find(0,0);
    cout<<ans;
    
    return 0;
}