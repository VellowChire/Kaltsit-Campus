package com.taobao.android.tbexecutor.threadpool;

import com.taobao.android.tbexecutor.config.ExecutorConfig;
import com.taobao.android.tbexecutor.utils.ExecutorUtils;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TBScheduledThreadPoolExecutor extends ScheduledThreadPoolExecutor {
    private final int fake;
    private final String name;

    public TBScheduledThreadPoolExecutor(int i) {
        super(i);
        if (ExecutorConfig.FAKE == 2) {
            String strThreadDefaultKey = ExecutorUtils.threadDefaultKey();
            this.name = strThreadDefaultKey;
            this.fake = ExecutorUtils.isFake(strThreadDefaultKey);
            init();
            return;
        }
        this.fake = 1;
        this.name = "";
    }

    public TBScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory) {
        super(i, threadFactory);
        if (ExecutorConfig.FAKE == 2) {
            String strThreadKeyByFactory = ExecutorUtils.threadKeyByFactory(threadFactory);
            this.name = strThreadKeyByFactory;
            this.fake = ExecutorUtils.isFake(strThreadKeyByFactory);
            init();
            return;
        }
        this.fake = 1;
        this.name = "";
    }

    public TBScheduledThreadPoolExecutor(int i, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, rejectedExecutionHandler);
        if (ExecutorConfig.FAKE == 2) {
            String strThreadDefaultKey = ExecutorUtils.threadDefaultKey();
            this.name = strThreadDefaultKey;
            this.fake = ExecutorUtils.isFake(strThreadDefaultKey);
            init();
            return;
        }
        this.fake = 1;
        this.name = "";
    }

    public TBScheduledThreadPoolExecutor(int i, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler) {
        super(i, threadFactory, rejectedExecutionHandler);
        if (ExecutorConfig.FAKE == 2) {
            String strThreadKeyByFactory = ExecutorUtils.threadKeyByFactory(threadFactory);
            this.name = strThreadKeyByFactory;
            this.fake = ExecutorUtils.isFake(strThreadKeyByFactory);
            init();
            return;
        }
        this.fake = 1;
        this.name = "";
    }

    private void init() {
        if (this.fake == 2) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long keepAliveTime = getKeepAliveTime(timeUnit);
            if (keepAliveTime == 0 || keepAliveTime > ExecutorConfig.KEEP_ALIVE_TIME_MILLS) {
                setKeepAliveTime(ExecutorConfig.KEEP_ALIVE_TIME_MILLS, timeUnit);
            }
            allowCoreThreadTimeOut(true);
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public void setKeepAliveTime(long j, TimeUnit timeUnit) {
        if (this.fake == 2) {
            long millis = timeUnit.toMillis(j);
            long j2 = ExecutorConfig.KEEP_ALIVE_TIME_MILLS;
            if (millis > j2) {
                timeUnit = TimeUnit.MILLISECONDS;
                j = j2;
            }
        }
        super.setKeepAliveTime(j, timeUnit);
    }
}
