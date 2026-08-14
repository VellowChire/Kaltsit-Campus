package com.byazt.p501lh;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p428i.InterfaceC8200fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.lh.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1725, 63})
public class C8793a {

    /* JADX INFO: renamed from: a */
    public static long f39014a;

    /* JADX INFO: renamed from: dt */
    public static final Handler f39015dt;

    /* JADX INFO: renamed from: t */
    public static final HandlerThread f39016t;

    /* JADX INFO: renamed from: vf */
    public static long f39017vf;

    static {
        HandlerThread handlerThread = new HandlerThread("Downloader-preconnecter");
        f39016t = handlerThread;
        m40905a();
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        f39015dt = handler;
        handler.post(new Runnable() { // from class: com.byazt.lh.a.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Process.setThreadPriority(10);
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static Looper m40906vf() {
        return f39016t.getLooper();
    }

    /* JADX INFO: renamed from: vf */
    public static void m40908vf(final String str, final InterfaceC8200fo interfaceC8200fo) {
        f39015dt.post(new Runnable() { // from class: com.byazt.lh.a.2
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        try {
                            List<C9879t> listM40904a = C8793a.m40904a(0L, null, null);
                            c8795tM40925vf = C8796vf.m40923vf().m40928vf(str) ? C8796vf.m40923vf().m40925vf(str, listM40904a) : null;
                            if (c8795tM40925vf == null) {
                                C8795t c8795t = new C8795t(str, listM40904a, 0L);
                                try {
                                    c8795t.m40919vf();
                                    if (c8795t.m40917i()) {
                                        C8796vf.m40923vf().m40927vf(str, c8795t);
                                    }
                                    c8795tM40925vf = c8795t;
                                } catch (Exception e) {
                                    e = e;
                                    c8795tM40925vf = c8795t;
                                    C8826qa.m41139vf(e);
                                    try {
                                        c8795tM40925vf.mo32905t();
                                        return;
                                    } catch (Throwable unused) {
                                        return;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    c8795tM40925vf = c8795t;
                                    try {
                                        c8795tM40925vf.mo32905t();
                                    } catch (Throwable unused2) {
                                    }
                                    throw th;
                                }
                            }
                            Map<String, String> mapM40916g = c8795tM40925vf.m40916g();
                            InterfaceC8200fo interfaceC8200fo2 = interfaceC8200fo;
                            if (interfaceC8200fo2 != null) {
                                interfaceC8200fo2.mo30700vf(mapM40916g);
                            }
                            try {
                                c8795tM40925vf.mo32905t();
                            } catch (Throwable unused3) {
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    InterfaceC8200fo interfaceC8200fo3 = interfaceC8200fo;
                    if (interfaceC8200fo3 != null) {
                        interfaceC8200fo3.mo30700vf(null);
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m40905a() {
        f39017vf = C8187vf.m37100t().m37117vf("preconnect_connection_outdate_time", 300000L);
        f39014a = C8187vf.m37100t().m37117vf("preconnect_head_info_outdate_time", 300000L);
        C8796vf.m40923vf().m40926vf(C8187vf.m37100t().m37116vf("preconnect_max_cache_size", 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static List<C9879t> m40904a(long j, DownloadInfo downloadInfo, List<C9879t> list) {
        return C7703w.m33535vf(list, downloadInfo == null ? null : downloadInfo.geteTag(), j, 0L);
    }
}
