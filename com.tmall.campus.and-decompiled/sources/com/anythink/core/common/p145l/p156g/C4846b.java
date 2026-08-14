package com.anythink.core.common.p145l.p156g;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingListenerExt;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;

/* JADX INFO: renamed from: com.anythink.core.common.l.g.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4846b implements ATBiddingListenerExt {

    /* JADX INFO: renamed from: a */
    private final ATBiddingListener f14817a;

    /* JADX INFO: renamed from: b */
    private final C4835b f14818b;

    public C4846b(ATBiddingListener aTBiddingListener, C4835b c4835b) {
        this.f14817a = aTBiddingListener;
        this.f14818b = c4835b;
    }

    @Override // com.anythink.core.api.ATBiddingListener
    public final void onC2SBidResult(ATBiddingResult aTBiddingResult) {
        ATBiddingListener aTBiddingListener = this.f14817a;
        if (aTBiddingListener != null) {
            aTBiddingListener.onC2SBidResult(aTBiddingResult);
        }
    }

    @Override // com.anythink.core.api.ATBiddingListener
    public final void onC2SBiddingResultWithCache(final ATBiddingResult aTBiddingResult, final BaseAd baseAd) {
        C4835b c4835b;
        if (!aTBiddingResult.isSuccessWithUseType() || (c4835b = this.f14818b) == null || !c4835b.m11505l()) {
            ATBiddingListener aTBiddingListener = this.f14817a;
            if (aTBiddingListener != null) {
                aTBiddingListener.onC2SBiddingResultWithCache(aTBiddingResult, baseAd);
                return;
            }
            return;
        }
        if (baseAd != null) {
            boolean zEquals = String.valueOf(this.f14818b.m11498e()).equals("2") ? ((String) this.f14818b.m11491a("size", "")).equals(AbstractC4683y.f13664c) : true;
            this.f14818b.m11494a(baseAd.getNetworkInfoMap());
            if (TextUtils.isEmpty(baseAd.getMainImageUrl()) && baseAd.getAdMediaView(new Object[0]) == null && zEquals) {
                ATBiddingListener aTBiddingListener2 = this.f14817a;
                if (aTBiddingListener2 != null) {
                    aTBiddingListener2.onC2SBiddingResultWithCache(ATBiddingResult.fail("load fail with no main image."), null);
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(baseAd.getMainImageUrl())) {
                ATBiddingListener aTBiddingListener3 = this.f14817a;
                if (aTBiddingListener3 != null) {
                    aTBiddingListener3.onC2SBiddingResultWithCache(aTBiddingResult, new C4848d(baseAd, this.f14818b.m11492a()));
                    return;
                }
                return;
            }
            C5089b.m13499a(C4569s.m8182b().m8317g()).m13513a(new C5095e(2, baseAd.getMainImageUrl()), 0, 0, new C5089b.a() { // from class: com.anythink.core.common.l.g.b.1
                @Override // com.anythink.core.common.res.C5089b.a
                public final void onSuccess(String str, Bitmap bitmap) {
                    if (!TextUtils.equals(str, baseAd.getMainImageUrl()) || C4846b.this.f14817a == null) {
                        return;
                    }
                    C4846b.this.f14817a.onC2SBiddingResultWithCache(aTBiddingResult, new C4848d(baseAd, C4846b.this.f14818b.m11492a()));
                }

                @Override // com.anythink.core.common.res.C5089b.a
                public final void onFail(String str, String str2) {
                    if (C4846b.this.f14817a != null) {
                        C4846b.this.f14817a.onC2SBiddingResultWithCache(ATBiddingResult.fail("load image failed: ".concat(String.valueOf(str2))), null);
                    }
                }
            });
            return;
        }
        ATBiddingListener aTBiddingListener4 = this.f14817a;
        if (aTBiddingListener4 != null) {
            aTBiddingListener4.onC2SBiddingResultWithCache(ATBiddingResult.fail("load fail with no adObject"), null);
        }
    }

    @Override // com.anythink.core.api.ATBiddingListenerExt
    public final void onC2SBiddingResultWithData(ATBiddingResult aTBiddingResult, BaseAd baseAd) {
        ATBiddingListener aTBiddingListener = this.f14817a;
        if (aTBiddingListener instanceof ATBiddingListenerExt) {
            ((ATBiddingListenerExt) aTBiddingListener).onC2SBiddingResultWithData(aTBiddingResult, baseAd);
        }
    }
}
