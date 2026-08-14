package com.alibaba.android.initscheduler;

import com.alibaba.android.common.ILogger;
import com.alibaba.android.common.IThreadPool;
import com.alibaba.android.common.ServiceProxyFactory;
import java.util.Iterator;
import java.util.Vector;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class JobList {
    public int level;
    public String processName;
    public long timeout = 1000;
    public Vector<WrappedInitJob> jobList = new Vector<>();
    public ILogger logger = (ILogger) ServiceProxyFactory.getProxy("proxy_init_scheduler").getService("common_logger");

    public JobList(int i, String str) {
        this.processName = str;
        this.level = i;
    }

    public void addInitJob(WrappedInitJob wrappedInitJob) {
        this.jobList.add(wrappedInitJob);
    }

    public void startWork(String str) {
        this.logger.logd("INIT_SCHEDULER", this.processName + "---Start job list: " + this.level);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Vector vector = new Vector();
        IThreadPool iThreadPool = (IThreadPool) ServiceProxyFactory.getProxy("proxy_init_scheduler").getService("common_thread_pool");
        for (WrappedInitJob wrappedInitJob : this.jobList) {
            if (wrappedInitJob.isSelectedProcess(this.processName)) {
                if (wrappedInitJob.isKeyJob()) {
                    vector.add(wrappedInitJob);
                } else {
                    iThreadPool.submit(new ParallelTask(wrappedInitJob, str), 0);
                }
            }
        }
        if (vector.size() > 0) {
            CountDownLatch countDownLatch = new CountDownLatch(vector.size());
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                iThreadPool.submit(new ParallelTask((WrappedInitJob) it.next(), countDownLatch, str), 0);
            }
            try {
                countDownLatch.await(this.timeout, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                this.logger.logd("INIT_SCHEDULER", "Warning: Timeout when executing job list: " + this.level + "!!!!!");
            }
        }
        this.logger.logd("INIT_SCHEDULER", this.processName + "---Finish job list: " + this.level + ", time cost(ms): " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public class ParallelTask implements Runnable {
        public String action;
        public CountDownLatch counter;
        public WrappedInitJob job;

        public ParallelTask(WrappedInitJob wrappedInitJob, String str) {
            this.job = wrappedInitJob;
            this.action = str;
        }

        public ParallelTask(WrappedInitJob wrappedInitJob, CountDownLatch countDownLatch, String str) {
            this.job = wrappedInitJob;
            this.counter = countDownLatch;
            this.action = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.job.getDelay() > 0) {
                JobList.this.logger.logd("INIT_SCHEDULER", JobList.this.processName + "---Job list " + JobList.this.level + ", job :" + this.job.getName() + " sleep " + this.job.getDelay() + "ms before executing.");
                try {
                    Thread.sleep(this.job.getDelay());
                } catch (InterruptedException unused) {
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            ILogger iLogger = JobList.this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append(JobList.this.processName);
            sb.append("---");
            sb.append("Job list ");
            sb.append(JobList.this.level);
            sb.append(", start ");
            sb.append(this.counter != null ? "blocking" : "");
            sb.append(" job :");
            sb.append(this.job.getName());
            iLogger.logd("INIT_SCHEDULER", sb.toString());
            this.job.execute(this.action);
            CountDownLatch countDownLatch = this.counter;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
            ILogger iLogger2 = JobList.this.logger;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(JobList.this.processName);
            sb2.append("---");
            sb2.append("Job list ");
            sb2.append(JobList.this.level);
            sb2.append(", finish ");
            sb2.append(this.counter != null ? "blocking" : "");
            sb2.append(" job :");
            sb2.append(this.job.getName());
            sb2.append(", time cost(ms): ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            iLogger2.logd("INIT_SCHEDULER", sb2.toString());
        }
    }
}
