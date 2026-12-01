/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public boolean canAttendMeetings(List<Interval> intervals) {
        if(intervals.size() < 1){
            return true;
        }

        Collections.sort(intervals,Comparator.comparingInt(i -> i.start));

        for(int i=1;i<intervals.size();i++){

            Interval n1 = intervals.get(i-1);
            Interval n2 = intervals.get(i);

            if(n1.end > n2.start){
                return false;
            }

        }

        return true;
    }
}
