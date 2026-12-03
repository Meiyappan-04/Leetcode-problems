class Solution {
    public int subtractProductAndSum(int n) {
        if(n<10){
            return 0;
        }
        else{
            int x = n;
            int sum = 0;
            int pro = 1;
            while(x>0){
                int rem = x%10;
                sum +=rem;
                pro = pro*rem;
                x/=10;
            }
            int res = pro - sum;
            return res;
        }
    }
}