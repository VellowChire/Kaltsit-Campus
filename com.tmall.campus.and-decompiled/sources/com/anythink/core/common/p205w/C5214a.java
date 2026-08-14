package com.anythink.core.common.p205w;

import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATCustomLoadListenerExt;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p121h.C4672n;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.w.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5214a implements ATCustomLoadListenerExt {

    /* JADX INFO: renamed from: a */
    private static final String f17876a = "a";

    /* JADX INFO: renamed from: b */
    private final C4672n f17877b;

    /* JADX INFO: renamed from: c */
    private final String f17878c;

    /* JADX INFO: renamed from: d */
    private final Map<String, Object> f17879d;

    /* JADX INFO: renamed from: e */
    private final ATCustomLoadListener f17880e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f17881f = false;

    public C5214a(C4672n c4672n, String str, Map<String, Object> map, ATCustomLoadListener aTCustomLoadListener) {
        this.f17877b = c4672n;
        this.f17878c = str;
        this.f17880e = aTCustomLoadListener;
        this.f17879d = map;
    }

    /* JADX INFO: renamed from: a */
    private boolean m14778a() {
        Map<String, Object> map = this.f17879d;
        if (map == null) {
            return false;
        }
        try {
            Object obj = map.get("ad_s_reqf_mode");
            if (obj != null) {
                return obj.toString().equals("2");
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public void onAdDataLoaded() {
        ATCustomLoadListener aTCustomLoadListener = this.f17880e;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdDataLoaded();
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public void onAdCacheLoaded(BaseAd... baseAdArr) {
        if (this.f17881f) {
            return;
        }
        this.f17881f = true;
        ATCustomLoadListener aTCustomLoadListener = this.f17880e;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdCacheLoaded(baseAdArr);
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public void onAdLoadError(String str, String str2) {
        ATCustomLoadListener aTCustomLoadListener = this.f17880e;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdLoadError(str, str2);
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListenerExt
    public void onAdDataLoadedWithAds(BaseAd... baseAdArr) {
        ATCustomLoadListener aTCustomLoadListener = this.f17880e;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdDataLoaded();
        }
        if (m14778a()) {
            C4672n c4672n = this.f17877b;
            if (c4672n != null) {
                c4672n.m10254d();
            }
            onAdCacheLoaded(baseAdArr);
        }
    }
}
