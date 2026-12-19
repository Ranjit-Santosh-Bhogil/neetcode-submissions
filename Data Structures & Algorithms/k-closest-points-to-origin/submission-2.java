
class Distance {
    int[] arr;
    long dist;

    public Distance(int[] arr) {
        this.arr = arr;
        this.dist = calculateDistance(arr);
    }

    private long calculateDistance(int[] point) {
        long x = point[0];
        long y = point[1];

        return x * x + y * y;
    }
}

class Solution {

    public int[][] kClosest(int[][] points, int k) {

        // Min Heap: smallest distance gets highest priority
        PriorityQueue<Distance> pq = new PriorityQueue<>(
            (a, b) -> Long.compare(a.dist, b.dist)
        );

        // Insert all points
        for (int[] point : points) {
            pq.offer(new Distance(point));
        }

        // Store k closest points
        int[][] ans = new int[k][2];

        for (int i = 0; i < k; i++) {

            Distance d = pq.poll();

            ans[i] = d.arr;
        }

        return ans;
    }
}
