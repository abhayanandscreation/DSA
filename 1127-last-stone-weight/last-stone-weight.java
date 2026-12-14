class Solution {
    public int lastStoneWeight(int[] stones) {
       PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
       for(int ele: stones){
        pq.add(ele);
       }
       while(pq.size()>1){
        int x = pq.remove();
        int y = pq.remove();
        int net = Math.abs(x-y);
        if(net>0){
            pq.add(net);
        }
       }
        return pq.isEmpty() ? 0 : pq.remove();
    }
}