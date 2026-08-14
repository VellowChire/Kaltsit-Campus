package com.alibaba.android.initscheduler;

import android.text.TextUtils;
import com.alibaba.android.common.ILogger;
import com.alibaba.android.common.IThreadPool;
import com.alibaba.android.common.ServiceProxyFactory;
import com.alibaba.android.common.util.Util;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class InitFlow implements IInitJob {
    public Map<Integer, JobList> jobListMap;
    public ILogger logger;
    public String name;
    public String processName;
    public Map<String, InitStatus> statusMap;
    public int timeout;

    public boolean canHandleAction(String str) {
        return true;
    }

    public InitFlow() {
        this.name = "Main Flow";
        this.timeout = 2000;
        init();
    }

    public InitFlow(String str) {
        this.timeout = 2000;
        this.name = str;
        init();
    }

    public void init() {
        this.statusMap = new HashMap();
        this.jobListMap = new TreeMap();
        this.processName = Util.getProcessName(ServiceProxyFactory.getProxy("proxy_init_scheduler").getApplicationContext());
        this.logger = (ILogger) ServiceProxyFactory.getProxy("proxy_init_scheduler").getService("common_logger");
    }

    public void setTimeout(int i) {
        this.timeout = i;
    }

    public InitStatus getStatus(String str) {
        InitStatus initStatus;
        return (TextUtils.isEmpty(str) || (initStatus = this.statusMap.get(str)) == null) ? InitStatus.UNSTART : initStatus;
    }

    public void addInitJob(int i, String str, IInitJob iInitJob, IProcessSelector iProcessSelector, boolean z, long j) {
        if (iInitJob == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "Job" + iInitJob.toString();
        }
        String str2 = str;
        JobList jobList = this.jobListMap.get(Integer.valueOf(i));
        if (jobList == null) {
            jobList = new JobList(i, this.processName);
            this.jobListMap.put(Integer.valueOf(i), jobList);
        }
        jobList.addInitJob(new WrappedInitJob(str2, iInitJob, iProcessSelector, z, j));
    }

    @Override // com.alibaba.android.initscheduler.IInitJob
    public synchronized void execute(String str) {
        InitStatus status = getStatus(str);
        if (status != InitStatus.UNSTART) {
            this.logger.logd("INIT_SCHEDULER", "Cannot execute init process for action: " + str + ", current status: " + status.toString());
            return;
        }
        if (canHandleAction(str)) {
            this.statusMap.put(str, InitStatus.INITING);
            executeFlow(str);
            this.statusMap.put(str, InitStatus.INITED);
        } else {
            this.statusMap.put(str, InitStatus.NONE);
        }
    }

    public void executeFlow(final String str) {
        this.logger.logd("INIT_SCHEDULER", this.processName + "---Start init flow: " + this.name);
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            ((IThreadPool) ServiceProxyFactory.getProxy("proxy_init_scheduler").getService("common_thread_pool")).submit(new Callable<Boolean>() { // from class: com.alibaba.android.initscheduler.InitFlow.1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public Boolean call() throws Exception {
                    Iterator<Integer> it = InitFlow.this.jobListMap.keySet().iterator();
                    while (it.hasNext()) {
                        JobList jobList = InitFlow.this.jobListMap.get(it.next());
                        if (jobList != null) {
                            jobList.startWork(str);
                        }
                    }
                    return Boolean.TRUE;
                }
            }, 0).get(this.timeout, TimeUnit.MILLISECONDS);
        } catch (Exception unused) {
            this.logger.logd("INIT_SCHEDULER", "Warning: Timeout when executing flow: " + this.name + "!!!!!");
        }
        this.logger.logd("INIT_SCHEDULER", this.processName + "---Finish init flow: " + this.name + ", time cost(ms): " + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
