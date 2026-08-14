package com.byazt.p340e;

import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p356et.C7701t;
import com.byazt.p356et.C7702vf;
import com.byazt.p356et.C7703w;
import com.byazt.p356et.C7704y;
import com.byazt.p384gb.HandlerC7960y;
import com.byazt.p384gb.RunnableC7957t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p453j.C8487a;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.C9021w;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p532mx.InterfaceC9011jq;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p535n.IDownloadListener;
import com.byazt.p535n.InterfaceC9061n;
import com.byazt.p535n.InterfaceC9074ww;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p645s.DownloadTask;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p782y.C10873vf;
import com.byazt.p803z.DownloadStatus;
import com.byazt.p803z.EnqueueType;
import com.byazt.p803z.EnumC11043mj;
import com.byazt.p803z.EnumC11045vf;
import com.byazt.p803z.EnumC11046w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;

/* JADX INFO: renamed from: com.byazt.e.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, 16})
public abstract class AbstractC7608vf implements HandlerC7960y.vf {

    /* JADX INFO: renamed from: a */
    public final SparseArray<DownloadTask> f32415a = new SparseArray<>();

    /* JADX INFO: renamed from: t */
    public final SparseArray<DownloadTask> f32421t = new SparseArray<>();

    /* JADX INFO: renamed from: dt */
    public final SparseArray<DownloadTask> f32416dt = new SparseArray<>();

    /* JADX INFO: renamed from: i */
    public final SparseArray<DownloadTask> f32419i = new SparseArray<>();

    /* JADX INFO: renamed from: w */
    public final SparseArray<DownloadTask> f32423w = new SparseArray<>();

    /* JADX INFO: renamed from: mj */
    public final SparseArray<SparseArray<DownloadTask>> f32420mj = new SparseArray<>();

    /* JADX INFO: renamed from: y */
    public final C7704y<Integer, DownloadTask> f32424y = new C7704y<>();

    /* JADX INFO: renamed from: g */
    public final SparseArray<Long> f32418g = new SparseArray<>();

    /* JADX INFO: renamed from: fo */
    public final LinkedBlockingDeque<DownloadTask> f32417fo = new LinkedBlockingDeque<>();

    /* JADX INFO: renamed from: vf */
    public final HandlerC7960y f32422vf = new HandlerC7960y(Looper.getMainLooper(), this);

    /* JADX INFO: renamed from: z */
    public final InterfaceC9007fo f32425z = C9018t.m42251pw();

    /* JADX INFO: renamed from: a */
    public abstract void mo32737a(int i);

    /* JADX INFO: renamed from: t */
    public abstract RunnableC7957t mo32738t(int i);

    /* JADX INFO: renamed from: vf */
    public abstract List<Integer> mo32739vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo32740vf(int i, long j);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32741vf(int i, DownloadTask downloadTask);

    /* JADX INFO: renamed from: vf */
    public abstract void mo32742vf(RunnableC7957t runnableC7957t);

    /* JADX INFO: renamed from: vf */
    public abstract boolean mo32743vf(int i);

    /* JADX INFO: renamed from: a */
    private void m32911a(DownloadTask downloadTask) {
        int hashCodeForSameTask = downloadTask.getHashCodeForSameTask();
        if (hashCodeForSameTask == 0 && downloadTask.isAutoSetHashCodeForSameTask()) {
            hashCodeForSameTask = downloadTask.autoCalAndGetHashCodeForSameTask();
        }
        if (hashCodeForSameTask == 0) {
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.f32420mj.get(downloadTask.getDownloadId());
        if (sparseArray == null) {
            sparseArray = new SparseArray<>();
            this.f32420mj.put(downloadTask.getDownloadId(), sparseArray);
        }
        C8763vf.m40734a("AbsDownloadEngine", "tryCacheSameTaskWithListenerHashCode id:" + downloadTask.getDownloadId() + " listener hasCode:" + hashCodeForSameTask);
        sparseArray.put(hashCodeForSameTask, downloadTask);
    }

    /* JADX INFO: renamed from: vf */
    private void m32923vf(DownloadTask downloadTask, boolean z) {
        DownloadInfo downloadInfo;
        int status;
        DownloadInfo downloadInfo2;
        DownloadTask downloadTaskRemove;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        if (downloadInfo.isEntityInvalid()) {
            C10873vf.m53040vf(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is Invalid, url is " + downloadInfo.getUrl() + " name is " + downloadInfo.getName() + " savePath is " + downloadInfo.getSavePath()), downloadInfo.getStatus());
            return;
        }
        boolean z2 = false;
        if (C8187vf.m37102vf(downloadInfo.getId()).m37116vf("no_net_opt", 0) == 1 && !C7703w.m33510t(C9018t.m42238k()) && !downloadInfo.isFirstDownload()) {
            new C9021w(downloadTask, this.f32422vf).m42333vf(new BaseException(1049, "network_not_available"));
            return;
        }
        int id = downloadInfo.getId();
        if (z) {
            m32922vf(downloadInfo);
        }
        if (this.f32416dt.get(id) != null) {
            this.f32416dt.remove(id);
        }
        if (this.f32421t.get(id) != null) {
            this.f32421t.remove(id);
        }
        if (this.f32419i.get(id) != null) {
            this.f32419i.remove(id);
        }
        if (this.f32423w.get(id) != null) {
            this.f32423w.remove(id);
        }
        if (mo32743vf(id) && !downloadInfo.canReStartAsyncTask()) {
            C8763vf.m40734a("AbsDownloadEngine", "another task with same id is downloading when tryDownload");
            downloadTask.addListenerToDownloadingSameTask();
            C10873vf.m53040vf(downloadTask.getMonitorDepend(), downloadInfo, new BaseException(1003, "downloadInfo is isDownloading and addListenerToSameTask is false"), downloadInfo.getStatus());
            return;
        }
        C8763vf.m40734a("AbsDownloadEngine", "no downloading task :".concat(String.valueOf(id)));
        if (downloadInfo.canReStartAsyncTask()) {
            downloadInfo.setAsyncHandleStatus(EnumC11045vf.ASYNC_HANDLE_RESTART);
        }
        if (C7702vf.m33461vf(32768) && (downloadTaskRemove = this.f32424y.remove(Integer.valueOf(id))) != null) {
            downloadTask.copyListenerFromPendingTask(downloadTaskRemove);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        DownloadTask downloadTask2 = this.f32415a.get(id);
        if (downloadTask2 == null || (downloadInfo2 = downloadTask2.getDownloadInfo()) == null) {
            status = 0;
        } else {
            status = downloadInfo2.getStatus();
            if (DownloadStatus.isDownloading(status)) {
                z2 = true;
            }
        }
        C8763vf.m40734a("AbsDownloadEngine", "can add listener " + z2 + " , oldTaskStatus is :" + status);
        if (z2) {
            downloadTask.addListenerToDownloadingSameTask();
            return;
        }
        m32911a(downloadTask);
        this.f32415a.put(id, downloadTask);
        this.f32418g.put(id, Long.valueOf(jUptimeMillis));
        mo32741vf(id, downloadTask);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32944vf(DownloadTask downloadTask) {
        if (downloadTask == null) {
            return;
        }
        DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
        if (downloadInfo == null) {
            return;
        }
        downloadInfo.setDownloadFromReserveWifi(false);
        if (downloadInfo.getEnqueueType() != EnqueueType.ENQUEUE_NONE) {
            m32917t(downloadTask);
        } else {
            m32923vf(downloadTask, true);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m32917t(DownloadTask downloadTask) {
        DownloadInfo downloadInfo;
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return;
        }
        try {
            if (this.f32417fo.isEmpty()) {
                m32923vf(downloadTask, true);
                this.f32417fo.put(downloadTask);
                return;
            }
            if (downloadInfo.getEnqueueType() == EnqueueType.ENQUEUE_TAIL) {
                if (this.f32417fo.getFirst().getDownloadId() == downloadTask.getDownloadId() && mo32743vf(downloadTask.getDownloadId())) {
                    return;
                }
                Iterator<DownloadTask> it = this.f32417fo.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DownloadTask next = it.next();
                    if (next != null && next.getDownloadId() == downloadTask.getDownloadId()) {
                        it.remove();
                        break;
                    }
                }
                this.f32417fo.put(downloadTask);
                new C9021w(downloadTask, this.f32422vf).m42331vf();
                return;
            }
            DownloadTask first = this.f32417fo.getFirst();
            if (first.getDownloadId() == downloadTask.getDownloadId() && mo32743vf(downloadTask.getDownloadId())) {
                return;
            }
            m32934i(first.getDownloadId());
            m32923vf(downloadTask, true);
            if (first.getDownloadId() != downloadTask.getDownloadId()) {
                this.f32417fo.putFirst(downloadTask);
            }
        } catch (InterruptedException unused) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public synchronized DownloadInfo m32930dt(int i) {
        DownloadInfo downloadInfoMo32683a;
        DownloadTask downloadTask;
        downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a == null && (downloadTask = this.f32415a.get(i)) != null) {
            downloadInfoMo32683a = downloadTask.getDownloadInfo();
        }
        return downloadInfoMo32683a;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized List<DownloadInfo> m32939vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<DownloadInfo> listMo32712vf = this.f32425z.mo32712vf(str);
        if (listMo32712vf != null && !listMo32712vf.isEmpty()) {
            return listMo32712vf;
        }
        ArrayList arrayList = new ArrayList();
        int size = this.f32415a.size();
        for (int i = 0; i < size; i++) {
            DownloadTask downloadTaskValueAt = this.f32415a.valueAt(i);
            if (downloadTaskValueAt != null && downloadTaskValueAt.getDownloadInfo() != null && str.equals(downloadTaskValueAt.getDownloadInfo().getUrl())) {
                arrayList.add(downloadTaskValueAt.getDownloadInfo());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public synchronized boolean m32934i(int i) {
        C8763vf.m40734a("AbsDownloadEngine", "pause id=".concat(String.valueOf(i)));
        DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a != null && downloadInfoMo32683a.getStatus() == 11) {
            return false;
        }
        synchronized (this.f32415a) {
            mo32737a(i);
        }
        if (downloadInfoMo32683a == null) {
            DownloadTask downloadTask = this.f32415a.get(i);
            if (downloadTask != null) {
                new C9021w(downloadTask, this.f32422vf).m42327dt();
                return true;
            }
        } else {
            m32922vf(downloadInfoMo32683a);
            if (downloadInfoMo32683a.getStatus() == 1) {
                DownloadTask downloadTask2 = this.f32415a.get(i);
                if (downloadTask2 != null) {
                    new C9021w(downloadTask2, this.f32422vf).m42327dt();
                    return true;
                }
            } else if (DownloadStatus.isDownloading(downloadInfoMo32683a.getStatus())) {
                downloadInfoMo32683a.setStatus(-2);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized boolean m32946vf(int i, boolean z) {
        try {
            DownloadTask downloadTaskM32915lg = this.f32415a.get(i);
            if (downloadTaskM32915lg == null && C7702vf.m33461vf(65536)) {
                downloadTaskM32915lg = m32915lg(i);
            }
            if (downloadTaskM32915lg != null) {
                if (!C8187vf.m37102vf(i).m37111a("fix_on_cancel_call_twice", true)) {
                    new C9021w(downloadTaskM32915lg, this.f32422vf).m42330t();
                }
                final DownloadInfo downloadInfo = downloadTaskM32915lg.getDownloadInfo();
                final SparseArray<IDownloadListener> downloadListeners = downloadTaskM32915lg.getDownloadListeners(EnumC11046w.MAIN);
                final SparseArray<IDownloadListener> downloadListeners2 = downloadTaskM32915lg.getDownloadListeners(EnumC11046w.NOTIFICATION);
                this.f32422vf.post(new Runnable() { // from class: com.byazt.e.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SparseArray sparseArray;
                        SparseArray sparseArray2 = downloadListeners;
                        if (sparseArray2 != null) {
                            synchronized (sparseArray2) {
                                for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                    try {
                                        IDownloadListener iDownloadListener = (IDownloadListener) downloadListeners.get(downloadListeners.keyAt(i2));
                                        if (iDownloadListener != null) {
                                            iDownloadListener.onCanceled(downloadInfo);
                                        }
                                    } finally {
                                    }
                                }
                            }
                        }
                        DownloadInfo downloadInfo2 = downloadInfo;
                        if (downloadInfo2 == null || !downloadInfo2.canShowNotification() || (sparseArray = downloadListeners2) == null) {
                            return;
                        }
                        synchronized (sparseArray) {
                            for (int i3 = 0; i3 < downloadListeners2.size(); i3++) {
                                try {
                                    IDownloadListener iDownloadListener2 = (IDownloadListener) downloadListeners2.get(downloadListeners2.keyAt(i3));
                                    if (iDownloadListener2 != null) {
                                        iDownloadListener2.onCanceled(downloadInfo);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                });
            }
            DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
            if (C7702vf.m33461vf(65536)) {
                if (downloadInfoMo32683a != null) {
                    downloadInfoMo32683a.setStatus(-4);
                }
            } else if (downloadInfoMo32683a != null && DownloadStatus.isDownloading(downloadInfoMo32683a.getStatus())) {
                downloadInfoMo32683a.setStatus(-4);
            }
            m32928a(i, z);
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    public synchronized boolean m32947w(int i) {
        try {
            DownloadTask downloadTask = this.f32415a.get(i);
            if (downloadTask != null) {
                DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
                if (downloadInfo != null) {
                    downloadInfo.setDownloadFromReserveWifi(false);
                }
                m32944vf(downloadTask);
            } else {
                m32937mj(i);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* JADX INFO: renamed from: mj */
    public synchronized boolean m32937mj(int i) {
        try {
            DownloadTask downloadTask = this.f32416dt.get(i);
            if (downloadTask == null) {
                downloadTask = this.f32419i.get(i);
            }
            if (downloadTask == null) {
                return false;
            }
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            if (downloadInfo != null) {
                downloadInfo.setDownloadFromReserveWifi(false);
            }
            m32944vf(downloadTask);
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32922vf(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            try {
                if (downloadInfo.getStatus() != 7 && downloadInfo.getRetryDelayStatus() == EnumC11043mj.DELAY_RETRY_NONE) {
                    return;
                }
                downloadInfo.setStatus(5);
                downloadInfo.setRetryDelayStatus(EnumC11043mj.DELAY_RETRY_NONE);
                C8763vf.m40734a("AbsDownloadEngine", "cancelAlarm");
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32943vf(int i, InterfaceC9074ww interfaceC9074ww) {
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null) {
            downloadTask.setNotificationEventListener(interfaceC9074ww);
        }
    }

    /* JADX INFO: renamed from: y */
    public synchronized InterfaceC9061n m32948y(int i) {
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationClickCallback();
        }
        DownloadTask downloadTask2 = this.f32421t.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationClickCallback();
        }
        DownloadTask downloadTask3 = this.f32416dt.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationClickCallback();
        }
        DownloadTask downloadTask4 = this.f32419i.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationClickCallback();
        }
        DownloadTask downloadTask5 = this.f32423w.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationClickCallback();
    }

    /* JADX INFO: renamed from: g */
    public synchronized InterfaceC9074ww m32932g(int i) {
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null) {
            return downloadTask.getNotificationEventListener();
        }
        DownloadTask downloadTask2 = this.f32421t.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getNotificationEventListener();
        }
        DownloadTask downloadTask3 = this.f32416dt.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getNotificationEventListener();
        }
        DownloadTask downloadTask4 = this.f32419i.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getNotificationEventListener();
        }
        DownloadTask downloadTask5 = this.f32423w.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getNotificationEventListener();
    }

    /* JADX INFO: renamed from: fo */
    public synchronized IDownloadFileUriProvider m32931fo(int i) {
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null) {
            return downloadTask.getFileUriProvider();
        }
        DownloadTask downloadTask2 = this.f32421t.get(i);
        if (downloadTask2 != null) {
            return downloadTask2.getFileUriProvider();
        }
        DownloadTask downloadTask3 = this.f32416dt.get(i);
        if (downloadTask3 != null) {
            return downloadTask3.getFileUriProvider();
        }
        DownloadTask downloadTask4 = this.f32419i.get(i);
        if (downloadTask4 != null) {
            return downloadTask4.getFileUriProvider();
        }
        DownloadTask downloadTask5 = this.f32423w.get(i);
        if (downloadTask5 == null) {
            return null;
        }
        return downloadTask5.getFileUriProvider();
    }

    /* JADX INFO: renamed from: z */
    public synchronized boolean m32949z(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.f32419i.get(i);
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            if (downloadInfo.canStartRetryDelayTask()) {
                m32923vf(downloadTask, false);
            }
            return true;
        }
        DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a != null && downloadInfoMo32683a.canStartRetryDelayTask()) {
            m32923vf(new DownloadTask(downloadInfoMo32683a), false);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public synchronized boolean m32936l(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.f32423w.get(i);
        if (downloadTask == null || (downloadInfo = downloadTask.getDownloadInfo()) == null) {
            return false;
        }
        if (downloadInfo.canReStartAsyncTask()) {
            m32944vf(downloadTask);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32945vf(List<String> list) {
        DownloadInfo downloadInfo;
        try {
            try {
                boolean zM33475a = C7702vf.m33461vf(1048576) ? C7703w.m33475a(C9018t.m42238k()) : true;
                for (int i = 0; i < this.f32416dt.size(); i++) {
                    DownloadTask downloadTask = this.f32416dt.get(this.f32416dt.keyAt(i));
                    if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && (!downloadInfo.isOnlyWifi() || zM33475a)) {
                        downloadInfo.setAutoResumed(true);
                        downloadInfo.setShowNotificationForNetworkResumed(true);
                        m32944vf(downloadTask);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m32929a(List<String> list) {
        DownloadInfo downloadInfo;
        try {
            if (C7703w.m33475a(C9018t.m42238k())) {
                for (int i = 0; i < this.f32415a.size(); i++) {
                    DownloadTask downloadTask = this.f32415a.get(this.f32415a.keyAt(i));
                    if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null && downloadInfo.getMimeType() != null && list.contains(downloadInfo.getMimeType()) && m32912a(downloadInfo)) {
                        downloadInfo.setAutoResumed(true);
                        downloadInfo.setShowNotificationForNetworkResumed(true);
                        m32944vf(downloadTask);
                        downloadInfo.setDownloadFromReserveWifi(true);
                        InterfaceC9011jq reserveWifiStatusListener = Downloader.getInstance(C9018t.m42238k()).getReserveWifiStatusListener();
                        if (reserveWifiStatusListener != null) {
                            reserveWifiStatusListener.mo30717vf(downloadInfo, 5, 2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m32912a(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.statusInPause()) {
            return downloadInfo.isPauseReserveOnWifi();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m32925a() {
        List<Integer> listMo32739vf = mo32739vf();
        if (listMo32739vf == null) {
            return;
        }
        Iterator<Integer> it = listMo32739vf.iterator();
        while (it.hasNext()) {
            m32934i(it.next().intValue());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32928a(final int i, final boolean z) {
        DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a != null) {
            m32922vf(downloadInfoMo32683a);
        }
        this.f32422vf.post(new Runnable() { // from class: com.byazt.e.vf.2
            @Override // java.lang.Runnable
            public void run() {
                C8487a.m38822vf().m38832w(i);
            }
        });
        C9018t.m42291vf(new Runnable() { // from class: com.byazt.e.vf.3
            @Override // java.lang.Runnable
            public void run() {
                DownloadTask downloadTaskM32915lg;
                if (AbstractC7608vf.this.mo32738t(i) == null && (downloadTaskM32915lg = AbstractC7608vf.this.m32915lg(i)) != null) {
                    DownloadInfo downloadInfo = downloadTaskM32915lg.getDownloadInfo();
                    SparseArray<IDownloadListener> downloadListeners = downloadTaskM32915lg.getDownloadListeners(EnumC11046w.SUB);
                    if (downloadListeners != null) {
                        synchronized (downloadListeners) {
                            for (int i2 = 0; i2 < downloadListeners.size(); i2++) {
                                try {
                                    IDownloadListener iDownloadListener = downloadListeners.get(downloadListeners.keyAt(i2));
                                    if (iDownloadListener != null) {
                                        iDownloadListener.onCanceled(downloadInfo);
                                    }
                                } finally {
                                }
                            }
                        }
                    }
                }
                AbstractC7608vf.this.m32913dt(i, z);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public synchronized void m32913dt(int i, boolean z) {
        C8763vf.m40734a("AbsDownloadEngine", "clearDownloadDataInSubThread::id=" + i + " deleteTargetFile=" + z);
        try {
            DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
            if (downloadInfoMo32683a != null) {
                if (z) {
                    C7703w.m33539vf(downloadInfoMo32683a);
                } else {
                    C7703w.m33506t(downloadInfoMo32683a.getTempPath(), downloadInfoMo32683a.getTempName());
                }
                downloadInfoMo32683a.erase();
            }
            try {
                this.f32425z.mo32721w(i);
            } catch (SQLiteException e) {
                C8826qa.m41139vf(e);
            }
            m32940vf(i, 0, -4);
            if (this.f32416dt.get(i) != null) {
                this.f32416dt.remove(i);
            }
            if (this.f32421t.get(i) != null) {
                this.f32421t.remove(i);
            }
            this.f32424y.remove(Integer.valueOf(i));
            C8187vf.m37099a(i);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m32938t(final int i, final boolean z) {
        DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a != null) {
            m32922vf(downloadInfoMo32683a);
        }
        this.f32422vf.post(new Runnable() { // from class: com.byazt.e.vf.4
            @Override // java.lang.Runnable
            public void run() {
                C8487a.m38822vf().m38832w(i);
            }
        });
        C9018t.m42291vf(new Runnable() { // from class: com.byazt.e.vf.5
            @Override // java.lang.Runnable
            public void run() {
                AbstractC7608vf.this.mo32738t(i);
                AbstractC7608vf.this.m32914i(i, z);
            }
        }, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m32914i(int i, boolean z) {
        try {
            DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
            if (downloadInfoMo32683a != null) {
                C7703w.m33542vf(downloadInfoMo32683a, z);
                downloadInfoMo32683a.erase();
            }
            try {
                this.f32425z.mo32692dt(i);
                this.f32425z.mo32719vf(downloadInfoMo32683a);
            } catch (SQLiteException e) {
                C8826qa.m41139vf(e);
            }
            if (this.f32416dt.get(i) != null) {
                this.f32416dt.remove(i);
            }
            if (this.f32421t.get(i) != null) {
                this.f32421t.remove(i);
            }
            this.f32424y.remove(Integer.valueOf(i));
            C8187vf.m37099a(i);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: ju */
    public synchronized void m32935ju(int i) {
        DownloadInfo downloadInfo;
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null && (downloadInfo = downloadTask.getDownloadInfo()) != null) {
            downloadInfo.setForceIgnoreRecommendSize(true);
            m32944vf(downloadTask);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0011, code lost:
    
        if (r1.f32416dt.get(r2) != null) goto L11;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean m32933h(int i) {
        if (i != 0) {
            if (this.f32415a.get(i) == null) {
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32941vf(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        try {
            DownloadTask downloadTaskM32915lg = m32915lg(i);
            if (downloadTaskM32915lg == null) {
                downloadTaskM32915lg = this.f32424y.get(Integer.valueOf(i));
            }
            if (downloadTaskM32915lg != null) {
                downloadTaskM32915lg.removeDownloadListener(i2, iDownloadListener, enumC11046w, z);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m32926a(int i, int i2, IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z) {
        m32942vf(i, i2, iDownloadListener, enumC11046w, z, true);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32942vf(int i, int i2, final IDownloadListener iDownloadListener, EnumC11046w enumC11046w, boolean z, boolean z2) {
        DownloadInfo downloadInfoMo32683a;
        try {
            DownloadTask downloadTaskM32915lg = m32915lg(i);
            if (downloadTaskM32915lg != null) {
                downloadTaskM32915lg.addDownloadListener(i2, iDownloadListener, enumC11046w, z);
                final DownloadInfo downloadInfo = downloadTaskM32915lg.getDownloadInfo();
                if (z2 && downloadInfo != null && !mo32743vf(i) && (enumC11046w == EnumC11046w.MAIN || enumC11046w == EnumC11046w.NOTIFICATION)) {
                    if (enumC11046w != EnumC11046w.NOTIFICATION || downloadInfo.canShowNotification()) {
                        this.f32422vf.post(new Runnable() { // from class: com.byazt.e.vf.6
                            @Override // java.lang.Runnable
                            public void run() {
                                if (iDownloadListener != null) {
                                    if (downloadInfo.getStatus() == -3) {
                                        iDownloadListener.onSuccessed(downloadInfo);
                                    } else if (downloadInfo.getStatus() == -1) {
                                        iDownloadListener.onFailed(downloadInfo, new BaseException(1000, "try add listener for failed task"));
                                    }
                                }
                            }
                        });
                    }
                }
                return;
            }
            if (C7702vf.m33461vf(32768) && (downloadInfoMo32683a = this.f32425z.mo32683a(i)) != null && downloadInfoMo32683a.getStatus() != -3) {
                DownloadTask downloadTask = this.f32424y.get(Integer.valueOf(i));
                if (downloadTask == null) {
                    downloadTask = new DownloadTask(downloadInfoMo32683a);
                    this.f32424y.put(Integer.valueOf(i), downloadTask);
                }
                downloadTask.addDownloadListener(i2, iDownloadListener, enumC11046w, z);
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public DownloadTask m32915lg(int i) {
        DownloadTask downloadTask = this.f32415a.get(i);
        if (downloadTask != null) {
            return downloadTask;
        }
        DownloadTask downloadTask2 = this.f32416dt.get(i);
        if (downloadTask2 != null) {
            return downloadTask2;
        }
        DownloadTask downloadTask3 = this.f32421t.get(i);
        if (downloadTask3 != null) {
            return downloadTask3;
        }
        DownloadTask downloadTask4 = this.f32419i.get(i);
        return downloadTask4 == null ? this.f32423w.get(i) : downloadTask4;
    }

    /* JADX INFO: renamed from: a */
    public List<DownloadInfo> m32924a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Iterator<Integer> it = mo32739vf().iterator();
        ArrayList arrayList = new ArrayList();
        while (it.hasNext()) {
            DownloadInfo downloadInfoM32930dt = m32930dt(it.next().intValue());
            if (downloadInfoM32930dt != null && str.equals(downloadInfoM32930dt.getMimeType())) {
                arrayList.add(downloadInfoM32930dt);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private void m32920vf(int i, BaseException baseException, DownloadTask downloadTask) {
        if (downloadTask != null) {
            DownloadInfo downloadInfo = downloadTask.getDownloadInfo();
            SparseArray<IDownloadListener> downloadListeners = downloadTask.getDownloadListeners(EnumC11046w.MAIN);
            SparseArray<IDownloadListener> downloadListeners2 = downloadTask.getDownloadListeners(EnumC11046w.NOTIFICATION);
            boolean z = downloadTask.canShowNotification() || downloadInfo.isAutoInstallWithoutNotification();
            C7701t.m33460vf(i, downloadListeners, true, downloadInfo, baseException);
            C7701t.m33460vf(i, downloadListeners2, z, downloadInfo, baseException);
        }
    }

    /* JADX INFO: renamed from: qa */
    private void m32916qa(int i) {
        DownloadTask first;
        if (this.f32417fo.isEmpty()) {
            return;
        }
        DownloadTask first2 = this.f32417fo.getFirst();
        if (first2 != null && first2.getDownloadId() == i) {
            this.f32417fo.poll();
        }
        if (this.f32417fo.isEmpty() || (first = this.f32417fo.getFirst()) == null) {
            return;
        }
        m32923vf(first, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m32919vf(int i, int i2) {
        C8763vf.m40734a("AbsDownloadEngine", "removeTask id: " + i + " listener hasCode: " + i2);
        if (i2 == 0) {
            this.f32415a.remove(i);
            this.f32420mj.remove(i);
            return;
        }
        SparseArray<DownloadTask> sparseArray = this.f32420mj.get(i);
        if (sparseArray != null) {
            sparseArray.remove(i2);
            C8763vf.m40734a("AbsDownloadEngine", "after downloadTaskWithListenerMap removeTask taskArray.size: " + sparseArray.size());
            if (sparseArray.size() == 0) {
                this.f32415a.remove(i);
                this.f32420mj.remove(i);
                return;
            }
            return;
        }
        this.f32415a.remove(i);
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m32940vf(int i, int i2, int i3) {
        try {
            if (i3 != -7) {
                if (i3 == -6) {
                    this.f32421t.put(i, this.f32415a.get(i));
                    m32919vf(i, i2);
                    return;
                }
                if (i3 == -4) {
                    m32919vf(i, i2);
                } else if (i3 == -3) {
                    this.f32421t.put(i, this.f32415a.get(i));
                    m32919vf(i, i2);
                } else if (i3 != -1) {
                    if (i3 != 7) {
                        if (i3 == 8) {
                            DownloadTask downloadTask = this.f32415a.get(i);
                            if (downloadTask != null && this.f32423w.get(i) == null) {
                                this.f32423w.put(i, downloadTask);
                            }
                        }
                        return;
                    }
                    DownloadTask downloadTask2 = this.f32415a.get(i);
                    if (downloadTask2 != null) {
                        if (this.f32419i.get(i) == null) {
                            this.f32419i.put(i, downloadTask2);
                        }
                        m32919vf(i, i2);
                    }
                    m32916qa(i);
                    return;
                }
                m32916qa(i);
                return;
            }
            DownloadTask downloadTask3 = this.f32415a.get(i);
            if (downloadTask3 != null) {
                if (this.f32416dt.get(i) == null) {
                    this.f32416dt.put(i, downloadTask3);
                }
                m32919vf(i, i2);
            }
            m32916qa(i);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p384gb.HandlerC7960y.vf
    /* JADX INFO: renamed from: vf */
    public void mo32724vf(Message message) {
        int i = message.arg1;
        int i2 = message.arg2;
        C8763vf.m40734a("AbsDownloadEngine", "handleMsg id: " + i + " listener hasCode: " + i2);
        Object obj = message.obj;
        DownloadTask downloadTask = null;
        BaseException baseException = obj instanceof Exception ? (BaseException) obj : null;
        synchronized (this) {
            try {
                if (i2 == 0) {
                    downloadTask = this.f32415a.get(i);
                } else {
                    SparseArray<DownloadTask> sparseArray = this.f32420mj.get(i);
                    if (sparseArray != null) {
                        downloadTask = sparseArray.get(i2);
                    }
                }
                if (downloadTask == null) {
                    return;
                }
                m32920vf(message.what, baseException, downloadTask);
                m32940vf(i, i2, message.what);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m32927a(int i, long j) {
        DownloadInfo downloadInfoMo32683a = this.f32425z.mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setThrottleNetSpeed(j);
        }
        mo32740vf(i, j);
    }
}
