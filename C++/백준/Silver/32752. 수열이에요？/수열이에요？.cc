#include <bits/stdc++.h>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int n,l,r;

  cin>>n>>l>>r;

  int *arr=new int[n];

  for(int i=0;i<n;i++){
    cin>>arr[i];
  }

  sort(arr + (l - 1), arr + r);

  bool flag=true;
  int before = arr[0];

  for(int i=1;i<n;i++){
    if (before <= arr[i]) {
      before = arr[i];
    } else {
      flag=false;
      break;
    }
  }

  cout<<(flag?1:0);

  delete [] arr;

  return 0;
}
