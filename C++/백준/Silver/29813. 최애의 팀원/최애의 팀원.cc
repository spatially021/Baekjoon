#include <bits/stdc++.h>
#include <queue>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int n;

  cin>>n;

  queue<pair<string,int>> q;

  for(int i=0;i<n;i++){
    string str;
    int a;
    cin>>str>>a;
    q.push({str,a});
  }

  while (q.size()>1) {
    pair<string,int> p=q.front();
    q.pop();
    int cycle=p.second%100;
    for(int i=0;i<cycle-1;i++){
      pair<string,int> temp=q.front();
      q.pop();
      q.push(temp);
    }
    q.pop();
  }

  cout<<q.front().first;

  return 0;
}
