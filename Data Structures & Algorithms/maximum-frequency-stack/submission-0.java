class FreqStack {
    private Map<Integer, Integer> freqMap;
    private Map<Integer, Deque<Integer>> groupMap;
    private int maxFreq;

    public FreqStack() {
        freqMap = new HashMap<>();
        groupMap = new HashMap<>();
        maxFreq = 0;
    }

    public void push(int val) {
        int freq = freqMap.getOrDefault(val, 0) + 1;
        freqMap.put(val, freq);
        if (freq > maxFreq) {
            maxFreq = freq;
        }
        groupMap.computeIfAbsent(freq, k -> new ArrayDeque<>()).push(val);
    }
    public int pop() {
        Deque<Integer> stack = groupMap.get(maxFreq);
        int val = stack.pop();
        freqMap.put(val, freqMap.get(val) - 1);
        if (stack.isEmpty()) {
            maxFreq--;
        }
        return val;
    }
}