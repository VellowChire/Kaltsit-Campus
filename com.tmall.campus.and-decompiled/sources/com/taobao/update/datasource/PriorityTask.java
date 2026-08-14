package com.taobao.update.datasource;

import com.taobao.update.types.PatchType;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes7.dex */
public class PriorityTask implements Comparable<PriorityTask>, Task {
    public boolean background;
    public String from;
    public final PatchThreadFactory patchThreadFactory;
    public PatchType patchType;
    public PatchRunnable runnable;

    public PatchType getPatchType() {
        return this.patchType;
    }

    public boolean isBackground() {
        return this.background;
    }

    public String from() {
        return this.from;
    }

    public PatchRunnable getRunnable() {
        return this.runnable;
    }

    public PriorityTask(PatchType patchType, PatchRunnable patchRunnable, String str, boolean z) {
        this.runnable = patchRunnable;
        this.patchType = patchType;
        this.from = str;
        this.background = z;
        this.patchThreadFactory = new PatchThreadFactory(patchType);
    }

    public void syncRun() {
        Thread threadNewThread = this.patchThreadFactory.newThread(this.runnable);
        threadNewThread.start();
        try {
            threadNewThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void asyncRun() {
        this.patchThreadFactory.newThread(this.runnable).start();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PriorityTask) && this.patchType == ((PriorityTask) obj).patchType;
    }

    public int hashCode() {
        PatchType patchType = this.patchType;
        if (patchType != null) {
            return patchType.hashCode();
        }
        return 0;
    }

    @Override // java.lang.Comparable
    public int compareTo(PriorityTask priorityTask) {
        return this.patchType.getPriority() - priorityTask.patchType.getPriority();
    }

    public static class PatchThreadFactory implements ThreadFactory {
        public AtomicInteger atomicInteger = new AtomicInteger();
        public PatchType patchType;

        public PatchThreadFactory(PatchType patchType) {
            this.patchType = patchType;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, this.patchType.getKey() + "-thread-" + this.atomicInteger.incrementAndGet());
        }
    }
}
