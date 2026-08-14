package com.anythink.network.p221ks;

import android.content.Context;
import android.view.View;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.kwad.sdk.api.KsFeedAd;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class KSATFeedAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    Context f19512a;

    /* JADX INFO: renamed from: b */
    KsFeedAd f19513b;

    /* JADX INFO: renamed from: c */
    View f19514c;

    /* JADX INFO: renamed from: com.anythink.network.ks.KSATFeedAd$a */
    public class C5412a implements KsFeedAd.AdInteractionListener {
        public C5412a() {
        }

        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
        public void onAdClicked() {
            KSATFeedAd.this.notifyAdClicked();
        }

        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
        public void onAdShow() {
            KSATInitManager.getInstance().m16376a(KSATFeedAd.this.getShowId(), new WeakReference(KSATFeedAd.this.f19513b));
            KSATFeedAd.this.notifyAdImpression();
        }

        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
        public void onDislikeClicked() {
            KSATFeedAd.this.notifyAdDislikeClick();
        }

        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
        public void onDownloadTipsDialogDismiss() {
        }

        @Override // com.kwad.sdk.api.KsFeedAd.AdInteractionListener
        public void onDownloadTipsDialogShow() {
        }
    }

    public KSATFeedAd(Context context, KsFeedAd ksFeedAd, boolean z) {
        this.f19512a = context.getApplicationContext();
        this.f19513b = ksFeedAd;
        m16362a(z);
    }

    /* JADX INFO: renamed from: a */
    private void m16362a(boolean z) {
        try {
            this.f19513b.setVideoSoundEnable(z);
            int i = this.f19513b.getInteractionType() == 1 ? 1 : 0;
            if (this.f19513b.getInteractionType() == 2) {
                i = 2;
            }
            setNetworkInfoMap(KSATInitManager.getInstance().m16373a(this.f19513b.getMediaExtraInfo(), (Map<String, Object>) null));
            setNativeInteractionType(i);
            if (this.f19513b.getMaterialType() == 1) {
                this.mAdSourceType = "1";
            } else if (this.f19513b.getMaterialType() == 3 || this.f19513b.getMaterialType() == 2) {
                this.mAdSourceType = "2";
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f19513b.setAdInteractionListener(new C5412a());
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void clear(View view) {
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        KsFeedAd ksFeedAd = this.f19513b;
        if (ksFeedAd != null) {
            ksFeedAd.setAdInteractionListener(null);
            this.f19513b = null;
        }
        this.f19512a = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        try {
            if (this.f19514c == null) {
                this.f19514c = this.f19513b.getFeedView(this.f19512a);
            }
            return this.f19514c;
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
