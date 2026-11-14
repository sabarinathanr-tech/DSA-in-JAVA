#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
#define INF 1e9
long long find(vector<long long>& seg,int node,int nl,int nr,int lt,int rt){
    if(lt>nr||rt<nl)  return INF;
    if(lt<=nl&&rt>=nr)  return seg[node];
    int mid=(nl+nr)/2;
    long lc=find(seg,2*node,nl,mid,lt,rt);
    long rc=find(seg,2*node+1,mid+1,nr,lt,rt);
    return min(lc,rc);
}
void update(vector<long long>& seg,int node,int nl,int nr,int lt,int rt,long long val){
    if(lt>nr||rt<nl) return;
    if(nl==nr){
        seg[node]=val;
        return;
    }
    int mid=(nl+nr)/2;
    update(seg,2*node,nl,mid,lt,rt,val);
    update(seg,2*node+1,mid+1,nr,lt,rt,val);
    seg[node]=min(seg[node*2],seg[node*2+1]);
}
int main() {
    int n,m;
    cin>>n>>m;
    int newN=1;
    while(newN<n)  newN=newN<<1;
    vector<long long> seg(2*newN,INF);
    for(int i=newN;i<newN+n;i++){
        cin>>seg[i];
    }
    for(int i=newN-1;i>=1;i--){
        seg[i]=min(seg[i+i],seg[i+i+1]);
    }
    n=newN;
    while(m--){
        int op;
        cin>>op;
        if(op==1){
            int k;
            long long u;
            cin>>k>>u;
            update(seg,1,1,n,k,k,u); 
        }
        else{
            int lt,rt;
            cin>>lt>>rt;
            cout<<find(seg,1,1,n,lt,rt)<<endl;
        }
    }
}