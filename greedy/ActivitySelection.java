package greedy;

import java.util.*;

public class ActivitySelection {

    public static void main(String[] args) {

        int[] start1 = { 1, 3, 0, 5, 8, 5 };
        int[] end1 = { 2, 4, 6, 7, 9, 9 };
        System.out.println(selectActivities(start1, end1));

        int[] start2 = { 1, 2, 3 };
        int[] end2 = { 4, 4, 4 };
        System.out.println(selectActivities(start2, end2));
    }

    static int selectActivities(int[] start, int[] end) {
        int n = start.length;
        int[][] activities = new int[n][2];

        for (int i = 0; i < n; i++) {
            activities[i][0] = start[i];
            activities[i][1] = end[i];
        }

        // Alternative: Arrays.sort(activities, new Comparator<int[]>() {
        //     public int compare(int[] a, int[] b) {
        //         return Integer.compare(a[1], b[1]);
        //     }
        // });
        Arrays.sort(activities, (a, b) -> Integer.compare(a[1], b[1]));

        int count = 1;
        int lastEnd = activities[0][1];

        for (int i = 1; i < n; i++) {
            if (activities[i][0] >= lastEnd) {
                count++;
                lastEnd = activities[i][1];
            }
        }

        return count;
    }
}
