package com.ubix.ssp.p1504ad.p1509e.p1555w.p1560i;

import android.os.Handler;
import android.os.Looper;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.i.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23394a {

    /* JADX INFO: renamed from: a */
    private static C23394a f73258a = null;

    /* JADX INFO: renamed from: b */
    private static Handler f73259b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f73260c = true;

    /* JADX INFO: renamed from: d */
    private LinkedHashMap<Integer, InterfaceC23395b> f73261d = new LinkedHashMap<>();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.i.a$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f73262a;

        public a(int i) {
            this.f73262a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23394a.f73260c) {
                return;
            }
            C23394a.this.m80514c();
            C23394a.this.m80511a(this.f73262a);
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C23394a m80510b() {
        try {
            if (f73258a == null) {
                f73258a = new C23394a();
                f73259b = new Handler(Looper.getMainLooper());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f73258a;
    }

    /* JADX INFO: renamed from: a */
    public void m80511a(int i) {
        f73259b.postDelayed(new a(i), 500L);
    }

    /* JADX INFO: renamed from: a */
    public void m80512a(int i, InterfaceC23395b interfaceC23395b) {
        synchronized (this) {
            try {
                if (!this.f73261d.containsKey(Integer.valueOf(i))) {
                    this.f73261d.put(Integer.valueOf(i), interfaceC23395b);
                }
                if (this.f73261d.size() > 0 && f73260c) {
                    f73260c = false;
                    m80511a(i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80513b(int i) {
        synchronized (this) {
            try {
                if (this.f73261d.containsKey(Integer.valueOf(i))) {
                    this.f73261d.remove(Integer.valueOf(i));
                }
                if (this.f73261d.size() == 0) {
                    f73260c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m80514c() {
        try {
            for (Map.Entry entry : (Map.Entry[]) this.f73261d.entrySet().toArray(new Map.Entry[0])) {
                InterfaceC23395b interfaceC23395b = (InterfaceC23395b) entry.getValue();
                if (interfaceC23395b != null) {
                    if (interfaceC23395b.mo80345a()) {
                        interfaceC23395b.mo80346b();
                    } else {
                        interfaceC23395b.mo80347c();
                    }
                }
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
