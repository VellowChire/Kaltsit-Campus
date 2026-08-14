package com.anythink.core.common.p190t;

import android.os.Handler;
import android.os.Looper;
import com.anythink.core.common.p202v.p204b.C5185d;

/* JADX INFO: renamed from: com.anythink.core.common.t.d */
/* JADX INFO: loaded from: classes2.dex */
public class C5129d implements InterfaceC5126a {

    /* JADX INFO: renamed from: a */
    private static final String f17209a = "TimeOutHandlerImpl";

    /* JADX INFO: renamed from: b */
    private static volatile C5129d f17210b;

    /* JADX INFO: renamed from: d */
    private final Handler f17212d = C5185d.m14395a().m14402a(12);

    /* JADX INFO: renamed from: c */
    private final Handler f17211c = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a */
    public static InterfaceC5126a m13894a() {
        if (f17210b == null) {
            synchronized (C5129d.class) {
                try {
                    if (f17210b == null) {
                        f17210b = new C5129d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17210b;
    }

    private C5129d() {
    }

    /* JADX INFO: renamed from: a */
    private Handler m13893a(boolean z) {
        return z ? this.f17211c : this.f17212d;
    }

    @Override // com.anythink.core.common.p190t.InterfaceC5126a
    /* JADX INFO: renamed from: a */
    public final void mo13888a(InterfaceRunnableC5127b interfaceRunnableC5127b, long j) {
        mo13889a(interfaceRunnableC5127b, j, true);
    }

    @Override // com.anythink.core.common.p190t.InterfaceC5126a
    /* JADX INFO: renamed from: a */
    public final void mo13889a(InterfaceRunnableC5127b interfaceRunnableC5127b, long j, boolean z) {
        Handler handlerM13893a = m13893a(z);
        if (handlerM13893a == null) {
            return;
        }
        handlerM13893a.postDelayed(interfaceRunnableC5127b, j);
    }

    @Override // com.anythink.core.common.p190t.InterfaceC5126a
    /* JADX INFO: renamed from: a */
    public final void mo13887a(InterfaceRunnableC5127b interfaceRunnableC5127b) {
        Handler handler = this.f17211c;
        if (handler != null && interfaceRunnableC5127b != null) {
            handler.removeCallbacks(interfaceRunnableC5127b);
        }
        Handler handler2 = this.f17212d;
        if (handler2 == null || interfaceRunnableC5127b == null) {
            return;
        }
        handler2.removeCallbacks(interfaceRunnableC5127b);
    }
}
