#include <iostream>

using namespace std;

int parent[1000001];

int findRoot(int x){
    if(x==parent[x]) return x;
    return parent[x] = findRoot(parent[x]);
}

void unionRoot(int x,int y){
    x=findRoot(x);
    y=findRoot(y);
    if(x!=y) parent[x]=y;
}

int main(void){
    ios_base :: sync_with_stdio(false);cin.tie(NULL);cout.tie(NULL);

    int n,m;

    cin>>n>>m;

    for(int i=0;i<n+1;i++) parent[i]=i;;

    while (m--) {
        int op,a,b;
        cin>>op>>a>>b;

        if(op==0)
            unionRoot(a, b);
        else
            cout<<(findRoot(a)==findRoot(b)?"YES":"NO")<<"\n";
    }

    return 0;
}