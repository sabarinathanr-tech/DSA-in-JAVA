#include <bits/stdc++.h>
using namespace std;

void solve(){
    int N;cin>>N;
    vector<int> dp(N+1,0);
    dp[0]=1;
    for(int val=1;val<=N;val++){
        for(int d=1;d<=6;d++){
            if(d>val)   continue;
            dp[val]=(dp[val]+dp[val-d])%1000000007;
        }
    }
    cout<<dp[N]<<endl;
}

int main() {
	solve();

}
