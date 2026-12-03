class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer, Integer> res = new HashMap<>();
        int n = numbers.length;
        for(int i = 0; i < n; i++){
            int diff = target - numbers[i];
            if(res.containsKey(diff)){
                return new int[]{res.get(diff), i+1};
            }
            res.put(numbers[i], i + 1);
        }
        return new int[0];
    }
}
