class Solution {
    public int maxPoints(int[][] points) {
        int n = points.length;
        if (n <= 2) return n;
        
        int ans = 0;
        
        for (int i = 0; i < n; i++) {
            Map<String, Integer> map = new HashMap<>();
            int max = 0;
            
            for (int j = 0; j < n; j++) {
                if (i == j) continue;
                
                int dx = points[j][0] - points[i][0];
                int dy = points[j][1] - points[i][1];
                
                int g = gcd(dx, dy);
                dx /= g;
                dy /= g;
                
                // Fix sign: make dx always positive
                // So slope 1/2 and -1/-2 become same
                if (dx < 0) {
                    dx = -dx;
                    dy = -dy;
                }
                // For vertical line dx=0, make dy = 1
                if (dx == 0) dy = 1;
                
                String key = dy + "/" + dx;
                map.put(key, map.getOrDefault(key, 0) + 1);
                max = Math.max(max, map.get(key));
            }
            // +1 for point i itself
            ans = Math.max(ans, max + 1);
        }
        return ans;
    }
    
    private int gcd(int a, int b) {
        if (b == 0) return a;
        return gcd(b, a % b);
    }
}