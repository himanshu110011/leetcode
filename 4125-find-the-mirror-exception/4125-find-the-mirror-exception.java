class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> p = new HashSet<>();
        for(int num : nums){
            p.add(num);
        }
        for(int num : nums){
            int rev = reverse(num);
            if(!p.contains(rev))return num;
        }
    return -1;
    }
    public int reverse(int n){
        int rev = 0;
        while(n > 0){
            int r = n % 10;
            rev = rev * 10 + r;
            n = n / 10;
        }
        return rev;
    }
}
