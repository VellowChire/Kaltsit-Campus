package com.alibaba.analytics.core.sync;

import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.TaskExecutor;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class UploadQueueMgr implements Runnable {
    public boolean isRunning = false;
    public static BlockingQueue<String> queueCache = new LinkedBlockingQueue();
    public static UploadQueueMgr mUploadQueueMgr = new UploadQueueMgr();

    public static UploadQueueMgr getInstance() {
        return mUploadQueueMgr;
    }

    public synchronized void start() {
        if (!this.isRunning) {
            this.isRunning = true;
            TaskExecutor.getInstance().schedule(null, getInstance(), 0L);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.isRunning) {
            try {
                String strTake = queueCache.take();
                Logger.m1865d("", "take queueCache size", Integer.valueOf(queueCache.size()));
                if ("i".equals(strTake)) {
                    UploadLogFromDB.getInstance().upload();
                } else if (C13009t.f54750k.equals(strTake)) {
                    UploadLogFromCache.getInstance().upload();
                }
            } catch (Throwable th) {
                Logger.m1865d("", th);
            }
        }
    }

    public void add(String str) {
        if (!queueCache.contains(str)) {
            try {
                queueCache.put(str);
                Logger.m1865d("", "queueCache put", str, "queueCache size", Integer.valueOf(queueCache.size()));
                return;
            } catch (Exception e) {
                Logger.m1865d("", e);
                return;
            }
        }
        Logger.m1865d("", "queueCache contains", str);
    }
}
