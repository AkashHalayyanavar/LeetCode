class Solution {
    public int findKthLargest(int[] nums, int k) {
        
        // Define Max Heap
        Queue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        // insert into max heap
        for (int num: nums) {
            pq.add(num);
        }

        // Pop top k-1 elements
        for (int i=0; i<k-1; i++) {
            pq.poll();
        }

        // return top element now after popping k-1 elements
        return pq.peek();
    }
}