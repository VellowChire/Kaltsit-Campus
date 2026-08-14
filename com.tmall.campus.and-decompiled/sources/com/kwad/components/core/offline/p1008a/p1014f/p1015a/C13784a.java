package com.kwad.components.core.offline.p1008a.p1014f.p1015a;

import com.kwad.sdk.core.response.model.AdResultData;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.components.core.offline.a.f.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13784a {
    private static final Map<Integer, WeakReference<AdResultData>> abo = new HashMap();

    /* JADX INFO: renamed from: a */
    public static void m63973a(int i, AdResultData adResultData) {
        if (adResultData == null) {
            return;
        }
        abo.put(Integer.valueOf(i), new WeakReference<>(adResultData));
    }

    /* JADX INFO: renamed from: bp */
    public static AdResultData m63974bp(int i) {
        WeakReference<AdResultData> weakReference = abo.get(Integer.valueOf(i));
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return weakReference.get();
    }
}
