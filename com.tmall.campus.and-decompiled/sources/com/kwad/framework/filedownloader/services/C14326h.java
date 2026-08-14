package com.kwad.framework.filedownloader.services;

import android.util.SparseArray;
import com.kwad.framework.filedownloader.download.DownloadLaunchRunnable;
import com.kwad.framework.filedownloader.p1068f.C14290b;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14293e;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.services.h */
/* JADX INFO: loaded from: classes5.dex */
final class C14326h {
    private ThreadPoolExecutor aDi;
    private int aDk;
    private SparseArray<DownloadLaunchRunnable> aDh = new SparseArray<>();
    private final String aDj = "Network";
    private int aDl = 0;

    public C14326h(int i) {
        this.aDi = C14290b.m65866w(i, "Network");
        this.aDk = i;
    }

    /* JADX INFO: renamed from: cP */
    public final synchronized boolean m66066cP(int i) {
        if (m66063Ds() > 0) {
            C14292d.m65881d(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.", new Object[0]);
            return false;
        }
        int iM65885dd = C14293e.m65885dd(i);
        if (C14292d.aDr) {
            C14292d.m65880c(this, "change the max network thread count, from %d to %d", Integer.valueOf(this.aDk), Integer.valueOf(iM65885dd));
        }
        List<Runnable> listShutdownNow = this.aDi.shutdownNow();
        this.aDi = C14290b.m65866w(iM65885dd, "Network");
        if (listShutdownNow.size() > 0) {
            C14292d.m65881d(this, "recreate the network thread pool and discard %d tasks", Integer.valueOf(listShutdownNow.size()));
        }
        this.aDk = iM65885dd;
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m66065a(DownloadLaunchRunnable downloadLaunchRunnable) {
        downloadLaunchRunnable.m65764Ck();
        synchronized (this) {
            this.aDh.put(downloadLaunchRunnable.getId(), downloadLaunchRunnable);
        }
        this.aDi.execute(downloadLaunchRunnable);
        int i = this.aDl;
        if (i >= 600) {
            m66062Dr();
            this.aDl = 0;
        } else {
            this.aDl = i + 1;
        }
    }

    public final void cancel(int i) {
        m66062Dr();
        synchronized (this) {
            try {
                DownloadLaunchRunnable downloadLaunchRunnable = this.aDh.get(i);
                if (downloadLaunchRunnable != null) {
                    downloadLaunchRunnable.pause();
                    boolean zRemove = this.aDi.remove(downloadLaunchRunnable);
                    if (C14292d.aDr) {
                        C14292d.m65880c(this, "successful cancel %d %B", Integer.valueOf(i), Boolean.valueOf(zRemove));
                    }
                }
                this.aDh.remove(i);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Dr */
    private synchronized void m66062Dr() {
        try {
            SparseArray<DownloadLaunchRunnable> sparseArray = new SparseArray<>();
            int size = this.aDh.size();
            for (int i = 0; i < size; i++) {
                int iKeyAt = this.aDh.keyAt(i);
                DownloadLaunchRunnable downloadLaunchRunnable = this.aDh.get(iKeyAt);
                if (downloadLaunchRunnable.isAlive()) {
                    sparseArray.put(iKeyAt, downloadLaunchRunnable);
                }
            }
            this.aDh = sparseArray;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: dc */
    public final boolean m66067dc(int i) {
        DownloadLaunchRunnable downloadLaunchRunnable = this.aDh.get(i);
        return downloadLaunchRunnable != null && downloadLaunchRunnable.isAlive();
    }

    /* JADX INFO: renamed from: p */
    public final int m66068p(String str, int i) {
        if (str == null) {
            return 0;
        }
        int size = this.aDh.size();
        for (int i2 = 0; i2 < size; i2++) {
            DownloadLaunchRunnable downloadLaunchRunnableValueAt = this.aDh.valueAt(i2);
            if (downloadLaunchRunnableValueAt != null && downloadLaunchRunnableValueAt.isAlive() && downloadLaunchRunnableValueAt.getId() != i && str.equals(downloadLaunchRunnableValueAt.m65766Cp())) {
                return downloadLaunchRunnableValueAt.getId();
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: Ds */
    public final synchronized int m66063Ds() {
        m66062Dr();
        return this.aDh.size();
    }

    /* JADX INFO: renamed from: Dt */
    public final synchronized List<Integer> m66064Dt() {
        ArrayList arrayList;
        m66062Dr();
        arrayList = new ArrayList();
        for (int i = 0; i < this.aDh.size(); i++) {
            SparseArray<DownloadLaunchRunnable> sparseArray = this.aDh;
            arrayList.add(Integer.valueOf(sparseArray.get(sparseArray.keyAt(i)).getId()));
        }
        return arrayList;
    }
}
