#include <iostream>
#include <string>
#include <algorithm>
#include <vector>

using namespace std;

struct Cow{
    int start=0;
    int end=0;
};

bool compare(Cow a,Cow b){
    if(a.end==b.end){
        return a.start<b.start;
    }
    return a.end<b.end;
}

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int N;
    cin>>N;
 
    vector<Cow> cows;
 
    for(int i=0;i<N;++i){
        Cow c=Cow();
        cin>>c.start>>c.end;
        cows.push_back(c);
    }

    sort(cows.begin(),cows.end(),compare);

    int lastEnd=0;
    int cnt=0;

    for(auto c:cows){
        if(c.start>=lastEnd){
            lastEnd=c.end;
            ++cnt;
        }
    }

    cout<<cnt;

    return 0;
}

