
#include <bits/stdc++.h>

using namespace std;

bool check(const vector<long long int>& a,
           const vector<long long int>& b,
           const vector<long long int>& c){
    if((a[0]==b[0] && a[1]==b[1])||(b[0]==c[0]&&b[1]==c[1])||(a[0]==c[0]&&a[1]==c[1])){
        return false;
    }

    long long int A=(b[0]-a[0])*(c[0]-a[0])+(b[1]-a[1])*(c[1]-a[1]);
    long long int B=(a[0]-b[0])*(c[0]-b[0])+(a[1]-b[1])*(c[1]-b[1]);
    long long int C=(a[0]-c[0])*(b[0]-c[0])+(a[1]-c[1])*(b[1]-c[1]);

    return A==0 || B== 0 || C==0;
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N;
    cin>>N;
    
    vector<vector<long long int>> points;

    for(int i=0;i<N;++i){
        vector<long long int> vec;
        int x,y;
        cin>>x>>y;
        vec.push_back(x);
        vec.push_back(y);
        points.push_back(std::move(vec));
    }

    int cnt=0;

    for(int i=0;i<N-2;++i){
        for(int j=i+1;j<N-1;++j){
            for(int k=j+1;k<N;++k){
                if(check(points[i],points[j],points[k])){
                    ++cnt;
                }
            }
        }
    }

    cout<<cnt;
    
    return 0;
}
