#include <iostream>
#include <vector>
#include <algorithm>
#include <stack>
using namespace std;
void find(int r,int c,int row,int col,vector<vector<int>>& mat,vector<int>& arr1,vector<int>& arr2,stack<int>& ans,int rem){
    if(rem==0) return;
    if(arr1[row-1]==arr2[col-1]){
        ans.push(arr1[row-1]);
        find(r,c,row-1,col-1,mat,arr1,arr2,ans,rem-1);
    }
    else{
        if(mat[row-1][col]>mat[row][col-1])
            find(r,c,row-1,col,mat,arr1,arr2,ans,rem);
        else
            find(r,c,row,col-1,mat,arr1,arr2,ans,rem);
    }
}

int main() {
    int n,m;
    cin>>n>>m;
    vector<int> arr1(n);
    vector<int> arr2(m);
    for(int i=0;i<n;i++){
        cin>>arr1[i];
    }
    for(int i=0;i<m;i++){
        cin>>arr2[i];
    }
    vector<vector<int>> mat(n+1,vector<int> (m+1,0));
    for(int row=1;row<=n;row++){
        for(int col=1;col<=m;col++){
            if(arr1[row-1]==arr2[col-1])
                mat[row][col]=1+mat[row-1][col-1];
            else
                mat[row][col]=max(mat[row-1][col],mat[row][col-1]);
        }
    }
    cout<<mat[n][m]<<endl;
    stack<int> ans;
    find(n,m,n,m,mat,arr1,arr2,ans,mat[n][m]);
    while(!ans.empty()){
        cout<<ans.top()<<" ";
        ans.pop();
    }
    
}