package com.kwad.sdk.core.network;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C15101q {
    private final Map<String, String> aSG;

    public /* synthetic */ C15101q(byte b) {
        this();
    }

    private C15101q() {
        this.aSG = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.network.q$a */
    public static class a {
        private static final C15101q aTZ = new C15101q(0);
    }

    /* JADX INFO: renamed from: Mj */
    public static C15101q m68673Mj() {
        return a.aTZ;
    }

    /* JADX INFO: renamed from: X */
    public final void m68674X(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.aSG.put(str, str2);
    }

    /* JADX INFO: renamed from: eL */
    public final String m68675eL(String str) {
        return this.aSG.get(str);
    }
}
