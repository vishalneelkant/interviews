package org.vishal.interview.natwest;

import java.util.ArrayList;
import java.util.List;

public class Interview {
    public static void main(String[] args) {
        /*
            Text file - log.txt
            Count no of characters
         */

        /*
        started jobA instance123
        started jobB instance234
        ended jobA instance123 200ms
        started jobA instance348
        ended jobA instance348 300ms
        ended jobB instance234 250ms
        started jobC instance111
        ended jobC 150ms

        distinct k jobs which took highest time to complete
        if k = 2 -
        return jobA instance348 300ms
        return jobB instance234 250ms

         */

    }

     record Job(String name, String instance, int time) {
        Job(String name, String instance, int time) {
            this.name = name;
            this.instance = instance;
            this.time = time;
        }


    }

    private static List<Job> jobProcessor(List<String> jobs, int k) {
        List<Job> jobList = new ArrayList<>();
        for(String job : jobs) {
            if(job.startsWith("started")) {
                continue;
            }
            String[] jobDetailsArr = job.split(" ");
            int timeTaken = Integer.parseInt(jobDetailsArr[3].substring(0, jobDetailsArr[3].indexOf('m')));
            Job jobObj = new Job(jobDetailsArr[1], jobDetailsArr[2], timeTaken);
            jobList.add(jobObj);
        }

        return jobList;

    }
}
