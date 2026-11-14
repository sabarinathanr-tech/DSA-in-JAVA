#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
#define INF 1e9
int find(vector<int>& seg,int node,int nl,int nr,int lt,int rt){
    if(lt>nr||rt<nl)  return INF;
    if(lt<=nl&&rt>=nr)  return seg[node];
    int mid=(nl+nr)/2;
    int lc=find(seg,2*node,nl,mid,lt,rt);
    int rc=find(seg,2*node+1,mid+1,nr,lt,rt);
    return min(lc,rc);
}
int main() {
    int n,m;
    cin>>n>>m;
    int newN=1;
    while(newN<n)  newN=newN<<1;
    vector<int> seg(2*newN,INF);
    for(int i=newN;i<newN+n;i++){
        cin>>seg[i];
    }
    for(int i=newN-1;i>=1;i--){
        seg[i]=min(seg[i+i],seg[i+i+1]);
    }
    n=newN;
    while(m--){
        int lt,rt;
        cin>>lt>>rt;
        cout<<find(seg,1,0,n-1,lt-1,rt-1)<<endl;
    }
}