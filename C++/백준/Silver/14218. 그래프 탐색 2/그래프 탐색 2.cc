#include <iostream>
#include <queue>
#include <utility>
#include<vector>
using namespace std;

int n,m;

vector<pair<int,vector<int>>> nodes;

void bfs(){
    queue<int> q;
    vector<int> distance;

    for(int i=0;i<n+1;i++) distance.push_back(1000000000);

    q.push(1);

    distance[1]=0;
    distance[0]=0;

    while (!q.empty()) {
        
        int a=q.front();
        q.pop();

        for(auto const n : nodes[a].second){
            if(distance[n]>distance[a]+1){
                distance[n]=distance[a]+1;
                q.push(n);
            }
        }
    }
    cout<<"0 ";
    for(int i=2;i<n+1;i++)
        cout<<(distance[i]>=1000000000?-1:distance[i])<<" ";
    
    cout<<"\n";
    
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    cin>>n>>m;


    for(int i=0;i<n+1;i++) {
        pair<int, vector<int>> p;
        nodes.push_back(p);
    }

    for(int i=0;i<m;i++){
        int a,b;
        cin>>a>>b;
        nodes[a].second.push_back(b);
        nodes[b].second.push_back(a);
    }

    int q;
    cin>>q;



    for(int i=0;i<q;i++){
        int a,b;
        cin>>a>>b;
        nodes[a].second.push_back(b);
        nodes[b].second.push_back(a);
        bfs();
    }



    return 0;
}
