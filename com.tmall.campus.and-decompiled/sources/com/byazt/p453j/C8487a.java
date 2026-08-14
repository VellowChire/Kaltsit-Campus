package com.byazt.p453j;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import com.byazt.p317d.C7467vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.Downloader;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.j.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 401, 63})
public class C8487a {

    /* JADX INFO: renamed from: i */
    public static final Object f37379i = new Object();

    /* JADX INFO: renamed from: t */
    public static volatile C8487a f37380t;

    /* JADX INFO: renamed from: vf */
    public final long f37383vf = 1000;

    /* JADX INFO: renamed from: a */
    public final Map<Integer, Long> f37381a = new HashMap();

    /* JADX INFO: renamed from: dt */
    public final Set<String> f37382dt = new HashSet();

    /* JADX INFO: renamed from: w */
    public final SparseArray<AbstractC8488vf> f37384w = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public static boolean m38820a(int i) {
        return i == 1 || i == 3;
    }

    private C8487a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8487a m38822vf() {
        if (f37380t == null) {
            synchronized (C8487a.class) {
                try {
                    if (f37380t == null) {
                        f37380t = new C8487a();
                    }
                } finally {
                }
            }
        }
        return f37380t;
    }

    /* JADX INFO: renamed from: vf */
    public void m38828vf(int i) {
        DownloadInfo downloadInfo = Downloader.getInstance(C9018t.m42238k()).getDownloadInfo(i);
        if (downloadInfo == null) {
            return;
        }
        m38831vf(downloadInfo);
        m38824a(downloadInfo);
    }

    /* JADX INFO: renamed from: vf */
    public void m38831vf(DownloadInfo downloadInfo) {
        InterfaceC9007fo interfaceC9007foM42251pw = C9018t.m42251pw();
        if (interfaceC9007foM42251pw != null && downloadInfo.isDownloadOverStatus()) {
            downloadInfo.setNotificationVisibility(3);
            try {
                interfaceC9007foM42251pw.mo32719vf(downloadInfo);
            } catch (SQLiteException e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m38824a(DownloadInfo downloadInfo) {
        if (m38821t(downloadInfo)) {
            m38832w(downloadInfo.getId());
        }
    }

    /* JADX INFO: renamed from: t */
    public static boolean m38821t(DownloadInfo downloadInfo) {
        return downloadInfo.isDownloadOverStatus() && m38820a(downloadInfo.getNotificationVisibility());
    }

    /* JADX INFO: renamed from: vf */
    public void m38829vf(int i, int i2, Notification notification) {
        Context contextM42238k = C9018t.m42238k();
        if (contextM42238k == null || i == 0 || notification == null) {
            return;
        }
        if (i2 == 4) {
            synchronized (this.f37381a) {
                try {
                    Long l = this.f37381a.get(Integer.valueOf(i));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (l != null && Math.abs(jCurrentTimeMillis - l.longValue()) < 1000) {
                        return;
                    } else {
                        this.f37381a.put(Integer.valueOf(i), Long.valueOf(jCurrentTimeMillis));
                    }
                } finally {
                }
            }
        }
        Intent intent = new Intent(contextM42238k, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_NOTIFY");
            intent.putExtra("DOWNLOAD_NOTIFICATION_EXTRA_STATUS", i2);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA", notification);
            if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                C7467vf.m31853vf().m31859vf(intent);
            } else {
                contextM42238k.startService(intent);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                C7467vf.m31853vf().m31859vf(intent);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m38827t(int i) {
        Context contextM42238k = C9018t.m42238k();
        if (contextM42238k == null || i == 0) {
            return;
        }
        Intent intent = new Intent(contextM42238k, (Class<?>) DownloadNotificationService.class);
        try {
            intent.setAction("android.ss.intent.action.DOWNLOAD_NOTIFICATION_CANCEL");
            intent.putExtra("DOWNLOAD_NOTIFICATION_BUNDLE_EXTRA_ID", i);
            if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                C7467vf.m31853vf().m31859vf(intent);
            } else {
                contextM42238k.startService(intent);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                C7467vf.m31853vf().m31859vf(intent);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m38830vf(AbstractC8488vf abstractC8488vf) {
        if (abstractC8488vf == null) {
            return;
        }
        synchronized (this.f37384w) {
            this.f37384w.put(abstractC8488vf.m38839vf(), abstractC8488vf);
        }
    }

    /* JADX INFO: renamed from: dt */
    public AbstractC8488vf m38825dt(int i) {
        AbstractC8488vf abstractC8488vf;
        if (i == 0) {
            return null;
        }
        synchronized (this.f37384w) {
            try {
                abstractC8488vf = this.f37384w.get(i);
                if (abstractC8488vf != null) {
                    this.f37384w.remove(i);
                    C8763vf.m40741vf("removeNotificationId ".concat(String.valueOf(i)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC8488vf;
    }

    /* JADX INFO: renamed from: i */
    public AbstractC8488vf m38826i(int i) {
        AbstractC8488vf abstractC8488vf;
        if (i == 0) {
            return null;
        }
        synchronized (this.f37384w) {
            abstractC8488vf = this.f37384w.get(i);
        }
        return abstractC8488vf;
    }

    /* JADX INFO: renamed from: a */
    public SparseArray<AbstractC8488vf> m38823a() {
        SparseArray<AbstractC8488vf> sparseArray;
        synchronized (this.f37384w) {
            sparseArray = this.f37384w;
        }
        return sparseArray;
    }

    /* JADX INFO: renamed from: w */
    public void m38832w(int i) {
        m38825dt(i);
        if (i != 0) {
            m38822vf().m38827t(i);
        }
    }
}
