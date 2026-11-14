#include <iostream>
#include <vector>
#include <algorithm>
#include <stack>
using namespace std;
int main() {
	int N; cin>>N;
	vector<string> g(N);
	for(int i=0;i<N;i++) cin>>g[i];
	string ans="";
    if(N>0) ans+=g[0][0];
	vector<pair<int,int>> cells={{0,0}};
	vector<vector<bool>> vis(N,vector<bool> (N,false));
    if(N>0) vis[0][0]=true;
    while(ans.length()<2*N-1){
        char sm='z'+1;
        vector<pair<int,int>> nextcells;
        for(auto[row,col]:cells){
            if(col+1<N&&!vis[row][col+1]){
                   char curr=g[row][col+1];
               if(curr<=sm){
                   if(curr<sm){
                       nextcells.clear();
                       sm=g[row][col+1];
                   }
                   nextcells.push_back(make_pair(row,col+1));
                   vis[row][col+1]=true;
               }
            }
            if(row+1<N&&!vis[row+1][col]){
                char curr=g[row+1][col];
                if(curr<=sm){
                    if(curr<sm){
                        nextcells.clear();
                        sm=g[row+1][col];
                    }
                    nextcells.push_back(make_pair(row+1,col));
                    vis[row+1][col]=true;
                }
            }
        }
        ans+=sm;
        cells=nextcells;
    }
    cout<<ans<<endl;
    
}