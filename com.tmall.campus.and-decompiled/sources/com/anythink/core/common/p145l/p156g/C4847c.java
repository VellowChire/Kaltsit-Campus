package com.anythink.core.common.p145l.p156g;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATCustomLoadListenerExt;
import com.anythink.core.api.BaseAd;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.res.C5089b;
import com.anythink.core.common.res.C5095e;

/* JADX INFO: renamed from: com.anythink.core.common.l.g.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4847c implements ATCustomLoadListenerExt {

    /* JADX INFO: renamed from: a */
    private final ATCustomLoadListener f14822a;

    /* JADX INFO: renamed from: b */
    private final C4835b f14823b;

    public C4847c(ATCustomLoadListener aTCustomLoadListener, C4835b c4835b) {
        this.f14823b = c4835b;
        this.f14822a = aTCustomLoadListener;
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public final void onAdDataLoaded() {
        ATCustomLoadListener aTCustomLoadListener = this.f14822a;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdDataLoaded();
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public final void onAdCacheLoaded(BaseAd... baseAdArr) {
        final BaseAd baseAd;
        C4835b c4835b = this.f14823b;
        if (c4835b != null && c4835b.m11505l()) {
            if (baseAdArr != null && baseAdArr.length > 0 && (baseAd = baseAdArr[0]) != null) {
                this.f14823b.m11494a(baseAd.getNetworkInfoMap());
                boolean zEquals = String.valueOf(this.f14823b.m11498e()).equals("2") ? ((String) this.f14823b.m11491a("size", "")).equals(AbstractC4683y.f13664c) : true;
                if (TextUtils.isEmpty(baseAd.getMainImageUrl()) && baseAd.getAdMediaView(new Object[0]) == null && zEquals) {
                    ATCustomLoadListener aTCustomLoadListener = this.f14822a;
                    if (aTCustomLoadListener != null) {
                        aTCustomLoadListener.onAdLoadError("10012", "load fail with no main image.");
                        return;
                    }
                    return;
                }
                if (TextUtils.isEmpty(baseAd.getMainImageUrl())) {
                    this.f14822a.onAdCacheLoaded(new C4848d(baseAd, this.f14823b.m11492a()));
                    return;
                } else if (baseAd.getAdMediaView(new Object[0]) == null) {
                    C5089b.m13499a(C4569s.m8182b().m8317g()).m13513a(new C5095e(2, baseAd.getMainImageUrl()), 0, 0, new C5089b.a() { // from class: com.anythink.core.common.l.g.c.1
                        @Override // com.anythink.core.common.res.C5089b.a
                        public final void onSuccess(String str, Bitmap bitmap) {
                            if (!TextUtils.equals(str, baseAd.getMainImageUrl()) || C4847c.this.f14822a == null) {
                                return;
                            }
                            C4847c.this.f14822a.onAdCacheLoaded(new C4848d(baseAd, C4847c.this.f14823b.m11492a()));
                        }

                        @Override // com.anythink.core.common.res.C5089b.a
                        public final void onFail(String str, String str2) {
                            if (C4847c.this.f14822a != null) {
                                C4847c.this.f14822a.onAdLoadError("10011", "load image fail:".concat(String.valueOf(str2)));
                            }
                        }
                    });
                    return;
                } else {
                    this.f14822a.onAdCacheLoaded(new C4848d(baseAd, this.f14823b.m11492a()));
                    return;
                }
            }
            ATCustomLoadListener aTCustomLoadListener2 = this.f14822a;
            if (aTCustomLoadListener2 != null) {
                aTCustomLoadListener2.onAdLoadError("10011", "load fail with no adObject");
                return;
            }
            return;
        }
        ATCustomLoadListener aTCustomLoadListener3 = this.f14822a;
        if (aTCustomLoadListener3 != null) {
            aTCustomLoadListener3.onAdCacheLoaded(new BaseAd[0]);
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListener
    public final void onAdLoadError(String str, String str2) {
        ATCustomLoadListener aTCustomLoadListener = this.f14822a;
        if (aTCustomLoadListener != null) {
            aTCustomLoadListener.onAdLoadError(str, str2);
        }
    }

    @Override // com.anythink.core.api.ATCustomLoadListenerExt
    public final void onAdDataLoadedWithAds(BaseAd... baseAdArr) {
        ATCustomLoadListener aTCustomLoadListener = this.f14822a;
        if (aTCustomLoadListener instanceof ATCustomLoadListenerExt) {
            ((ATCustomLoadListenerExt) aTCustomLoadListener).onAdDataLoadedWithAds(baseAdArr);
        }
    }
}
