package com.kwad.components.p890ad.reward;

import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13297i {

    /* JADX INFO: renamed from: tX */
    private Map<String, List<AdTemplate>> f56744tX;

    public /* synthetic */ C13297i(byte b) {
        this();
    }

    private C13297i() {
        this.f56744tX = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.i$a */
    public static class a {

        /* JADX INFO: renamed from: tY */
        private static final C13297i f56745tY = new C13297i(0);
    }

    /* JADX INFO: renamed from: hE */
    public static C13297i m61161hE() {
        return a.f56745tY;
    }

    /* JADX INFO: renamed from: I */
    public final void m61162I(String str) {
        this.f56744tX.remove(str);
    }
}
