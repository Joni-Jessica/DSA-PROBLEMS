class Solution {
    public int[] rearrangeArray(int[] nums) {
        int n = nums.length;
        List<Integer> pos = new ArrayList<>();
        List<Integer> neg = new ArrayList<>();
        for (int num : nums) {
            if (num > 0)
                pos.add(num);
            else
                neg.add(num);
        }
        int posIdx = 1, negIdx = 0;
        int[] ans = new int[n];
        ans[0] = pos.get(0);
        for (int i = 1; i < n; i++) {
            if (i % 2 == 0) {
                ans[i] = pos.get(posIdx);
                posIdx++;
            } else {
                ans[i] = neg.get(negIdx);
                negIdx++;
            }
        }
        return ans;
    }
}