#include <bits/stdc++.h>
#include <string>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int n;
  cin>>n;

  int count=0;

  int num=666;

  while (true) {
    string str=to_string(num);
    if(str.find("666")!=-1){
      count++;
      if(count==n)break;
    }
    num++;
  }

  cout<<num;

  return 0;
}
