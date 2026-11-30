
class Solution {
    public int minMeetingRooms(List<Interval> intervals) {

        if (intervals == null || intervals.isEmpty()) {
            return 0;
        }

        // 1. Sort meetings by start time
        Collections.sort(intervals,
            Comparator.comparingInt(i -> i.start));

        // 2. Min Heap stores meeting end times
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();

        // 3. Process each meeting
        for (Interval meeting : intervals) {

            // If earliest meeting has finished,
            // reuse that room
            if (!minHeap.isEmpty() &&
                meeting.start >= minHeap.peek()) {

                minHeap.poll();
            }

            // Allocate room for current meeting
            minHeap.offer(meeting.end);
        }

        // 4. Heap size = minimum rooms required
        return minHeap.size();
    }
}
