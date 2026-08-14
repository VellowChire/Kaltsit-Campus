package com.anythink.network.p221ks;

import android.content.Context;
import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.kwad.sdk.api.KsDrawAd;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATDrawAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    Context f19507a;

    /* JADX INFO: renamed from: b */
    KsDrawAd f19508b;

    /* JADX INFO: renamed from: c */
    View f19509c;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATDrawAd$a */
    public class C5411a implements KsDrawAd.AdInteractionListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ KsDrawAd f19510a;

        public C5411a(KsDrawAd ksDrawAd) {
            this.f19510a = ksDrawAd;
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onAdClicked() {
            KSATDrawAd.this.notifyAdClicked();
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onAdShow() {
            KSATInitManager.getInstance().m16376a(KSATDrawAd.this.getShowId(), new WeakReference(this.f19510a));
            KSATDrawAd.this.notifyAdImpression();
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onVideoPlayEnd() {
            KSATDrawAd.this.notifyAdVideoEnd();
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onVideoPlayError() {
            KSATDrawAd.this.notifyAdVideoVideoPlayFail("", "KS Native Video Play Error");
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onVideoPlayPause() {
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onVideoPlayResume() {
        }

        @Override // com.kwad.sdk.api.KsDrawAd.AdInteractionListener
        public void onVideoPlayStart() {
            KSATDrawAd.this.notifyAdVideoStart();
        }
    }

    public KSATDrawAd(Context context, KsDrawAd ksDrawAd, boolean z) {
        this.f19507a = context;
        this.f19508b = ksDrawAd;
        if (ksDrawAd != null) {
            i = ksDrawAd.getInteractionType() == 2 ? 2 : ksDrawAd.getInteractionType() == 1 ? 1 : 0;
            setNetworkInfoMap(KSATInitManager.getInstance().m16373a(ksDrawAd.getMediaExtraInfo(), (Map<String, Object>) null));
        }
        setNativeInteractionType(i);
        if (ksDrawAd != null) {
            ksDrawAd.setVideoSoundEnable(z);
            ksDrawAd.setAdInteractionListener(new C5411a(ksDrawAd));
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        KsDrawAd ksDrawAd = this.f19508b;
        if (ksDrawAd != null) {
            ksDrawAd.setAdInteractionListener(null);
            this.f19508b = null;
        }
        this.f19507a = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        try {
            if (this.f19509c == null) {
                this.f19509c = this.f19508b.getDrawView(this.f19507a);
            }
            return this.f19509c;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }
}
