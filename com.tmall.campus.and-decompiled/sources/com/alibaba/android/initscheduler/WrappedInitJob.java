package com.alibaba.android.initscheduler;

/* JADX INFO: loaded from: classes2.dex */
public class WrappedInitJob {
    public long delay;
    public boolean isKeyJob;
    public IInitJob job;
    public String name;
    public IProcessSelector selector;

    public String getName() {
        return this.name;
    }

    public boolean isKeyJob() {
        return this.isKeyJob;
    }

    public long getDelay() {
        return this.delay;
    }

    public boolean isSelectedProcess(String str) {
        IProcessSelector iProcessSelector = this.selector;
        if (iProcessSelector != null) {
            return iProcessSelector.isSelectedProcess(str);
        }
        return true;
    }

    public WrappedInitJob(String str, IInitJob iInitJob, IProcessSelector iProcessSelector, boolean z, long j) {
        this.name = str;
        this.job = iInitJob;
        this.selector = iProcessSelector;
        this.isKeyJob = z;
        this.delay = j;
    }

    public void execute(String str) {
        this.job.execute(str);
    }
}
