package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23337c implements InterfaceC23335a {

    /* JADX INFO: renamed from: a */
    private static C23337c f73029a;

    /* JADX INFO: renamed from: b */
    private static ScheduledExecutorService f73030b;

    /* JADX INFO: renamed from: c */
    private c f73031c = new c();

    /* JADX INFO: renamed from: d */
    private ConcurrentHashMap<Integer, C23336b> f73032d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private b f73033e = new b();

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.c$b */
    public final class b extends Handler {
        public b() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            try {
                InterfaceC23335a interfaceC23335a = (InterfaceC23335a) message.obj;
                if (interfaceC23335a != null) {
                    int i = message.what;
                    if (i == 1) {
                        interfaceC23335a.mo80254a(message.arg1);
                    } else if (i == 2 || i == 3) {
                        interfaceC23335a.mo80255b(message.arg1);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.c$c */
    public class c {

        /* JADX INFO: renamed from: a */
        private int f73035a;

        /* JADX INFO: renamed from: b */
        private float f73036b;

        /* JADX INFO: renamed from: c */
        private int f73037c;

        public c() {
            this.f73035a = 100;
            this.f73036b = 0.5f;
            this.f73037c = -1;
        }

        public c(float f, int i, int i2) {
            this.f73036b = f;
            this.f73035a = i;
            this.f73037c = i2;
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.c.c$d */
    public final class d implements Runnable {
        private d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                for (Map.Entry entry : (Map.Entry[]) C23337c.this.f73032d.entrySet().toArray(new Map.Entry[0])) {
                    C23336b c23336b = (C23336b) entry.getValue();
                    if (c23336b != null) {
                        c23336b.m80258b();
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    private C23337c() {
        ScheduledExecutorService scheduledExecutorService = f73030b;
        if (scheduledExecutorService == null || scheduledExecutorService.isTerminated()) {
            f73030b = Executors.newScheduledThreadPool(1);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23337c m80259a() {
        if (f73029a == null) {
            f73029a = new C23337c();
        }
        return f73029a;
    }

    /* JADX INFO: renamed from: a */
    public C23337c m80261a(float f) {
        this.f73031c.f73036b = f;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.InterfaceC23335a
    /* JADX INFO: renamed from: a */
    public void mo80254a(int i) {
        ConcurrentHashMap<Integer, C23336b> concurrentHashMap = this.f73032d;
        if (concurrentHashMap != null) {
            C23336b c23336b = concurrentHashMap.get(Integer.valueOf(i));
            this.f73032d.remove(Integer.valueOf(i));
            if (c23336b == null || c23336b.m80257a() == null) {
                return;
            }
            Message message = new Message();
            message.what = 1;
            message.obj = c23336b.m80257a();
            message.arg1 = i;
            this.f73033e.sendMessage(message);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80262a(int i, View view, InterfaceC23335a interfaceC23335a) {
        synchronized (this) {
            try {
                if (this.f73032d == null) {
                    this.f73032d = new ConcurrentHashMap<>();
                }
                if (this.f73032d.get(Integer.valueOf(i)) == null) {
                    this.f73032d.put(Integer.valueOf(i), new C23336b(i, view, this.f73031c.f73036b, this.f73031c.f73037c, interfaceC23335a, this));
                }
                if (((ScheduledThreadPoolExecutor) f73030b).getTaskCount() == 0) {
                    f73030b.scheduleAtFixedRate(new d(), 0L, this.f73031c.f73035a, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x.p1550c.InterfaceC23335a
    /* JADX INFO: renamed from: b */
    public void mo80255b(int i) {
        ConcurrentHashMap<Integer, C23336b> concurrentHashMap = this.f73032d;
        if (concurrentHashMap != null) {
            C23336b c23336b = concurrentHashMap.get(Integer.valueOf(i));
            this.f73032d.remove(Integer.valueOf(i));
            if (c23336b == null || c23336b.m80257a() == null) {
                return;
            }
            Message message = new Message();
            message.what = 2;
            message.obj = c23336b.m80257a();
            message.arg1 = i;
            this.f73033e.sendMessage(message);
        }
    }
}
