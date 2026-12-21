public class Solution {
    public int leastInterval(char[] tasks, int n) {
        // PHASE 1: Count how many times each task (A, B, C...) appears.
        int[] counts = new int[26];
        for (char t : tasks) {
            counts[t - 'A']++;
        }

        // PHASE 2: Store frequencies in a Max-Heap.
        // We only care about the count, not which specific task it is.
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int count : counts) {
            if (count > 0) {
                maxHeap.add(count);
            }
        }

        int time = 0;
        // The queue stores [remaining_count, time_when_available]
        Queue<int[]> waitQueue = new LinkedList<>();

        // PHASE 3: Simulate the CPU cycles.
        while (!maxHeap.isEmpty() || !waitQueue.isEmpty()) {
            time++;

            if (!maxHeap.isEmpty()) {
                // Pick the task with the highest frequency to work on.
                int remainingCount = maxHeap.poll() - 1;

                // If there's more of this task left, put it in the "waiting room"
                // until its cooldown (n) is over.
                if (remainingCount > 0) {
                    waitQueue.add(new int[]{remainingCount, time + n});
                }
            } else {
                // CPU is idle because no tasks are available to run yet.
                // Fast-forward time to the next available task in the waitQueue.
                time = waitQueue.peek()[1];
            }

            // Check if any task in the waiting room is ready to be put back in the heap.
            if (!waitQueue.isEmpty() && waitQueue.peek()[1] == time) {
                maxHeap.add(waitQueue.poll()[0]);
            }
        }

        return time;
    }
}


