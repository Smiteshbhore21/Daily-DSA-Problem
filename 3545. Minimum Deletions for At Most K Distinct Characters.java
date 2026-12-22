class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> mp = new HashMap<>();

        for (char ch : s.toCharArray()) {
            mp.put(ch, mp.getOrDefault(ch, 0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(mp.values());

        int result = 0;
        while (pq.size() > k) {
            result += pq.poll();
        }

        return result;
    }
}
