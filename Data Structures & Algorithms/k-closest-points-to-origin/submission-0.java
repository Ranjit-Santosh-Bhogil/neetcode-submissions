public class Distance{
    int arr[];
    double dist;
    public Distance(int arr[],double dist){
        this.arr = arr;
        this.dist = dist;
    }
}
class Solution {
    public int[][] kClosest(int[][] points, int k) {
        PriorityQueue<Distance> pq = new PriorityQueue<>(
            (a,b)->Double.compare(a.dist,b.dist)
        );
        
        for(int[] point : points){
            int x2 = point[0];
            int y2 = point[1];

            double dist = Math.sqrt(
                    Math.pow((x2-0),2)+Math.pow((y2-0),2)
                );

            pq.offer(new Distance(point,dist));
        }
        int ans[][] = new int[k][2];

        for(int i=0;i<k;i++){
            Distance d = pq.poll();

            int[] arr = d.arr;
            
            ans[i][0] = arr[0];
            ans[i][1] = arr[1];
    
        }
        return ans;
    }
}
