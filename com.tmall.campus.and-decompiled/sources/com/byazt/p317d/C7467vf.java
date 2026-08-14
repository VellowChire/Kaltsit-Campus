package com.byazt.p317d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.C7956mj;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.d.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LLASH_FAST_OPEN, 16})
public class C7467vf {

    /* JADX INFO: renamed from: mj */
    public static volatile C7467vf f31579mj;

    /* JADX INFO: renamed from: a */
    public volatile long f31580a;

    /* JADX INFO: renamed from: dt */
    public volatile C7956mj f31581dt;

    /* JADX INFO: renamed from: vf */
    public volatile long f31584vf;

    /* JADX INFO: renamed from: t */
    public long f31583t = 1000;

    /* JADX INFO: renamed from: i */
    public final SparseArray<Notification> f31582i = new SparseArray<>(2);

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f31585w = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static C7467vf m31853vf() {
        if (f31579mj == null) {
            synchronized (C7467vf.class) {
                try {
                    if (f31579mj == null) {
                        f31579mj = new C7467vf();
                    }
                } finally {
                }
            }
        }
        return f31579mj;
    }

    /* JADX INFO: renamed from: a */
    public void m31858a() {
        if (this.f31585w.compareAndSet(false, true)) {
            this.f31581dt = new C7956mj("DownloaderNotifyThread");
            this.f31581dt.m35429vf();
            long jM37117vf = C8187vf.m37100t().m37117vf("notification_time_window", 1000L);
            this.f31583t = jM37117vf;
            if (jM37117vf < 0 || jM37117vf > 1200) {
                this.f31583t = 1000L;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m31859vf(final Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        m31858a();
        if (this.f31581dt == null) {
            return;
        }
        this.f31581dt.m35430vf(new Runnable() { // from class: com.byazt.d.vf.1
            @Override // java.lang.Runnable
            public void run() {
                C7467vf.this.m31852a(intent);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m31852a(Intent intent) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        DownloadInfo downloadInfo;
        Context contextM42238k = C9018t.m42238k();
        if (contextM42238k == null) {
            return;
        }
        String action = intent.getAction();
        NotificationManager notificationManager = (NotificationManager) contextM42238k.getSystemService(RemoteMessageConst.NOTIFICATION);
        int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY".equals(action)) {
            Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
            int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
            if (intExtra == 0 || notification == null || notificationManager == null) {
                return;
            }
            if (intExtra2 != 4) {
                if (intExtra2 == -2 || intExtra2 == -3) {
                    m31855vf(notificationManager, intExtra, notification);
                    return;
                } else {
                    m31855vf(notificationManager, intExtra, notification);
                    return;
                }
            }
            if (Downloader.getInstance(C9018t.m42238k()).isDownloading(intExtra) && (downloadInfo = Downloader.getInstance(C9018t.m42238k()).getDownloadInfo(intExtra)) != null && downloadInfo.canNotifyProgress() && System.currentTimeMillis() - this.f31580a > this.f31583t) {
                m31851a(notificationManager, intExtra, notification);
                downloadInfo.setLastNotifyProgressTime();
                return;
            }
            return;
        }
        if ("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL".equals(action)) {
            if (intExtra != 0) {
                m31850a(notificationManager, intExtra);
                return;
            }
            return;
        }
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            try {
                if (C7703w.m33552vf(contextM42238k, C12995g.f54641b) && (connectivityManager = (ConnectivityManager) contextM42238k.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                    ArrayList arrayList = new ArrayList();
                    if (!TextUtils.isEmpty(C11042i.f50596vf)) {
                        arrayList.add(C11042i.f50596vf);
                    }
                    arrayList.add("mime_type_plg");
                    Downloader.getInstance(contextM42238k).restartAllFailedDownloadTasks(arrayList);
                    Downloader.getInstance(contextM42238k).restartAllPauseReserveOnWifiDownloadTasks(arrayList);
                    return;
                }
                return;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                return;
            }
        }
        if ("android.intent.action.MEDIA_UNMOUNTED".equals(action) || "android.intent.action.MEDIA_REMOVED".equals(action) || "android.intent.action.MEDIA_BAD_REMOVAL".equals(action) || "android.intent.action.MEDIA_EJECT".equals(action)) {
            try {
                Downloader.getInstance(C9018t.m42238k()).pauseAll();
            } catch (Exception e2) {
                C8826qa.m41139vf(e2);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m31855vf(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.f31582i) {
            try {
                int iIndexOfKey = this.f31582i.indexOfKey(i);
                if (iIndexOfKey >= 0 && iIndexOfKey < this.f31582i.size()) {
                    this.f31582i.setValueAt(iIndexOfKey, notification);
                    return;
                }
                long jCurrentTimeMillis = this.f31583t - (System.currentTimeMillis() - this.f31584vf);
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = 0;
                }
                if (jCurrentTimeMillis > 20000) {
                    jCurrentTimeMillis = 20000;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() + jCurrentTimeMillis;
                this.f31580a = jCurrentTimeMillis2;
                this.f31584vf = jCurrentTimeMillis2;
                if (jCurrentTimeMillis <= 0) {
                    m31851a(notificationManager, i, notification);
                } else if (this.f31581dt != null) {
                    synchronized (this.f31582i) {
                        this.f31582i.put(i, notification);
                    }
                    this.f31581dt.m35431vf(new Runnable() { // from class: com.byazt.d.vf.2
                        @Override // java.lang.Runnable
                        public void run() {
                            C7467vf.this.m31854vf(notificationManager, i);
                        }
                    }, jCurrentTimeMillis);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m31854vf(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.f31582i) {
            notification = this.f31582i.get(i);
            this.f31582i.remove(i);
        }
        if (notification != null) {
            m31851a(notificationManager, i, notification);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31851a(NotificationManager notificationManager, int i, Notification notification) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (this.f31584vf < jCurrentTimeMillis) {
                this.f31584vf = jCurrentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m31850a(NotificationManager notificationManager, int i) {
        try {
            notificationManager.cancel(i);
        } catch (Throwable unused) {
        }
    }
}
