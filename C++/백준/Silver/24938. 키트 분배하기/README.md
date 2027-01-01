# [Silver II] 키트 분배하기 - 24938 

[문제 링크](https://acmicpc.net/problem/24938) 

### 성능 요약

메모리: 3684 KB, 시간: 44 ms, 언어: C++17, 점수: 100점

### 분류

그리디

### 제출 일자

2025년 09월 04일 09:48:05

### 문제 설명

<p>서울과학고 기숙사에는 $N$개의 방이 일렬로 나열되어 있습니다. 교사들은 교내 방역을 위해 기숙사의 각 방에 진단 키트를 제공했습니다.</p>

<p>그러나 분배 과정에서 실수가 있었고, 방마다 받은 키트의 수가 다르게 되었습니다. 구체적으로, $i$번 방에서 받은 키트의 수는 $A_i$개입니다. 학생들은 이 상황을 해결하기 위해 키트를 서로 주고받기로 했습니다.</p>

<p>서로 멀리 떨어진 방끼리 키트를 주고받으면 소란스럽기 때문에, 키트는 인접한 방끼리만 주고받을 수 있습니다. 이때 한 방에서 <strong>인접한</strong> 다른 방으로 키트 <strong>한 개</strong>를 건네줄 때 <strong>혼잡도</strong>가 1 증가합니다. 당연하게도, 키트가 없는 방에서는 다른 방으로 키트를 건네줄 수 없습니다.</p>

<p>혼잡도가 너무 높으면 학생들이 벌점을 받을 수 있기 때문에, 학생들은 혼잡도를 최소로 하여 모든 방이 같은 수의 키트를 가지고 있도록 할 계획입니다. 이때 목표를 달성하기 위한 혼잡도의 최솟값을 구해 봅시다. <strong>전체 키트의 수는 방의 수의 배수임이 보장됩니다.</strong></p>

### 입력 

 <p>첫 줄에는 방의 개수를 나타내는 정수 $N$이 주어집니다.</p>

<p>다음 줄에는 각 방이 초기에 받은 키트 수를 나타내는 정수 $A_1, A_2, \cdots, A_N$이 공백을 사이에 두고 주어집니다.</p>

### 출력 

 <p>최소의 혼잡도를 출력합니다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>9</td><td class="subtask-body"><p>모든 $A_i$가 동일하다.</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>16</td><td class="subtask-body"><p>$A_i$들 중 최빈값은 $N-1$회 이상 등장한다.</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>35</td><td class="subtask-body"><p>$1 \le N \le 100$, $1 \le A_i \le 100$</p>
</td></tr><tr data-subtask-id="4"><td>4</td><td>40</td><td class="subtask-body"><p>추가 제한 조건이 없다.</p>
</td></tr></tbody></table></div>

