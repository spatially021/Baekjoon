#include <bits/stdc++.h>

using namespace std;

int main(void) {
 ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);
  
  int N;
  cin>>N;

  double * dp= new double[N+7]();

  for(int s=N;s>=0;--s){
    double temp=0;
    for(int i=1;i<7;i++){
      temp+=dp[s+i];
    }
    temp/=6;
    dp[s]=temp+1;
  }

  cout<<fixed << setprecision(17) << dp[1];

  return 0;
}
