package com.byazt.p532mx;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.SparseArray;
import com.byazt.p340e.AbstractC7608vf;
import com.byazt.p356et.C7702vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mx.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 16})
public abstract class AbstractC9020vf implements InterfaceC9014lg {

    /* JADX INFO: renamed from: i */
    public static final String f40114i = "vf";

    /* JADX INFO: renamed from: t */
    public volatile boolean f40118t;

    /* JADX INFO: renamed from: w */
    public WeakReference<Service> f40120w;

    /* JADX INFO: renamed from: vf */
    public final SparseArray<List<DownloadTask>> f40119vf = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public volatile boolean f40115a = false;

    /* JADX INFO: renamed from: dt */
    public volatile boolean f40116dt = false;

    /* JADX INFO: renamed from: mj */
    public Handler f40117mj = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: y */
    public Runnable f40121y = new Runnable() { // from class: com.byazt.mx.vf.1
        @Override // java.lang.Runnable
        public void run() {
            if (C8763vf.m40744vf()) {
                C8763vf.m40734a(AbstractC9020vf.f40114i, "tryDownload: 2 try");
            }
            if (AbstractC9020vf.this.f40115a) {
                return;
            }
            if (C8763vf.m40744vf()) {
                C8763vf.m40734a(AbstractC9020vf.f40114i, "tryDownload: 2 error");
            }
            AbstractC9020vf.this.startService(C9018t.m42238k(), null);
        }
    };

    public void startService(Context context, ServiceConnection serviceConnection) {
    }

    public void stopService(Context context, ServiceConnection serviceConnection) {
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: t */
    public void mo32951t() {
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: t */
    public void mo32730t(DownloadTask downloadTask) {
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32952vf(Intent intent, int i, int i2) {
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32733vf(InterfaceC9009h interfaceC9009h) {
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo42199vf(WeakReference weakReference) {
        this.f40120w = weakReference;
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public boolean mo42201vf() {
        return this.f40115a;
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: a */
    public boolean mo42196a() {
        C8763vf.m40739t(f40114i, "isServiceForeground = " + this.f40118t);
        return this.f40118t;
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public IBinder mo32731vf(Intent intent) {
        C8763vf.m40734a(f40114i, "onBind Abs");
        return new Binder();
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo42198vf(int i, Notification notification) {
        WeakReference<Service> weakReference = this.f40120w;
        if (weakReference != null && weakReference.get() != null) {
            C8763vf.m40739t(f40114i, "startForeground  id = " + i + ", service = " + this.f40120w.get() + ",  isServiceAlive = " + this.f40115a);
            try {
                this.f40120w.get().startForeground(i, notification);
                this.f40118t = true;
                return;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        C8763vf.m40736dt(f40114i, "startForeground: downloadService is null, do nothing!");
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo42200vf(boolean z) {
        WeakReference<Service> weakReference = this.f40120w;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        C8763vf.m40739t(f40114i, "stopForeground  service = " + this.f40120w.get() + ",  isServiceAlive = " + this.f40115a);
        try {
            this.f40118t = false;
            this.f40120w.get().stopForeground(z);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: dt */
    public void mo42197dt() {
        this.f40115a = false;
    }

    /* JADX INFO: renamed from: vf */
    public void m42309vf(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        int downloadId = downloadTask.getDownloadId();
        synchronized (this.f40119vf) {
            try {
                String str = f40114i;
                C8763vf.m40734a(str, "pendDownloadTask pendingTasks.size:" + this.f40119vf.size() + " downloadId:" + downloadId);
                List<DownloadTask> arrayList = this.f40119vf.get(downloadId);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    this.f40119vf.put(downloadId, arrayList);
                }
                C8763vf.m40734a(str, "before pendDownloadTask taskArray.size:" + arrayList.size());
                arrayList.add(downloadTask);
                C8763vf.m40734a(str, "after pendDownloadTask pendingTasks.size:" + this.f40119vf.size());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: a */
    public void mo32729a(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        if (!this.f40115a) {
            if (C8763vf.m40744vf()) {
                C8763vf.m40734a(f40114i, "tryDownload but service is not alive");
            }
            if (C7702vf.m33461vf(262144)) {
                m42309vf(downloadTask);
                if (!this.f40116dt) {
                    if (C8763vf.m40744vf()) {
                        C8763vf.m40734a(f40114i, "tryDownload: 1");
                    }
                    startService(C9018t.m42238k(), null);
                    this.f40116dt = true;
                    return;
                }
                this.f40117mj.removeCallbacks(this.f40121y);
                this.f40117mj.postDelayed(this.f40121y, 10L);
                return;
            }
            m42309vf(downloadTask);
            startService(C9018t.m42238k(), null);
            return;
        }
        String str = f40114i;
        C8763vf.m40734a(str, "tryDownload when isServiceAlive");
        m42308i();
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            C8763vf.m40734a(str, "tryDownload current task: " + downloadTask.getDownloadId());
            abstractC7608vfM42230gn.m32944vf(downloadTask);
        }
    }

    /* JADX INFO: renamed from: i */
    public void m42308i() {
        SparseArray<List<DownloadTask>> sparseArrayClone;
        synchronized (this.f40119vf) {
            C8763vf.m40734a(f40114i, "resumePendingTask pendingTasks.size:" + this.f40119vf.size());
            sparseArrayClone = this.f40119vf.clone();
            this.f40119vf.clear();
        }
        AbstractC7608vf abstractC7608vfM42230gn = C9018t.m42230gn();
        if (abstractC7608vfM42230gn != null) {
            for (int i = 0; i < sparseArrayClone.size(); i++) {
                List<DownloadTask> list = sparseArrayClone.get(sparseArrayClone.keyAt(i));
                if (list != null) {
                    for (DownloadTask downloadTask : list) {
                        C8763vf.m40734a(f40114i, "resumePendingTask key:" + downloadTask.getDownloadId());
                        abstractC7608vfM42230gn.m32944vf(downloadTask);
                    }
                }
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    /* JADX INFO: renamed from: vf */
    public void mo32732vf(int i) {
        C8763vf.m40740vf(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9014lg
    public void startService() {
        if (this.f40115a) {
            return;
        }
        if (C8763vf.m40744vf()) {
            C8763vf.m40734a(f40114i, "startService");
        }
        startService(C9018t.m42238k(), null);
    }
}
