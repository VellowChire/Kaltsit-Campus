package com.kwad.components.core.p1032q;

import androidx.annotation.NonNull;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.api.core.SpeedLimitApi;
import com.kwad.sdk.service.C15534c;
import java.io.InputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.q.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13933b {
    private static volatile C13933b akr = null;
    private static volatile int aks = 204800;
    static volatile boolean akt = true;
    static volatile boolean aku = false;
    static volatile Set<C13934c> akv = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    @InvokeBy(invokerClass = C15534c.class, methodId = "initModeImplForInvoker")
    public static void register() {
        try {
            C15534c.m70662a(SpeedLimitApi.class, C13932a.class);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: wf */
    public static C13933b m64589wf() {
        if (akr == null) {
            synchronized (C13933b.class) {
                try {
                    if (akr == null) {
                        akr = new C13933b();
                    }
                } finally {
                }
            }
        }
        return akr;
    }

    /* JADX INFO: renamed from: f */
    public static void m64588f(boolean z, int i) {
        if (i > 0) {
            aks = i * 1024;
        }
        akt = z;
    }

    private static synchronized InputStream wrap(@NonNull InputStream inputStream) {
        C13934c c13934c;
        c13934c = new C13934c(inputStream, aks / (akv.size() + 1));
        akv.add(c13934c);
        return c13934c;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m64587a(C13934c c13934c) {
        if (akv.contains(c13934c)) {
            akv.remove(c13934c);
        }
    }

    public static InputStream wrapInputStream(InputStream inputStream) {
        return wrap(inputStream);
    }

    /* JADX INFO: renamed from: wg */
    public static boolean m64590wg() {
        return akt;
    }

    /* JADX INFO: renamed from: wh */
    public static int m64591wh() {
        return aks / 1024;
    }

    /* JADX INFO: renamed from: wi */
    public final synchronized int m64592wi() {
        int iM64597wj;
        iM64597wj = 0;
        try {
            Iterator<C13934c> it = akv.iterator();
            while (it.hasNext()) {
                iM64597wj += (int) it.next().m64597wj();
            }
        } catch (Exception unused) {
        }
        return iM64597wj;
    }
}
