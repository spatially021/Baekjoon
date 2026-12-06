#include <bits/stdc++.h>

using namespace std;

const long long int INF=160000000001;

struct Node {
    int x=0;
    int y=0;
    long long int d=0;
    long long int dist=INF;
    Node() = default;

    Node(int i,int j,int k){
        x=i;
        y=j;
        d=k;
    }

    bool operator<(const Node& other) const {
        return dist>other.dist;
    }
};
int DX[4]={1,0,-1,0};
int DY[4]={0,1,0,-1};

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N;
    cin>>N;

    int A[2];
    int B[2];

    cin>>A[0]>>A[1];
    cin>>B[0]>>B[1];
    --A[0];
    --A[1];
    --B[0];
    --B[1];

    Node** nodes=new Node*[N];

    for(int i=0;i<N;++i){
        nodes[i]=new Node[N];
        for(int j=0;j<N;++j){
            int d;
            cin>>d;
            nodes[i][j]=Node(i,j,d);
        }
    }

    if(nodes[A[1]][A[0]].d==-1){
        cout<<"-1";
        return 0;
    }

    priority_queue<Node> pq;
    nodes[A[1]][A[0]].dist = nodes[A[1]][A[0]].d;
    pq.push(nodes[A[1]][A[0]]);


    while(!pq.empty()){
        auto n=pq.top();
        pq.pop();
        int x=n.x;
        int y=n.y;
        for(int i=0;i<4;++i){
            int dx=x+DX[i];
            int dy=y+DY[i];
            if(dx<0||dx>=N||dy<0||dy>=N){
                continue;
            }
            if(nodes[dx][dy].d==-1){
                continue;
            }
            if(nodes[dx][dy].dist>n.dist+nodes[dx][dy].d){
                nodes[dx][dy].dist=n.dist+nodes[dx][dy].d;
                pq.push(nodes[dx][dy]);
            }
        }
    }

    long long int dist=nodes[B[1]][B[0]].dist;
    if(dist==INF){
        cout<<"-1";
    }else{
        cout<<dist;
    }

    return 0;
}

