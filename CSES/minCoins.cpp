
#include <bits/stdc++.h>
using namespace std;
#define INF 1e9+1
void solve() {
    int n, x;
    cin >> n >> x;

    vector<int> coins(n);

    for(int i = 0; i < n; i++) {
        cin >> coins[i];
    }

    vector<int> dp(x + 1, INF);

    dp[0] = 0;

    for(int val = 1; val <= x; val++) {
        for(int c : coins) {
            if(c <= val) {
                dp[val] = min(dp[val], dp[val - c] + 1);
            }
        }
    }

    cout << (dp[x] == INF ? -1 : dp[x]) << endl;
}

int main() {
    solve();
    return 0;
}
