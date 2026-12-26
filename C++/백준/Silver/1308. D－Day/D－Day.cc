#include <bits/stdc++.h>

using namespace std;

int main() {
  ios_base::sync_with_stdio(false);
  cin.tie(nullptr);
  cout.tie(nullptr);

  int year,month,day,eYear,eMonth,eDay;

  cin>>year>>month>>day>>eYear>>eMonth>>eDay;

  int result=0;

  int bYear=year+1000,bMonth=month,bDay=day;

  while (true) {
    day++;
    if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
      if(day==32){
        day=1;
        month++;
        if(month==13){
          month=1;
          year++;
        }
      }
    }else if(month==2){
      if(day==29){
        if (!((year % 4 == 0 && year % 100 != 0)||year%400==0)){
          day=1;
          month++;
        }
      }else if(day==30){
        day=1;
        month++;
      }
    }else{
      if (day == 31) {
        day = 1;
        month++;
      }
    }
    if (year == bYear && month == bMonth && day == bDay) {
      result = -1;
      break;
    }
    if(year==eYear&&month==eMonth&&day==eDay) break;
    result++;
    

  }

  if(result==-1) cout<<"gg";
  else cout<<"D-"<<(result+1);


  return 0;
}
