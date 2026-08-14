package com.kwad.components.core.p974c;

import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.c.g */
/* JADX INFO: loaded from: classes5.dex */
public class C13580g {

    /* JADX INFO: renamed from: PB */
    private static volatile C13580g f58564PB;

    /* JADX INFO: renamed from: PA */
    private ConcurrentHashMap<String, WeakReference<Object>> f58565PA = new ConcurrentHashMap<>();

    @NonNull
    /* JADX INFO: renamed from: oV */
    public static C13580g m63030oV() {
        if (f58564PB == null) {
            synchronized (C13580g.class) {
                try {
                    if (f58564PB == null) {
                        f58564PB = new C13580g();
                    }
                } finally {
                }
            }
        }
        return f58564PB;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m63031a(C13582i c13582i) {
        String strM63029b = m63029b(c13582i);
        C14994c.m68247d("AdMemCachePool", "contains key: " + strM63029b);
        boolean z = false;
        if (!this.f58565PA.containsKey(strM63029b)) {
            return false;
        }
        WeakReference<Object> weakReference = this.f58565PA.get(strM63029b);
        if (weakReference != null && weakReference.get() != null) {
            z = true;
        }
        if (z) {
            C14994c.m68247d("AdMemCachePool", "contains ad: " + weakReference.get());
        }
        return z;
    }

    public final void add(Object obj) {
        if (obj instanceof InterfaceC13756a) {
            this.f58565PA.put(m63028aD(((InterfaceC13756a) obj).getAdTemplate()), new WeakReference<>(obj));
        }
    }

    /* JADX INFO: renamed from: aC */
    public final void m63032aC(AdTemplate adTemplate) {
        this.f58565PA.remove(m63028aD(adTemplate));
    }

    /* JADX INFO: renamed from: b */
    private static String m63029b(C13582i c13582i) {
        return c13582i.m63045oP() + "-" + c13582i.m63047pc();
    }

    /* JADX INFO: renamed from: aD */
    private static String m63028aD(AdTemplate adTemplate) {
        return C15136e.m69161eH(adTemplate) + "-" + C15136e.m69178eY(adTemplate);
    }
}
