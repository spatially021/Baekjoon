#include <iostream>
#include <string>

using namespace std;

int main(){
    
    string s;
    int n;
    int cnt=0;
    cin>>s;
    cin>>n;
    
    for(int i=0;i<n;i++){
        string S;
        cin>>S;
        if(s==S) cnt++;
    }
    
    cout<<cnt;
    
}