
#include <bits/stdc++.h>

using namespace std;

struct Line{
    int to;
    int depth;
};

struct Node{
    int index;
    vector<Line> connected;
};

bool cmp(const array<int, 2>& a, const array<int, 2>& b) {
    return a[1] > b[1];
}



const int INF=21000000;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    Node nodes[50001];
    int dist[50001];

    int N,M;
    cin>>N>>M;
    
    for(int i=0;i<N+1;++i){
        nodes[i].index=i;
        dist[i]=INF;
    }

    while (M--){
        int a,b,c;
        cin>>a>>b>>c;
        Line l1,l2;
        
        l1.to=b;
        l1.depth=c;

        l2.to=a;
        l2.depth=c;

        nodes[a].connected.push_back(std::move(l1));
        nodes[b].connected.push_back(std::move(l2));
    }
    
    priority_queue<array<int, 2>, vector<array<int, 2>>, decltype(&cmp)> pq(cmp);
    pq.push({1,0});
    dist[1]=0;

    while (!pq.empty()){
        auto a=pq.top();
        pq.pop();

        int node=a[0];
        int w=a[1];
        
        if(dist[node]<w) continue;

        for(auto l:nodes[node].connected){
            int next=l.to;
            int we=l.depth;
            if(dist[next]>w+we){
                dist[next]=w+we;
                pq.push({next,dist[next]});
            }
        }
    }

    cout<<dist[N];

    return 0;
}
