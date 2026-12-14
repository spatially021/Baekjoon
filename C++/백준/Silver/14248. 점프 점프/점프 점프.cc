
#include <bits/stdc++.h>

using namespace std;
    

int n;
int arr[100001];
int visited[100001];

void dfs(int index){
    if(index<1 || index>n){
        return;
    }

    visited[index]=true;
    dfs(index+arr[index]);
    dfs(index-arr[index]);
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin>>n;
    for(int i=0;i<n;++i){
        cin>>arr[i+1];
        visited[i+1]=0;
    }

    int s;
    cin>>s;

    dfs(s);
    
    int cnt=0;

    for(int i=1;i<n+1;++i){
        if(visited[i]){
            ++cnt;
        }
    }

    cout<<cnt;

    return 0;
}
