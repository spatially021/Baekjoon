#include <bits/stdc++.h>

using namespace std;

struct info{
    int s,t,cnt;  
};

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int c;
    cin>>c;
    while (c--){
        int s,t;
        cin>>s>>t;
        queue<info> q;
        q.push({s,t,0});
        while(!q.empty()){
            auto a=q.front();
            q.pop();
            if(a.s>a.t) continue;
            if(a.s==a.t){
                cout<<a.cnt<<"\n";
                break;
            }
            q.push({a.s*2,a.t+3,a.cnt+1});
            q.push({a.s+1,a.t,a.cnt+1});
        }

    }
    

    return 0;
}
