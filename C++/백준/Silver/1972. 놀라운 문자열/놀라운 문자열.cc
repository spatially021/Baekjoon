#include <bits/stdc++.h>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    while(true){
        string str;

        cin>>str;

        if(str=="*"){
            break;
        }

        int len=str.length();

        set<string> s;

        bool flag=true;

        for(int i=1;i<=len-2;++i){
            
            for(int j=0;j+i<len;++j){
                string a=to_string(str.at(j))+to_string(str.at(i+j));
                if(s.find(a)==s.end()){
                    s.emplace(a);
                }else{
                    flag=false;
                    break;
                }
            }

            s.clear();

            if(!flag){
                break;
            }
        }

        if(flag){
            cout<<str<<" is surprising.\n";
        }else{
            cout<<str<<" is NOT surprising.\n";
        }


    }

    return 0;
}
