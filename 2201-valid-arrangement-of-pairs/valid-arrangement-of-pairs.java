class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> edges = new HashMap<>();
        Map<Integer, Integer> balance = new HashMap<>();
        for (int[] pair : pairs) {
            edges.computeIfAbsent(pair[0], key -> new ArrayDeque<>()).push(pair[1]);
            balance.merge(pair[0], 1, Integer::sum);
            balance.merge(pair[1], -1, Integer::sum);
        }

        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : balance.entrySet()) {
            if (entry.getValue() == 1) {
                start = entry.getKey();
                break;
            }
        }

        int[][] answer = new int[pairs.length][2];
        int next = pairs.length - 1;
        int[] stack = new int[pairs.length + 1];
        int size = 1;
        stack[0] = start;
        while (size > 0) {
            int node = stack[size - 1];
            Deque<Integer> choices = edges.get(node);
            if (choices != null && !choices.isEmpty()) {
                stack[size++] = choices.pop();
            } else {
                size--;
                if (size > 0) {
                    answer[next][0] = stack[size - 1];
                    answer[next--][1] = node;
                }
            }
        }
        return answer;
    }
}