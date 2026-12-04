class Solution {
    public boolean canAliceWin(int n) {
        int cnt=0;
        for(int i=10;i>0;i--){
            if(n>=i){
                cnt++;
                n-=i;
            }
            else break;
        }
        if(cnt%2!=0) return true;
        return false;
    }
}