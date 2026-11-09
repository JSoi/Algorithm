package com.soi.leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.TreeSet;

/**
 * <a href="https://leetcode.com/problems/find-servers-that-handled-most-number-of-requests">find-servers-that-handled-most-number-of-requests</a>
 */
public class LC_find_servers_that_handled_most_number_of_requests {
    public static void main(String[] args) {
        LC_find_servers_that_handled_most_number_of_requests problem = new LC_find_servers_that_handled_most_number_of_requests();
        problem.busiestServers(3, new int[]{1, 2, 3, 4, 8, 9, 10}, new int[]{5, 2, 10, 3, 1, 2, 2});
    }

    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        PriorityQueue<Server> workingQueue = new PriorityQueue<>((a, b) -> {
            if (a.availableTime != b.availableTime) {
                return Long.compare(a.availableTime, b.availableTime);
            }
            return Integer.compare(a.index, b.index);
        });

        TreeSet<Integer> idleSet = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            idleSet.add(i);
        }

        int[] answer = new int[k];
        int maxRequests = 0;
        for (int i = 0; i < arrival.length; i++) {
            int time = arrival[i];
            while (!workingQueue.isEmpty() && workingQueue.peek().availableTime <= time) {
                Server idleServer = workingQueue.poll();
                idleSet.add(idleServer.index);
            }
            if (idleSet.isEmpty()) {
                continue;
            }

            int preferred = i % k;
            Integer targetServer = idleSet.ceiling(preferred);
            if (targetServer == null) {
                targetServer = idleSet.first();
            }
            idleSet.remove(targetServer);
            long availableTime = (long) time + load[i];
            workingQueue.offer(new Server(targetServer, availableTime));
            answer[targetServer]++;
            maxRequests = Math.max(maxRequests, answer[targetServer]);
        }

        List<Integer> maxServer = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (answer[i] == maxRequests) {
                maxServer.add(i);
            }
        }
        return maxServer;
    }

    private static class Server {
        int index;
        long availableTime;

        public Server(int index, long availableTime) {
            this.index = index;
            this.availableTime = availableTime;
        }
    }
}
