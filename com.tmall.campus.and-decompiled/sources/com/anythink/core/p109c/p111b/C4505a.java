package com.anythink.core.p109c.p111b;

import android.os.SystemClock;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingListenerExt;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p121h.C4672n;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.c.b.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4505a implements ATBiddingListenerExt {

    /* JADX INFO: renamed from: a */
    private static final String f10779a = "a";

    /* JADX INFO: renamed from: b */
    private final C4672n f10780b;

    /* JADX INFO: renamed from: c */
    private final String f10781c;

    /* JADX INFO: renamed from: d */
    private final Map<String, Object> f10782d;

    /* JADX INFO: renamed from: e */
    private final ATBiddingListener f10783e;

    /* JADX INFO: renamed from: f */
    private volatile boolean f10784f = false;

    public C4505a(C4672n c4672n, String str, Map<String, Object> map, ATBiddingListener aTBiddingListener) {
        this.f10780b = c4672n;
        this.f10781c = str;
        this.f10782d = map;
        this.f10783e = aTBiddingListener;
    }

    /* JADX INFO: renamed from: a */
    private boolean m7623a() {
        Map<String, Object> map = this.f10782d;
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

    @Override // com.anythink.core.api.ATBiddingListener
    public void onC2SBidResult(ATBiddingResult aTBiddingResult) {
        ATBiddingListener aTBiddingListener = this.f10783e;
        if (aTBiddingListener != null) {
            aTBiddingListener.onC2SBidResult(aTBiddingResult);
        }
    }

    @Override // com.anythink.core.api.ATBiddingListener
    public void onC2SBiddingResultWithCache(ATBiddingResult aTBiddingResult, BaseAd baseAd) {
        if (this.f10784f) {
            return;
        }
        this.f10784f = true;
        ATBiddingListener aTBiddingListener = this.f10783e;
        if (aTBiddingListener != null) {
            aTBiddingListener.onC2SBiddingResultWithCache(aTBiddingResult, baseAd);
        }
    }

    @Override // com.anythink.core.api.ATBiddingListenerExt
    public void onC2SBiddingResultWithData(ATBiddingResult aTBiddingResult, BaseAd baseAd) {
        C4672n c4672n = this.f10780b;
        if (c4672n != null) {
            c4672n.m10355y(System.currentTimeMillis());
            this.f10780b.m10300l(SystemClock.elapsedRealtime());
        }
        if (m7623a()) {
            C4672n c4672n2 = this.f10780b;
            if (c4672n2 != null) {
                c4672n2.m10254d();
            }
            onC2SBiddingResultWithCache(aTBiddingResult, baseAd);
        }
    }
}
