package anet.channel.thread;

import androidx.annotation.NonNull;
import anet.channel.AwcnConfig;
import anet.channel.status.NetworkFullLowLatency;
import anet.channel.util.ALog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.virtual_thread.face.ThreadNameFactory;
import com.taobao.android.virtual_thread.face.VExecutors;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class ThreadPoolExecutorFactory {
    public static ThreadPoolExecutor backupExecutor = null;
    public static int backupExecutorCount = 32;
    public static ThreadPoolExecutor callbackExecutor = null;
    public static ThreadPoolExecutor cookieMonitorExecutor = null;
    public static ThreadPoolExecutor detectExecutor = null;
    public static ThreadPoolExecutor downloaderExecutor = null;
    public static ThreadPoolExecutor highExecutor = null;
    public static int highExecutorCount = 2;
    public static ThreadPoolExecutor horseRaceExecutor;
    public static ThreadPoolExecutor lowExecutor;
    public static ThreadPoolExecutor midExecutor;
    public static ThreadPoolExecutor priorityRequestExecutor;
    public static ThreadPoolExecutor requestMonitorExecutor;
    public static ScheduledThreadPoolExecutor scheduledExecutor;

    public static class Priority {
        public static int HIGH = 0;
        public static int LOW = 9;
        public static int NORMAL = 1;
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        midExecutor = new PriorityExecutor(16, 16, 60L, timeUnit, new PriorityBlockingQueue(), new Factory("AWCN Worker(M)"));
        priorityRequestExecutor = new PriorityExecutor(1, 1, 3L, timeUnit, new PriorityBlockingQueue(), new Factory("AWCN Worker(QoS)"));
        if (!AwcnConfig.isUseVirtualThread()) {
            threadInit();
        } else {
            try {
                scheduledExecutor = (ScheduledThreadPoolExecutor) VExecutors.newScheduledThreadPool(1, setThreadNameFactory("AWCN Scheduler"));
                lowExecutor = newFixedThreadPool(2, 60L, setThreadNameFactory("AWCN Worker(L)"));
                detectExecutor = newFixedThreadPool(1, 30L, setThreadNameFactory("AWCN Detector"));
                horseRaceExecutor = newFixedThreadPool(1, 30L, setThreadNameFactory("AWCN HR"));
                cookieMonitorExecutor = newFixedThreadPool(1, 30L, setThreadNameFactory("AWCN Cookie"));
                requestMonitorExecutor = newFixedThreadPool(1, 30L, setThreadNameFactory("AWCN Monitor"));
                callbackExecutor = newFixedThreadPool(1, 60L, setThreadNameFactory("AWCN Callback"));
                downloaderExecutor = newFixedThreadPool(1, 5L, setThreadNameFactory("AWCN Worker(ZstdDict)"));
            } catch (Exception e) {
                ALog.m356e("awcn.ThreadPoolExecutorFactory", "VExecutors thread created fail!  error=" + e.toString(), null, new Object[0]);
                threadInit();
            }
        }
        midExecutor.allowCoreThreadTimeOut(true);
        lowExecutor.allowCoreThreadTimeOut(true);
        detectExecutor.allowCoreThreadTimeOut(true);
        horseRaceExecutor.allowCoreThreadTimeOut(true);
        cookieMonitorExecutor.allowCoreThreadTimeOut(true);
        requestMonitorExecutor.allowCoreThreadTimeOut(true);
        callbackExecutor.allowCoreThreadTimeOut(true);
        priorityRequestExecutor.allowCoreThreadTimeOut(true);
        downloaderExecutor.allowCoreThreadTimeOut(true);
    }

    public static void threadInit() {
        scheduledExecutor = new ScheduledThreadPoolExecutor(1, new Factory("AWCN Scheduler"));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        lowExecutor = new ThreadPoolExecutor(2, 2, 60L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Worker(L)"));
        detectExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Detector"));
        horseRaceExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN HR"));
        cookieMonitorExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Cookie"));
        requestMonitorExecutor = new ThreadPoolExecutor(1, 1, 30L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Monitor"));
        callbackExecutor = new ThreadPoolExecutor(1, 1, 60L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Callback"));
        downloaderExecutor = new ThreadPoolExecutor(1, 1, 5L, timeUnit, new LinkedBlockingDeque(), new Factory("AWCN Worker(ZstdDict)"));
    }

    public static void initScheduledPingExecutor() {
        if (!AwcnConfig.isUseVirtualThread()) {
            NetworkFullLowLatency.scheduledPingExecutor = new ScheduledThreadPoolExecutor(1, new Factory("AWCN Ping"));
        } else {
            NetworkFullLowLatency.scheduledPingExecutor = (ScheduledThreadPoolExecutor) VExecutors.newScheduledThreadPool(1, setThreadNameFactory("AWCN Ping"));
        }
        NetworkFullLowLatency.scheduledPingExecutor.allowCoreThreadTimeOut(true);
    }

    public static class Factory implements ThreadFactory {
        public String name;
        public AtomicInteger seq = new AtomicInteger(0);

        public Factory(String str) {
            this.name = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, this.name + this.seq.incrementAndGet());
            ALog.m357i("awcn.ThreadPoolExecutorFactory", "thread created!", null, "name", thread.getName());
            thread.setPriority(5);
            return thread;
        }
    }

    public static Future<?> submitScheduledTask(Runnable runnable) {
        return scheduledExecutor.submit(runnable);
    }

    public static Future<?> submitScheduledTask(Runnable runnable, long j, TimeUnit timeUnit) {
        return scheduledExecutor.schedule(runnable, j, timeUnit);
    }

    public static void removeScheduleTask(Runnable runnable) {
        scheduledExecutor.remove(runnable);
    }

    public static Future<?> submitPriorityTaskEx(Runnable runnable, int i) {
        return priorityRequestExecutor.submit(new ComparableTask(runnable, i));
    }

    public static Future<?> submitDownloaderExecutorTask(Runnable runnable) {
        return downloaderExecutor.submit(runnable);
    }

    public static Future<?> submitPriorityTask(Runnable runnable, int i) {
        if (ALog.isPrintLog(1)) {
            ALog.m354d("awcn.ThreadPoolExecutorFactory", "submit priority task", null, RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(i));
        }
        if (i < Priority.HIGH || i > Priority.LOW) {
            i = Priority.LOW;
        }
        if (i == Priority.HIGH) {
            initHighExecutor();
            return highExecutor.submit(runnable);
        }
        if (i == Priority.LOW) {
            return lowExecutor.submit(runnable);
        }
        return midExecutor.submit(new ComparableTask(runnable, i));
    }

    public static synchronized void initHighExecutor() {
        try {
            if (highExecutor != null) {
                return;
            }
            highExecutorCount = AwcnConfig.getWaitThreadCount();
            if (!AwcnConfig.isUseVirtualThread()) {
                int i = highExecutorCount;
                highExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Factory("AWCN Worker(H)"));
            } else {
                highExecutor = newFixedThreadPool(highExecutorCount, 60L, setThreadNameFactory("AWCN Worker(H)"));
            }
            highExecutor.allowCoreThreadTimeOut(true);
            ALog.m356e("awcn.ThreadPoolExecutorFactory", "initHighExecutor!!", null, "highExecutorCount", Integer.valueOf(highExecutorCount));
        } finally {
        }
    }

    public static synchronized void initBackupExecutor() {
        try {
            if (backupExecutor != null) {
                return;
            }
            backupExecutorCount = AwcnConfig.getWaitThreadCount() < 32 ? 32 - AwcnConfig.getWaitThreadCount() : 32;
            if (!AwcnConfig.isUseVirtualThread()) {
                int i = backupExecutorCount;
                backupExecutor = new ThreadPoolExecutor(i, i, 60L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new Factory("AWCN Worker(Backup)"));
            } else {
                int i2 = backupExecutorCount;
                backupExecutor = newFixedThreadPool(i2, i2, setThreadNameFactory("AWCN Worker(Backup)"));
            }
            backupExecutor.allowCoreThreadTimeOut(true);
            ALog.m356e("awcn.ThreadPoolExecutorFactory", "initBackupExecutor!!", null, "backupExecutor", backupExecutor);
        } finally {
        }
    }

    public static Future<?> submitBackupTask(Runnable runnable) {
        initBackupExecutor();
        return backupExecutor.submit(runnable);
    }

    public static Future<?> submitDetectTask(Runnable runnable) {
        return detectExecutor.submit(runnable);
    }

    public static Future<?> submitHRTask(Runnable runnable) {
        return horseRaceExecutor.submit(runnable);
    }

    public static Future<?> submitCookieMonitor(Runnable runnable) {
        return cookieMonitorExecutor.submit(runnable);
    }

    public static Future<?> submitRequestMonitorTask(Runnable runnable) {
        return requestMonitorExecutor.submit(runnable);
    }

    public static class ComparableTask implements Runnable, Comparable<ComparableTask> {
        public long createTime;
        public int priority;
        public Runnable rawTask;

        public ComparableTask(Runnable runnable, int i) {
            this.rawTask = null;
            this.priority = 0;
            this.createTime = System.currentTimeMillis();
            this.rawTask = runnable;
            this.priority = i;
            this.createTime = System.currentTimeMillis();
        }

        @Override // java.lang.Comparable
        public int compareTo(ComparableTask comparableTask) {
            int i = this.priority;
            int i2 = comparableTask.priority;
            return i != i2 ? i - i2 : (int) (this.createTime - comparableTask.createTime);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.rawTask.run();
        }
    }

    public static synchronized void setNormalExecutorPoolSize(int i) {
        if (i < 6) {
            i = 6;
        }
        midExecutor.setCorePoolSize(i);
        midExecutor.setMaximumPoolSize(i);
    }

    public static Future<?> submitSessionCallbackTask(Runnable runnable) {
        return callbackExecutor.submit(runnable);
    }

    public static ThreadPoolExecutor newFixedThreadPool(int i, long j, @NonNull ThreadNameFactory threadNameFactory) {
        return (ThreadPoolExecutor) VExecutors.getThreadPoolFactory().createExecutorService(i, i, j, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadNameFactory, new ThreadPoolExecutor.AbortPolicy());
    }

    public static ScheduledThreadPoolExecutor newScheduledThreadPool(int i, @NonNull String str) {
        return (ScheduledThreadPoolExecutor) VExecutors.newScheduledThreadPool(i, setThreadNameFactory(str));
    }

    public static ThreadNameFactory setThreadNameFactory(final String str) {
        return new ThreadNameFactory() { // from class: anet.channel.thread.ThreadPoolExecutorFactory.1
            @Override // com.taobao.android.virtual_thread.face.ThreadNameFactory
            @NonNull
            public String newThreadName() {
                return str;
            }
        };
    }
}
