#include <iostream>
#include <vector>
#include <algorithm>
using namespace std;
long long find(vector<long long>& seg,int node,int nl,int nr,int lt,int rt){
    if(lt>nr||rt<nl)  return 0;
    if(lt<=nl&&rt>=nr){
        return seg[node];
    }
    int mid=(nl+nr)/2;
    long long lc=find(seg,node*2,nl,mid,lt,rt);
    long long rc=find(seg,node*2+1,mid+1,nr,lt,rt);
    return seg[node]+lc+rc;
    +
}
void update(vector<long long>& seg,int node,int nl,int nr,int lt,int rt,long long val){
    if(lt>nr||rt<nl)  return;
    if(lt<=nl&&rt>=nr){
        seg[node]+=val;
        return;
    }
    int mid=(nl+nr)/2;
    update(seg,node*2,nl,mid,lt,rt,val);
    update(seg,node*2+1,mid+1,nr,lt,rt,val);

}
int main(){
    int n,q;
    cin>>n>>q;
    int newN=1;
    while(newN<n)  newN*=2;
    vector<long long> seg(newN*2,0);
    for(int i=newN;i<newN+n;i++){
        cin>>seg[i];
    }
    n=newN;
    while(q--){
        int op;
        cin>>op;
        if(op==1){
            int a,b;
            long long u;
            cin>>a>>b>>u;
            update(seg,1,1,n,a,b,u);
        }
        else{
            int k;
            cin>>k;
            cout<<find(seg,1,1,n,k,k)<<endl;
            
        }
    }
}