class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones){heap.offer(s);}

        while (heap.size() > 1){
            int x = heap.poll();
            int y = heap.poll();

            if (y != x) {heap.offer(x-y);}
        }

        if (heap.size() == 0) return 0;

        return heap.poll();
        
    }
}
