class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            int d1 = Math.abs(arr[a] - x);
            int d2 = Math.abs(arr[b] - x);

            if (d1 != d2) return Integer.compare(d2, d1);
            return Integer.compare(arr[b], arr[a]);
        });

        for (int i = 0; i < arr.length; i++) {
            pq.offer(i);

            if (pq.size() > k) {
                pq.poll();
            }
        }

        List<Integer> ans = new ArrayList<>();

        while (!pq.isEmpty()) {
            ans.add(arr[pq.poll()]);
        }

        Collections.sort(ans);
        return ans;
    }
}