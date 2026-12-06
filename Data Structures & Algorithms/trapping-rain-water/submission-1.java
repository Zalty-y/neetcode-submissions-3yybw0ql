class Solution {
    public int trap(int[] height) {
        int n = height.length;
        int leftWall = 0;
        Stack<Integer> rightWalls = new Stack<>();
        int answer = 0;

        for (int i = n - 1; i >= 0; i--) {
            int current = height[i];
            if (rightWalls.empty() || current >= height[rightWalls.peek()]) {
                rightWalls.push(i);
            }
        }

        for (int i = 1; i < n-1; i++) {
            int current = height[i];
            int rightWall = rightWalls.peek();
            while (i >= rightWall) {
                rightWalls.pop();
                rightWall = rightWalls.peek();
            }
            
            int water = Math.min(height[leftWall], height[rightWall]) - current;
            answer += Math.max(water, 0);

            leftWall = height[leftWall] < current ? i : leftWall;
        }

        return answer;
    }
}
