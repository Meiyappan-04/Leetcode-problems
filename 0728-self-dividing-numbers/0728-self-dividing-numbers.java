class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> list = new ArrayList<>();
           for(int i = left;i<=right;i++){
            if(i<10){
                list.add(i);
            }
           else{
             int x = i;
            boolean found = false;
            while(x>0){
                int rem = x % 10;
                if(rem ==0 || i%rem !=0){
                    found = true;
                    break;
                }
                x = x / 10;
            }
            if(!found){
                list.add(i);
            }
           }
           }
           return list;
    }
}