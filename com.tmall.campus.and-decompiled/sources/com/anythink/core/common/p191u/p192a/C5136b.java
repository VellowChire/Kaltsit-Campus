package com.anythink.core.common.p191u.p192a;

import android.os.Handler;
import android.os.HandlerThread;
import com.anythink.core.common.p117d.C4559i;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.u.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5136b {

    /* JADX INFO: renamed from: a */
    private static volatile C5136b f17274a;

    /* JADX INFO: renamed from: b */
    private HandlerThread f17275b;

    /* JADX INFO: renamed from: c */
    private Handler f17276c;

    /* JADX INFO: renamed from: d */
    private Map<String, c> f17277d;

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.b$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo13924a();
    }

    /* JADX INFO: renamed from: a */
    public static C5136b m13945a() {
        if (f17274a == null) {
            synchronized (C5136b.class) {
                try {
                    if (f17274a == null) {
                        f17274a = new C5136b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17274a;
    }

    public C5136b() {
        HandlerThread handlerThread = new HandlerThread("anythink_h_e_c");
        this.f17275b = handlerThread;
        handlerThread.start();
        this.f17276c = new Handler(this.f17275b.getLooper());
        this.f17277d = new HashMap();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.b$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        private String f17284a;

        /* JADX INFO: renamed from: b */
        private long f17285b;

        /* JADX INFO: renamed from: c */
        private int f17286c = 0;

        /* JADX INFO: renamed from: d */
        private Runnable f17287d;

        public c(String str, long j) {
            this.f17284a = str;
            this.f17285b = j;
        }

        /* JADX INFO: renamed from: a */
        public final long m13957a() {
            int i = this.f17286c;
            if (i == 0) {
                return this.f17285b;
            }
            long jPow = this.f17285b * ((long) Math.pow(2.0d, i));
            if (jPow <= C4559i.l.f11441c) {
                return jPow;
            }
            this.f17286c = 0;
            return this.f17285b;
        }

        /* JADX INFO: renamed from: b */
        public final void m13959b() {
            this.f17286c++;
        }

        /* JADX INFO: renamed from: c */
        public final void m13960c() {
            this.f17286c = 0;
        }

        /* JADX INFO: renamed from: a */
        public final void m13958a(long j) {
            this.f17285b = j;
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.b$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ a f17278a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ c f17279b;

        public AnonymousClass1(a aVar, c cVar) {
            this.f17278a = aVar;
            this.f17279b = cVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f17278a.mo13924a();
            C5136b.this.f17276c.postDelayed(this, this.f17279b.m13957a());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13947a(String str, long j, a aVar) {
        c cVar = new c(str, j);
        cVar.f17287d = new AnonymousClass1(aVar, cVar);
        this.f17277d.put(str, cVar);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.u.a.b$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public long f17281a;

        /* JADX INFO: renamed from: b */
        public a f17282b;

        /* JADX INFO: renamed from: c */
        private final long f17283c = 10000;

        public b(long j, a aVar) {
            this.f17281a = j <= 10000 ? 10000L : j;
            this.f17282b = aVar;
        }
    }

    /* JADX INFO: renamed from: c */
    private void m13949c(String str) {
        c cVar = this.f17277d.get(str);
        if (cVar == null || cVar.f17287d == null) {
            return;
        }
        this.f17276c.removeCallbacks(cVar.f17287d);
        this.f17276c.postDelayed(cVar.f17287d, cVar.f17285b);
    }

    /* JADX INFO: renamed from: d */
    private void m13950d(String str) {
        c cVar = this.f17277d.get(str);
        if (cVar == null || cVar.f17287d == null) {
            return;
        }
        this.f17276c.removeCallbacks(cVar.f17287d);
    }

    /* JADX INFO: renamed from: b */
    private void m13948b() {
        for (c cVar : this.f17277d.values()) {
            if (cVar.f17287d != null) {
                this.f17276c.removeCallbacks(cVar.f17287d);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13946a(String str, long j) {
        c cVar = this.f17277d.get(str);
        if (cVar != null) {
            cVar.m13958a(j);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13951a(String str) {
        c cVar = this.f17277d.get(str);
        if (cVar != null) {
            cVar.m13959b();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m13953b(String str) {
        c cVar = this.f17277d.get(str);
        if (cVar != null) {
            cVar.m13960c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m13952a(Map<String, b> map) {
        for (c cVar : this.f17277d.values()) {
            if (cVar.f17287d != null) {
                this.f17276c.removeCallbacks(cVar.f17287d);
            }
        }
        for (Map.Entry<String, b> entry : map.entrySet()) {
            b value = entry.getValue();
            String key = entry.getKey();
            long j = value.f17281a;
            a aVar = value.f17282b;
            c cVar2 = new c(key, j);
            cVar2.f17287d = new AnonymousClass1(aVar, cVar2);
            this.f17277d.put(key, cVar2);
            c cVar3 = this.f17277d.get(entry.getKey());
            if (cVar3 != null && cVar3.f17287d != null) {
                this.f17276c.removeCallbacks(cVar3.f17287d);
                this.f17276c.postDelayed(cVar3.f17287d, cVar3.f17285b);
            }
        }
    }
}
