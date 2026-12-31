class Solution {
    public int removeDuplicates(int[] nums) {
        HashSet<Integer>ss=new HashSet<>();
        int k=0;
        for(int a:nums){
            if(ss.add(a)){
                // ss.add(a);
                nums[k]=a;
                k++;
            }
        }
        return k;
    }
}