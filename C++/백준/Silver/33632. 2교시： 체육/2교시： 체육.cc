#include <iostream>
#include <vector>

using namespace std;

float W,H;
float x,y;
vector<float> P,Q,A,B,C,D;

int main(void) {

    cin>>W>>H;
    cin>>x>>y;
    float a,b;
    cin>>a>>b;
    P={a,b};
    cin>>a>>b;
    Q={a,b};

    A={0,0};
    B={W,0};
    C={0,H};
    D={W,H};

    if(y<P[1]){
        cout<<0.0;
        return 0;
    }

    float p=x-y*(x-P[0])/(y-P[1]);
    float q=x-y*(x-Q[0])/(y-Q[1]);
    if(q>W) q=W;
    if(p>W){
        cout<<0.0;
        return 0;
    }
    if(p<0)p=0;
    if(q<0)q=0;
    
    cout<<(q-p)/W;
    
    return 0;
}