package com.byazt.p453j;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p356et.C7703w;
import com.byazt.p384gb.C7956mj;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9006dt;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9012ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p803z.C11042i;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.kuaishou.weapon.p887p0.C12995g;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 401, 948})
public class DownloadNotificationService extends Service {

    /* JADX INFO: renamed from: a */
    public static int f37358a = -1;

    /* JADX INFO: renamed from: dt */
    public static boolean f37359dt = true;

    /* JADX INFO: renamed from: g */
    public static long f37360g = 900;

    /* JADX INFO: renamed from: i */
    public static boolean f37361i = false;

    /* JADX INFO: renamed from: mj */
    public static volatile long f37362mj = 0;

    /* JADX INFO: renamed from: t */
    public static int f37363t = -1;

    /* JADX INFO: renamed from: vf */
    public static final String f37364vf = "DownloadNotificationService";

    /* JADX INFO: renamed from: w */
    public static volatile long f37365w;

    /* JADX INFO: renamed from: y */
    public static boolean f37366y;

    /* JADX INFO: renamed from: fo */
    public C7956mj f37367fo;

    /* JADX INFO: renamed from: z */
    public final SparseArray<Notification> f37368z = new SparseArray<>(2);

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        m38810dt();
        C9018t.m42271vf(this);
        C8187vf c8187vfM37100t = C8187vf.m37100t();
        int iM37116vf = c8187vfM37100t.m37116vf("download_service_foreground", 0);
        if ((iM37116vf == 1 || iM37116vf == 3) && f37358a == -1) {
            f37358a = 0;
        }
        if ((iM37116vf == 2 || iM37116vf == 3) && f37363t == -1) {
            f37363t = 0;
        }
        f37361i = c8187vfM37100t.m37111a("non_going_notification_foreground", false);
        f37366y = c8187vfM37100t.m37111a("notify_too_fast", false);
        long jM37117vf = c8187vfM37100t.m37117vf("notification_time_window", 900L);
        f37360g = jM37117vf;
        if (jM37117vf < 0 || jM37117vf > 1200) {
            f37360g = 900L;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m38810dt() {
        if (this.f37367fo == null) {
            C7956mj c7956mj = new C7956mj("DownloaderNotifyThread");
            this.f37367fo = c7956mj;
            c7956mj.m35429vf();
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        C7956mj c7956mj = this.f37367fo;
        if (c7956mj != null) {
            try {
                c7956mj.m35428a();
            } catch (Throwable unused) {
            }
            this.f37367fo = null;
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        m38815vf(intent);
        return 2;
    }

    /* JADX INFO: renamed from: vf */
    private void m38815vf(final Intent intent) {
        C7956mj c7956mj;
        if (intent == null) {
            return;
        }
        final String action = intent.getAction();
        if (TextUtils.isEmpty(action) || (c7956mj = this.f37367fo) == null) {
            return;
        }
        c7956mj.m35430vf(new Runnable() { // from class: com.byazt.j.DownloadNotificationService.1
            @Override // java.lang.Runnable
            public void run() {
                ConnectivityManager connectivityManager;
                NetworkInfo activeNetworkInfo;
                final NotificationManager notificationManager = (NotificationManager) DownloadNotificationService.this.getSystemService(RemoteMessageConst.NOTIFICATION);
                final int intExtra = intent.getIntExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", 0);
                if (action.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY")) {
                    final Notification notification = (Notification) intent.getParcelableExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA");
                    int intExtra2 = intent.getIntExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", 0);
                    if (intExtra == 0 || notification == null || notificationManager == null) {
                        return;
                    }
                    if (intExtra2 != 4) {
                        if (intExtra2 == -2 || intExtra2 == -3) {
                            if (DownloadNotificationService.f37366y) {
                                DownloadNotificationService.this.m38814vf(notificationManager, intExtra, notification);
                                return;
                            } else {
                                if (DownloadNotificationService.this.f37367fo != null) {
                                    DownloadNotificationService.this.f37367fo.m35431vf(new Runnable() { // from class: com.byazt.j.DownloadNotificationService.1.1
                                        @Override // java.lang.Runnable
                                        public void run() {
                                            DownloadNotificationService.this.m38807a(notificationManager, intExtra, notification);
                                        }
                                    }, intExtra2 == -2 ? 50L : 200L);
                                    return;
                                }
                                return;
                            }
                        }
                        if (DownloadNotificationService.f37366y) {
                            DownloadNotificationService.this.m38814vf(notificationManager, intExtra, notification);
                            return;
                        } else {
                            DownloadNotificationService.this.m38807a(notificationManager, intExtra, notification);
                            return;
                        }
                    }
                    if (Downloader.getInstance(C9018t.m42238k()).isDownloading(intExtra)) {
                        DownloadInfo downloadInfo = Downloader.getInstance(C9018t.m42238k()).getDownloadInfo(intExtra);
                        if (DownloadNotificationService.f37366y) {
                            if (downloadInfo == null || !downloadInfo.canNotifyProgress() || System.currentTimeMillis() - DownloadNotificationService.f37362mj <= DownloadNotificationService.f37360g) {
                                return;
                            }
                            DownloadNotificationService.this.m38807a(notificationManager, intExtra, notification);
                            downloadInfo.setLastNotifyProgressTime();
                            return;
                        }
                        if (downloadInfo == null || !downloadInfo.canNotifyProgress()) {
                            return;
                        }
                        DownloadNotificationService.this.m38807a(notificationManager, intExtra, notification);
                        downloadInfo.setLastNotifyProgressTime();
                        return;
                    }
                    return;
                }
                if (action.equals("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL")) {
                    if (intExtra != 0) {
                        DownloadNotificationService.this.m38806a(notificationManager, intExtra);
                        return;
                    }
                    return;
                }
                if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    try {
                        if (C7703w.m33552vf((Context) DownloadNotificationService.this, C12995g.f54641b) && (connectivityManager = (ConnectivityManager) DownloadNotificationService.this.getApplicationContext().getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected()) {
                            ArrayList arrayList = new ArrayList();
                            if (!TextUtils.isEmpty(C11042i.f50596vf)) {
                                arrayList.add(C11042i.f50596vf);
                            }
                            arrayList.add("mime_type_plg");
                            Context applicationContext = DownloadNotificationService.this.getApplicationContext();
                            if (applicationContext != null) {
                                Downloader.getInstance(applicationContext).restartAllFailedDownloadTasks(arrayList);
                                Downloader.getInstance(applicationContext).restartAllPauseReserveOnWifiDownloadTasks(arrayList);
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        C8826qa.m41139vf(e);
                        return;
                    }
                }
                if (action.equals("android.intent.action.MEDIA_UNMOUNTED") || action.equals("android.intent.action.MEDIA_REMOVED") || action.equals("android.intent.action.MEDIA_BAD_REMOVAL") || action.equals("android.intent.action.MEDIA_EJECT")) {
                    try {
                        Downloader.getInstance(DownloadNotificationService.this).pauseAll();
                    } catch (Exception e2) {
                        C8826qa.m41139vf(e2);
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m38814vf(final NotificationManager notificationManager, final int i, Notification notification) {
        synchronized (this.f37368z) {
            try {
                int iIndexOfKey = this.f37368z.indexOfKey(i);
                if (iIndexOfKey >= 0 && iIndexOfKey < this.f37368z.size()) {
                    this.f37368z.setValueAt(iIndexOfKey, notification);
                    return;
                }
                long jCurrentTimeMillis = f37360g - (System.currentTimeMillis() - f37365w);
                if (jCurrentTimeMillis <= 0) {
                    jCurrentTimeMillis = 0;
                }
                if (jCurrentTimeMillis > 20000) {
                    jCurrentTimeMillis = 20000;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() + jCurrentTimeMillis;
                f37362mj = jCurrentTimeMillis2;
                f37365w = jCurrentTimeMillis2;
                if (jCurrentTimeMillis <= 0) {
                    m38807a(notificationManager, i, notification);
                } else if (this.f37367fo != null) {
                    synchronized (this.f37368z) {
                        this.f37368z.put(i, notification);
                    }
                    this.f37367fo.m35431vf(new Runnable() { // from class: com.byazt.j.DownloadNotificationService.2
                        @Override // java.lang.Runnable
                        public void run() {
                            DownloadNotificationService.this.m38813vf(notificationManager, i);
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
    public void m38813vf(NotificationManager notificationManager, int i) {
        Notification notification;
        synchronized (this.f37368z) {
            notification = this.f37368z.get(i);
            this.f37368z.remove(i);
        }
        if (notification != null) {
            m38807a(notificationManager, i, notification);
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m38819vf(int i, Notification notification) {
        int i2;
        int i3;
        if (!f37359dt || (i2 = f37358a) == i || (i3 = f37363t) == i) {
            return false;
        }
        if (i2 == 0 || i3 == 0) {
            return ((f37361i && (notification.flags & 2) == 0) || TextUtils.isEmpty(notification.getChannelId())) ? false : true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38807a(NotificationManager notificationManager, int i, Notification notification) {
        if (m38819vf(i, notification)) {
            try {
                boolean z = true;
                if (C9006dt.m42128vf().m42160vf(i) != 1 || C7703w.m33508t()) {
                    z = false;
                }
                if ((!z && f37358a == 0) || (z && f37363t == 0)) {
                    InterfaceC9012ju interfaceC9012juM42156t = C9006dt.m42128vf().m42156t(i);
                    if (interfaceC9012juM42156t.mo32864mj() && !interfaceC9012juM42156t.mo32848a()) {
                        C8763vf.m40739t(f37364vf, "doNotify, startForeground, ======== id = " + i + ", isIndependentProcess = " + z);
                        if (z) {
                            f37363t = i;
                        } else {
                            f37358a = i;
                        }
                        interfaceC9012juM42156t.mo32884vf(i, notification);
                    } else {
                        C8763vf.m40739t(f37364vf, "doNotify: canStartForeground = true, but proxy can not startForeground, isIndependentProcess = ".concat(String.valueOf(z)));
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        } else if ((f37358a == i || f37363t == i) && f37361i && (notification.flags & 2) == 0) {
            m38806a(notificationManager, i);
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (f37365w < jCurrentTimeMillis) {
                f37365w = jCurrentTimeMillis;
            }
            notificationManager.notify(i, notification);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m38806a(NotificationManager notificationManager, int i) {
        boolean z;
        AbstractC8488vf abstractC8488vfValueAt;
        int iM38839vf;
        int i2 = f37358a;
        if (i2 == i || f37363t == i) {
            boolean z2 = true;
            if (i2 == i) {
                f37358a = 0;
                z = false;
            } else {
                f37363t = 0;
                z = true;
            }
            try {
                InterfaceC9012ju interfaceC9012juM42156t = C9006dt.m42128vf().m42156t(i);
                if (!interfaceC9012juM42156t.mo32848a()) {
                    f37359dt = false;
                    C8763vf.m40736dt(f37364vf, "try to stopForeground when is not Foreground, id = " + i + ", isIndependentProcess = " + z);
                }
                C8763vf.m40739t(f37364vf, "doCancel, ========== stopForeground id = " + i + ", isIndependentProcess = " + z);
                interfaceC9012juM42156t.mo32893vf(false, true);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
            try {
                notificationManager.cancel(i);
            } catch (Throwable unused) {
            }
            if (f37359dt) {
                try {
                    SparseArray<AbstractC8488vf> sparseArrayM38823a = C8487a.m38822vf().m38823a();
                    if (sparseArrayM38823a != null) {
                        for (int size = sparseArrayM38823a.size() - 1; size >= 0; size--) {
                            abstractC8488vfValueAt = sparseArrayM38823a.valueAt(size);
                            if (abstractC8488vfValueAt != null && (iM38839vf = abstractC8488vfValueAt.m38839vf()) != i && iM38839vf != f37358a && iM38839vf != f37363t && abstractC8488vfValueAt.m38846y()) {
                                if ((C9006dt.m42128vf().m42160vf(abstractC8488vfValueAt.m38839vf()) == 1 && !C7703w.m33508t()) == z) {
                                    break;
                                }
                            }
                        }
                        abstractC8488vfValueAt = null;
                    } else {
                        abstractC8488vfValueAt = null;
                    }
                    if (abstractC8488vfValueAt != null) {
                        int iM38839vf2 = abstractC8488vfValueAt.m38839vf();
                        try {
                            notificationManager.cancel(iM38839vf2);
                        } catch (Throwable th2) {
                            C8826qa.m41139vf(th2);
                        }
                        if (Downloader.getInstance(this).getStatus(iM38839vf2) != 1) {
                            z2 = false;
                        }
                        C8763vf.m40739t(f37364vf, "doCancel, updateNotification id = ".concat(String.valueOf(iM38839vf2)));
                        abstractC8488vfValueAt.mo36352vf((BaseException) null, z2);
                        return;
                    }
                    return;
                } catch (Throwable th3) {
                    C8826qa.m41139vf(th3);
                    return;
                }
            }
            return;
        }
        try {
            notificationManager.cancel(i);
        } catch (Throwable unused2) {
        }
    }
}
