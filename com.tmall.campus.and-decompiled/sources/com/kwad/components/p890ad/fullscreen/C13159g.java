package com.kwad.components.p890ad.fullscreen;

import android.app.Activity;
import androidx.annotation.NonNull;
import com.kwad.components.core.internal.api.InterfaceC13756a;
import com.kwad.components.core.video.C14010k;
import com.kwad.components.p890ad.C13025b;
import com.kwad.components.p890ad.p920i.C13166b;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.sdk.api.KsFullScreenVideoAd;
import com.kwad.sdk.api.KsVideoPlayConfig;
import com.kwad.sdk.commercial.convert.C14477c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13159g extends C13025b implements InterfaceC13756a, KsFullScreenVideoAd {

    /* JADX INFO: renamed from: jX */
    private C13142c f55787jX;

    public C13159g(@NonNull AdResultData adResultData) {
        super(adResultData);
        C13166b.m60111gd().m60115a(this);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void setFullScreenVideoAdInteractionListener(KsFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        if (this.f55787jX == null) {
            this.f55787jX = new C13142c() { // from class: com.kwad.components.ad.fullscreen.g.1
                @Override // com.kwad.components.p890ad.fullscreen.C13142c, com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                public final void onVideoPlayStart() {
                    super.onVideoPlayStart();
                    C13159g.this.f54965bz.m63938h(C13159g.this);
                }

                @Override // com.kwad.components.p890ad.fullscreen.C13142c, com.kwad.sdk.api.KsFullScreenVideoAd.FullScreenVideoAdInteractionListener
                public final void onPageDismiss() {
                    super.onPageDismiss();
                    C13159g.this.f54965bz.m63939i(C13159g.this);
                }
            };
        }
        this.f55787jX.m59982a(fullScreenVideoAdInteractionListener);
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final void showFullScreenVideoAd(Activity activity, KsVideoPlayConfig ksVideoPlayConfig) {
        if (activity == null || activity.isFinishing()) {
            C14994c.m68249e("KsFullScreenVideoAdControl", "showFullScreenVideoAd error, activity is null or finished");
            C13350d.m61355b(false, this.mAdTemplate, "illegal_activity");
            return;
        }
        C13350d.m61366h(false, this.mAdTemplate);
        C14477c.m66871cg(this.mAdTemplate);
        if (!C14969e.m68150KB() && !isAdEnable()) {
            C14994c.m68254i("KsFullScreenVideoAdControl", "isAdEnable is false");
            C13350d.m61355b(false, this.mAdTemplate, "cache_not_ready");
        } else {
            if (ksVideoPlayConfig == null) {
                ksVideoPlayConfig = new KsVideoPlayConfig.Builder().build();
            }
            KsFullScreenVideoActivityProxy.launch(activity, this.mAdResultData, ksVideoPlayConfig, this.f55787jX);
        }
    }

    @Override // com.kwad.sdk.api.KsFullScreenVideoAd
    public final boolean isAdEnable() {
        if (C15136e.m69184fe(this.mAdTemplate) >= 0) {
            return true;
        }
        return C14010k.m64915bh(this.mAdTemplate);
    }
}
