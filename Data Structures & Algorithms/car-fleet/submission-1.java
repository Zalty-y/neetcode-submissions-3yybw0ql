class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] pair = new int[n][2];
        for (int i = 0; i < n; i++) {
            pair[i][0] = position[i];
            pair[i][1] = speed[i];
        }
        Arrays.sort(pair, (a, b) -> Integer.compare(a[0], b[0]));

        Stack<Double> fleets = new Stack<>();

        for (int i = 0; i < n; i++) {
            double time = (double) (target - pair[i][0]) / pair[i][1];

            while (!fleets.isEmpty() && fleets.peek() <= time) {
                fleets.pop();
            }

            fleets.push(time);
        }

        return fleets.size();
    }
}
