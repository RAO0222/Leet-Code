class Solution {
    public boolean canAliceWin(int n) {
       int count =0;
       for(int i=10;i>=1;i--)
       {
        if(n>=i)
        {
            count++;
            n=n-i;
        }
        else break;
       }
       if(count%2==0)return false;
       return true;

    }
}