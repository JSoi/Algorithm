package com.soi.leetcode;

import java.util.PriorityQueue;

/**
 * <a href="https://leetcode.com/problems/process-tasks-using-servers">process-tasks-using-servers</a>
 */
public class LC_process_tasks_using_servers {
    public int[] assignTasks(int[] servers, int[] tasks) {
        PriorityQueue<Server> workingQueue = new PriorityQueue<>();
        PriorityQueue<Server> idleQueue = new PriorityQueue<>();
        for (int i = 0; i < servers.length; i++) {
            idleQueue.offer(new Server(servers[i], i));
        }
        int[] answer = new int[tasks.length];
        for (int time = 0; time < tasks.length; time++) {
            int t = tasks[time];
            Server latest;
            if (idleQueue.isEmpty()) {
                latest = workingQueue.poll();
                latest.updateTime(latest.availableTime + t);
            } else {
                latest = idleQueue.poll();
                latest.updateTime(time + t);
            }
            workingQueue.offer(latest);
            answer[time] = latest.index;
            while (!workingQueue.isEmpty() && workingQueue.peek().availableTime <= time + 1) {
                Server idleServer = workingQueue.poll();
                idleServer.updateTime(0);
                idleQueue.offer(idleServer);
            }
        }
        return answer;
    }

    private static class Server implements Comparable<Server> {
        int index;
        int weight;
        long availableTime;

        public Server(int weight, int index) {
            this.weight = weight;
            this.index = index;
            this.availableTime = 0;
        }

        void updateTime(long time) {
            this.availableTime = time;
        }

        @Override
        public int compareTo(Server other) {
            if (this.availableTime != other.availableTime) {
                return Long.compare(this.availableTime, other.availableTime);
            }
            if (this.weight != other.weight) {
                return Integer.compare(this.weight, other.weight);
            }
            return Integer.compare(this.index, other.index);
        }
    }
}
