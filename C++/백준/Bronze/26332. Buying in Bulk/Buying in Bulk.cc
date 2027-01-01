#include <iostream>

using namespace std;

int main(void) {
    ios_base::sync_with_stdio(false);
    cin.tie(NULL);
    cout.tie(NULL);

    int n;
    cin>>n;

    for(int i=0;i<n;i++){
        int c,p;
        cin>>c>>p;
        cout<<c<<" "<<p<<"\n"<<(c-1)*(p-2)+p<<"\n";

    }

    return 0;
}