package com.kwad.sdk;

import android.os.Looper;
import android.os.SystemClock;
import com.kwad.sdk.api.KsInitCallback;
import com.kwad.sdk.api.SdkConfig;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.C15262b;
import com.kwad.sdk.monitor.C15462a;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.sdk.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15337f {
    private static boolean aFQ = true;
    private static volatile List<InterfaceC15437m> aFR = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: a */
    public static void m69907a(SdkConfig sdkConfig) {
        if (aFQ) {
            m69910a(sdkConfig, true, new a() { // from class: com.kwad.sdk.f.1
                @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    this.aFU.onSuccess();
                }
            });
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.5
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m69912b(SdkConfig sdkConfig) {
        if (aFQ) {
            m69910a(sdkConfig, false, new a() { // from class: com.kwad.sdk.f.6
                @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    this.aFU.onSuccess();
                }
            });
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.7
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m69908a(SdkConfig sdkConfig, final long j) {
        m69910a(sdkConfig, true, new a() { // from class: com.kwad.sdk.f.8
            @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                if (j > 0) {
                    C15477p.m70463as(SystemClock.elapsedRealtime() - j);
                }
                if (C15337f.aFQ) {
                    return;
                }
                this.aFU.onSuccess();
            }
        });
        try {
            if (sdkConfig.ksInitCallback != null) {
                C15462a.m70387d(sdkConfig);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.9
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m69909a(SdkConfig sdkConfig, final C15331e c15331e) {
        if (!aFQ) {
            m69910a(sdkConfig, true, new a() { // from class: com.kwad.sdk.f.10
                @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    KsInitCallback ksInitCallback = this.aFU;
                    C15331e c15331e2 = c15331e;
                    ksInitCallback.onFail(c15331e2.code, c15331e2.msg);
                }
            });
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.11
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* bridge */ /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m69914c(SdkConfig sdkConfig) {
        if (!aFQ) {
            m69910a(sdkConfig, false, new a() { // from class: com.kwad.sdk.f.12
                @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    this.aFU.onSuccess();
                }
            });
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.2
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
                m69916b(interfaceC15437m);
            }

            /* JADX INFO: renamed from: b */
            private static void m69916b(InterfaceC15437m interfaceC15437m) {
                interfaceC15437m.mo59045M();
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public static void m69913b(SdkConfig sdkConfig, final C15331e c15331e) {
        if (!aFQ) {
            m69910a(sdkConfig, false, new a() { // from class: com.kwad.sdk.f.3
                @Override // com.kwad.sdk.C15337f.a, com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    KsInitCallback ksInitCallback = this.aFU;
                    C15331e c15331e2 = c15331e;
                    ksInitCallback.onFail(c15331e2.code, c15331e2.msg);
                }
            });
        }
        m69915e(new InterfaceC15341a<InterfaceC15437m>() { // from class: com.kwad.sdk.f.4
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            public final /* synthetic */ void accept(InterfaceC15437m interfaceC15437m) {
                m69917b(interfaceC15437m);
            }

            /* JADX INFO: renamed from: b */
            private static void m69917b(InterfaceC15437m interfaceC15437m) {
                interfaceC15437m.mo59046N();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m69911a(InterfaceC15437m interfaceC15437m) {
        aFR.add(interfaceC15437m);
    }

    private static boolean isMainThread() {
        return Objects.equals(Thread.currentThread(), Looper.getMainLooper().getThread());
    }

    /* JADX INFO: renamed from: a */
    private static void m69910a(SdkConfig sdkConfig, boolean z, a aVar) {
        KsInitCallback ksInitCallback;
        if (sdkConfig != null) {
            try {
                if (z) {
                    ksInitCallback = sdkConfig.ksInitCallback;
                } else {
                    ksInitCallback = sdkConfig.ksStartCallback;
                }
                if (ksInitCallback != null) {
                    aVar.m69918a(ksInitCallback);
                    if (isMainThread()) {
                        aVar.run();
                    } else {
                        C15599by.postOnUiThread(aVar);
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m69915e(InterfaceC15341a<InterfaceC15437m> interfaceC15341a) {
        try {
            ArrayList arrayList = new ArrayList();
            for (InterfaceC15437m interfaceC15437m : aFR) {
                try {
                    if (interfaceC15437m != null) {
                        interfaceC15341a.accept(interfaceC15437m);
                        if (interfaceC15437m.isDone()) {
                            arrayList.add(interfaceC15437m);
                        }
                    }
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    C15262b.m69613u(th);
                }
            }
            aFR.removeAll(arrayList);
            arrayList.clear();
        } catch (Throwable th2) {
            C14994c.printStackTraceOnly(th2);
            C15262b.m69613u(th2);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.f$a */
    public static class a extends AbstractRunnableC15583bi {
        protected KsInitCallback aFU;

        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
        public void doTask() {
        }

        public a() {
            super(false);
        }

        /* JADX INFO: renamed from: a */
        public final void m69918a(KsInitCallback ksInitCallback) {
            this.aFU = ksInitCallback;
        }
    }
}
