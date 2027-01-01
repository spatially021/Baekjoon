#include <iostream>
#include <stack>
#include <utility>

using namespace std;

int main(void){
    ios_base :: sync_with_stdio(false);cin.tie(NULL);cout.tie(NULL);

    stack<pair<int,int>> s;
    int n;
    
    cin>>n;
    
    int index=1;
    n++;
    while (--n) {
        int num;
        cin>>num;

        while (!s.empty()) {
            if(num<s.top().second){
                cout<<s.top().first<<" ";
                break;
            }
            s.pop();
        }

        if(s.empty()) cout<<"0 ";
        s.push(make_pair(index++, num));
    }

    return 0;

}