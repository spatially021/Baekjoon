#include <iostream>
#include <vector>

using namespace std;

int n;
vector<int> arr;

int main(void) {
    cout.tie(NULL);cin.tie(NULL);ios_base::sync_with_stdio(false);

    cin>>n;

    long int aver=0;
    
    for(int i=0;i<n;i++){
        int temp;
        cin>>temp;
        aver+=temp;
        arr.push_back(temp);
    }

    long int ans=0;

    aver/=n;

    for(int i=0;i<n-1;i++){
        if(arr[i]-aver<0){
            int diff=aver-arr[i];
            for(int j=i+1;j<n;j++){
                if(diff>arr[j]){
                    diff-=arr[j];
                    ans+=(j-i)*arr[j];
                    arr[j]=0;
                }else{
                    arr[j]-=diff;
                    ans+=(j-i)*diff;
                    break;
                }
            }
        }else{
            ans+=arr[i]-aver;
            arr[i+1]+=arr[i]-aver;
        }
    }
    
    cout<<ans;
    
    return 0;
}