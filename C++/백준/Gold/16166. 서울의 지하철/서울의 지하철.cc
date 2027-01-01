#include <bits/stdc++.h>

using namespace std;
// 역 번호 문자열 등으로 치환 필요


struct Node {
  int index;
  int line;
  int change = 0;

  bool operator<(const Node n) const { return this->change > n.change; }
};

int main(void) {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  unordered_map<int, vector<int>> nodes;
  unordered_map<int, int> stations;
  vector<int> *graph;
  int target;
  int result = -1;

  int N;
  cin >> N;

  graph = new vector<int>[N];

  int temp=0;

  for (int i = 0; i < N; ++i) {
    int k;
    cin >> k;
    while (k--) {
      int n;
      cin >> n;
      if(stations.find(n)==stations.end()){
        stations.emplace(n,temp);
        temp++;
      }
      graph[i].push_back(n);
      if (nodes.find(n) == nodes.end()) {
        vector<int> vec;
        vec.push_back(i);
        nodes.emplace(n, vec);
      } else
        nodes[n].push_back(i);
    }
  }

  cin >> target;
  priority_queue<Node> pq;

  bool ** visited=new bool*[temp+1];
  for(int i=0;i<=temp;++i){
    visited[i]=new bool[N+1]();
  }

  for(auto l:nodes[0]){
    pq.push({0, l, 0});
  }

  while (!pq.empty()) {
    Node n = pq.top();
    pq.pop();
    int index = n.index;
    if (index == target) {
      cout << n.change;
      return 0;
    } 

    visited[stations[n.index]][n.line]=true;

    for (auto a : graph[n.line]) {
      if(!visited[stations[a]][n.line])
        pq.push({a, n.line, n.change});
    }

    for (auto l : nodes[index]) {
      if(!visited[stations[n.index]][l])
        pq.push({index, l, n.change + 1});
    }
  }

  cout << -1;

  return 0;
}