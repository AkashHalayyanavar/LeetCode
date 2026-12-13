class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        
        int n = trips.length;
        int[] distance = new int[1001];

        for (int i=0; i<n; i++) {
            
            int numOfPassengers = trips[i][0];
            int begin = trips[i][1];
            int end = trips[i][2];
            
            distance[begin] += numOfPassengers;
            distance[end] -= numOfPassengers;

        }

        int sum = 0;
        for (int i=0; i<distance.length; i++) {
            sum += distance[i];

            if (sum > capacity)
                return false;
        }

        return true;
    }
}