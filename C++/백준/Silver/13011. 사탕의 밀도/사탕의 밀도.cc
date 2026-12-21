#include <bits/stdc++.h>

using namespace std;

    int N;
    double C[51];
    double W[51];

double cost(double d){
    double total=0;
    for(int i=0;i<N;++i){
        total+=abs(d*C[i]-W[i]);
    }
    return total;
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);



    cin>>N;
    for(int i=0;i<N;++i){
        cin>>C[i];
    }

    for(int i=0;i<N;++i){
        cin>>W[i];
    }

    double low=0.0;
    double high=1000000;
    for(int i=0;i<1000;++i){
        double m1=(2*low+high)/3;
        double m2=(low+2*high)/3;
        if(cost(m1)>cost(m2)){
            low=m1;
        }else{
            high=m2;
        }
    }

    double d=(low+high)/2;
    printf("%.9f",cost(d));
    return 0;
}
