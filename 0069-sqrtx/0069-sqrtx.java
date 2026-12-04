class Solution {
    public int mySqrt(int x) {
        int s = 0; 
        int e = x; 
        int ans =-1;
        while(s<=e){
            int mid = s+(e-s)/2;
            if(x==1 || x==0){
                return x;
            }
            else if(mid==x/mid){
                return mid;
            }
            else if(mid<=x/mid){
                ans =mid;
                s= mid+1;
            
            }
            else{
                
                e=mid-1;

            }
        }
        return ans;
    }
}