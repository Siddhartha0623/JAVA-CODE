import java.util.*;
import java.util.concurrent.*;

class Job {
    String jobId;
    int executionTime;
    List<String> dependencies;

    volatile boolean isCompleted = false;

    public Job(String jobId, int executionTime, List<String> dependencies) {
        this.jobId = jobId;
        this.executionTime = executionTime;
        this.dependencies = dependencies;
    }
}

class JobScheduler {
    private Map<String, Job> jobMap = new ConcurrentHashMap<>();
    private ExecutorService executor = Executors.newFixedThreadPool(5);

    public void addJob(Job job) {
        jobMap.put(job.jobId, job);
        tryExecute(job);
    }

    private void tryExecute(Job job) {
        executor.submit(() -> {
            try {
                // Wait until dependencies complete
                for (String dep : job.dependencies) {
                    while (!jobMap.get(dep).isCompleted) {
                        Thread.sleep(50);
                    }
                }

                long start = System.currentTimeMillis();
                System.out.println("Job " + job.jobId + " started at " + start);

                Thread.sleep(job.executionTime);

                job.isCompleted = true;
                long end = System.currentTimeMillis();

                System.out.println("Job " + job.jobId + " finished at " + end);

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public void shutdown() {
        executor.shutdown();
    }
}

public class sss{
    public static void main(String[] args) {
        JobScheduler scheduler = new JobScheduler();

        scheduler.addJob(new Job("A", 1000, Arrays.asList()));
        scheduler.addJob(new Job("B", 2000, Arrays.asList("A")));
        scheduler.addJob(new Job("C", 1500, Arrays.asList("A")));
        scheduler.addJob(new Job("D", 1000, Arrays.asList("B", "C")));

        scheduler.shutdown();
    }
}