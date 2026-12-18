package com.training.dsa.algorithms.greedy;

import java.util.*;

/**
 * Activity Selection Problem using Greedy Algorithm
 * Select maximum number of activities that don't overlap
 */
public class ActivitySelection {

    static class Activity implements Comparable<Activity> {
        int start;
        int finish;
        int index;

        Activity(int start, int finish, int index) {
            this.start = start;
            this.finish = finish;
            this.index = index;
        }

        @Override
        public int compareTo(Activity other) {
            return this.finish - other.finish;
        }

        @Override
        public String toString() {
            return "Activity " + index + " (start: " + start + ", finish: " + finish + ")";
        }
    }

    // Function to select maximum number of activities
    public static List<Activity> selectActivities(Activity[] activities) {
        List<Activity> selectedActivities = new ArrayList<>();

        // Sort activities by finish time
        Arrays.sort(activities);

        // Select first activity
        selectedActivities.add(activities[0]);
        int lastFinishTime = activities[0].finish;

        // Select remaining activities
        for (int i = 1; i < activities.length; i++) {
            if (activities[i].start >= lastFinishTime) {
                selectedActivities.add(activities[i]);
                lastFinishTime = activities[i].finish;
            }
        }

        return selectedActivities;
    }

    public static void main(String[] args) {
        // Sample activities: (start, finish)
        Activity[] activities = {
            new Activity(1, 3, 1),   // Activity 1: 1-3
            new Activity(2, 5, 2),   // Activity 2: 2-5
            new Activity(4, 7, 3),   // Activity 3: 4-7
            new Activity(1, 8, 4),   // Activity 4: 1-8
            new Activity(5, 9, 5),   // Activity 5: 5-9
            new Activity(8, 10, 6)   // Activity 6: 8-10
        };

        System.out.println("All activities:");
        for (Activity activity : activities) {
            System.out.println(activity);
        }

        List<Activity> selected = selectActivities(activities);

        System.out.println("\nSelected activities (maximum non-overlapping):");
        for (Activity activity : selected) {
            System.out.println(activity);
        }

        System.out.println("\nTotal selected activities: " + selected.size());
    }
}