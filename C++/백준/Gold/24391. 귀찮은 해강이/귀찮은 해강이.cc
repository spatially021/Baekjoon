
#include <bits/stdc++.h>

using namespace std;

int parent[100001];
int rank_[100001];

int find(int x){
    if(parent[x]==x){
        return x;
    }

    parent[x]=find(parent[x]);
    return parent[x];
}

void union_(int a, int b){
    int x=find(a);
    int y=find(b);

    if(x==y){
        return;
    }

    if(rank_[y]>rank_[x]){
        int tmp=x;
        x=y;
        y=tmp;
    }
    parent[y]=x;

    if(rank_[x]==rank_[y]){
        ++rank_[x];
    }
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N,M;
    cin>>N>>M;

    for(int i=0;i<=N;++i){
        rank_[i]=1;
        parent[i]=i;
    }

    for(int i=0;i<M;++i){
        int a,b;
        cin>>a>>b;
        union_(a,b);
    }

    int cnt=0;
    int before;
    cin>>before;
    for(int i=1;i<N;++i){
        int current;
        cin>>current;
        if(find(before)!=find(current)){
            ++cnt;
        }
        before=current;
    }

    cout<<cnt;
    
    return 0;
}
