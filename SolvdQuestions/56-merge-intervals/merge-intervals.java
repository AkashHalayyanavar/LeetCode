class Solution {
    public int[][] merge(int[][] intervals) {

        
        // When you don't know the size yet (Using a List)
        List<int[]> list = new ArrayList<>();

        Arrays.sort(intervals, (a,b) -> {
            if(a[0] != b[0])
                return a[0] - b[0];
            return a[1] - b[1];
        });

        int n = intervals.length;

        if (n == 1)
            return intervals;

        int[] prev = intervals[0];

        for (int i=1; i<n; i++) {
            int[] curr = intervals[i];

            // orverlap case
            if (curr[0] <= prev[1]) {
                prev[1] = Math.max(prev[1], curr[1]);
            } else { // non-overlap case
                list.add(prev);
                prev = curr;
            }
        }

        list.add(prev);

        return list.toArray(new int[0][]);
        
    }
}