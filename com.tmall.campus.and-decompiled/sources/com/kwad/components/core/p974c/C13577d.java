package com.kwad.components.core.p974c;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.kwad.components.core.request.InterfaceC13947j;
import com.kwad.components.core.request.model.C13951a;
import com.kwad.sdk.commercial.convert.C14479e;
import com.kwad.sdk.components.C14516g;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.core.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C13577d {

    /* JADX INFO: renamed from: Pn */
    private static volatile C13577d f58548Pn = null;

    /* JADX INFO: renamed from: Po */
    private static boolean f58549Po = true;

    /* JADX INFO: renamed from: Pm */
    @NonNull
    private final SparseArray<InterfaceC13576c> f58550Pm;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m63008a(C13577d c13577d) {
        return m63011oN();
    }

    /* JADX INFO: renamed from: oM */
    public static C13577d m63010oM() {
        if (f58548Pn == null) {
            synchronized (C13577d.class) {
                try {
                    if (f58548Pn == null) {
                        f58548Pn = new C13577d();
                    }
                } finally {
                }
            }
        }
        return f58548Pn;
    }

    private C13577d() {
        SparseArray<InterfaceC13576c> sparseArray = new SparseArray<>();
        this.f58550Pm = sparseArray;
        sparseArray.append(0, new C13588o());
        sparseArray.append(1, new C13587n());
        sparseArray.append(2, new C13586m());
    }

    /* JADX INFO: renamed from: d */
    public final void m63012d(final C13951a c13951a) {
        GlobalThreadPools.m69222Oe().submit(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.c.d.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                final C13578e c13578eM63013A = C13578e.m63013A(c13951a.getPosId());
                C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.c.d.1.1
                    @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                    public final void doTask() {
                        C13575b.m63003b(c13578eM63013A);
                    }
                });
                InterfaceC13576c interfaceC13576c = (C13577d.m63008a(C13577d.this) || !(c13578eM63013A.isDefault() || c13578eM63013A.isEnable())) ? (InterfaceC13576c) C13577d.this.f58550Pm.get(0) : (InterfaceC13576c) C13577d.this.f58550Pm.get(c13578eM63013A.m63019oQ());
                if (interfaceC13576c == null) {
                    interfaceC13576c = (InterfaceC13576c) C13577d.this.f58550Pm.get(1);
                }
                InterfaceC13947j interfaceC13947jM64646wb = c13951a.m64646wb();
                if (interfaceC13947jM64646wb != null) {
                    interfaceC13576c.getName();
                    interfaceC13947jM64646wb.mo59161ak();
                }
                C13577d c13577d = C13577d.this;
                C13577d.m63007a(c13951a, interfaceC13576c);
                C13951a c13951a2 = c13951a;
                C14479e.m66882c(c13951a2.abn.adScene, c13951a2.m64647wc());
                interfaceC13576c.mo63005d(c13951a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m63007a(C13951a c13951a, InterfaceC13576c interfaceC13576c) {
        String name = interfaceC13576c.getName();
        name.hashCode();
        if (name.equals("StrategyNetworkFirst")) {
            c13951a.m64645bi("network_first");
        } else if (name.equals("StrategyLocalCacheFirst")) {
            c13951a.m64645bi("cache_first");
        } else {
            c13951a.m64645bi("network_only");
        }
    }

    /* JADX INFO: renamed from: oN */
    private static boolean m63011oN() {
        if (!f58549Po) {
            return false;
        }
        try {
            if (C14516g.m67004dP("KEY_ENABLE_FORCE_ENABLE_AD_CACHE")) {
                return false;
            }
            Class.forName("com.kwad.devTools.PosConfigFetcher");
            f58549Po = true;
        } catch (ClassNotFoundException unused) {
            f58549Po = false;
        }
        return f58549Po;
    }
}
