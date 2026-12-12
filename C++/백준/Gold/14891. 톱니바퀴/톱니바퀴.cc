
#include <bits/stdc++.h>

using namespace std;

struct Gear{
    int tooth[8];
    int pointer=0;
    void spin(int d){
        pointer=(pointer-d+8)%8;
    }

    int getTooth(int p){
        return tooth[(pointer+p)%8];
    }

};

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    Gear g[4];

    for(int i=0;i<4;++i){
        string n;
        cin >> n;

        int index=0;
        for(auto c : n){
            g[i].tooth[index++]=c-'0';
        }
    }


    int K;
    cin>>K;

while(K--){
    int n,d;
    cin>>n>>d;
    --n;

    int dir[4]={0};
    dir[n]=d;


    for(int i=n-1;i>=0;--i){
        if(g[i].getTooth(2)==g[i+1].getTooth(6)){
            break;
        }

        dir[i]=-dir[i+1];
    }


    for(int i=n+1;i<4;++i){
        if(g[i-1].getTooth(2)==g[i].getTooth(6)){
            break;
        }

        dir[i]=-dir[i-1];
    }


    for(int i=0;i<4;++i){
        if(dir[i]!=0){
            g[i].spin(dir[i]);
        }
    }
}
    int m=1;
    int result=0;

    for(auto a:g){
        if(a.tooth[a.pointer]==1){
            result+=m;
        }
        m*=2;
    }

    cout<<result;

    
    return 0;
}
