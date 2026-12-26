class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) -> Integer.compare(positions[a], positions[b]));

        Deque<Integer> stack = new ArrayDeque<>();
        for (int curr : order) {
            if (directions.charAt(curr) == 'R') {
                stack.push(curr);
            } else {
                while (!stack.isEmpty() && healths[curr] > 0) {
                    int top = stack.peek();
                    if (healths[top] < healths[curr]) {
                        stack.pop();
                        healths[top] = 0;
                        healths[curr]--;
                    } else if (healths[top] > healths[curr]) {
                        healths[top]--;
                        healths[curr] = 0;
                    } else {
                        stack.pop();
                        healths[top] = 0;
                        healths[curr] = 0;
                    }
                }
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int h : healths) {
            if (h > 0) {
                result.add(h);
            }
        }
        return result;
    }
}