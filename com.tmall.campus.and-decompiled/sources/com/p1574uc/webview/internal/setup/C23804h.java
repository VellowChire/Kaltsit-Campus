package com.p1574uc.webview.internal.setup;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.C23688b;
import com.p1574uc.webview.base.C23689c;
import com.p1574uc.webview.base.Log;
import com.p1574uc.webview.base.task.C23709d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.h */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23804h {

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f74665a;

    /* JADX INFO: renamed from: b */
    public final AtomicInteger f74666b;

    /* JADX INFO: renamed from: c */
    private final C23689c f74667c;

    /* JADX INFO: renamed from: d */
    private final StringBuffer f74668d;

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.h$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final a f74675a = new a(0);
    }

    public C23804h() {
        C23689c c23689c = new C23689c();
        this.f74667c = c23689c;
        this.f74665a = new AtomicBoolean(false);
        this.f74666b = new AtomicInteger(0);
        this.f74668d = new StringBuffer(String.valueOf(c23689c.f74075a));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82124a(int i, String str, boolean z) {
        String str2 = "**reachStatus(" + i + "):" + str + ", total:" + this.f74667c.m81553a();
        if (!m82123a(i)) {
            Log.m81519i("Setup.st", str2);
            AtomicInteger atomicInteger = this.f74666b;
            atomicInteger.set(atomicInteger.get() | i);
            m82122a(i, str);
            return true;
        }
        if (z) {
            return false;
        }
        Log.m81522w("Setup.st", str2 + ", repeat", new Throwable());
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m82122a(int i, String str) {
        this.f74668d.append(", " + str + SymbolExpUtil.SYMBOL_COLON + this.f74667c.m81553a());
        C23688b.m81545a("ucbsInitStatus", this.f74668d.toString());
        if (this.f74665a.get()) {
            b.f74675a.m82125a(i);
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.h$a */
    /* JADX INFO: compiled from: U4Source */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final ArrayList<ValueCallback<Integer>> f74669a;

        private a() {
            this.f74669a = new ArrayList<>();
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m82125a(final int i) {
            C23709d.m81684b("Setup.st", new Runnable() { // from class: com.uc.webview.internal.setup.h.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = a.this;
                    int i2 = i;
                    synchronized (aVar.f74669a) {
                        try {
                            if (aVar.f74669a.isEmpty()) {
                                return;
                            }
                            Integer numValueOf = Integer.valueOf(i2);
                            Iterator<ValueCallback<Integer>> it = aVar.f74669a.iterator();
                            while (it.hasNext()) {
                                it.next().onReceiveValue(numValueOf);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82123a(int i) {
        return (i & this.f74666b.get()) != 0;
    }
}
