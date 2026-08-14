package com.anythink.network.meishu;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.meishu.sdk.core.loader.InteractionListener;
import com.meishu.sdk.core.p1175ad.draw.DrawAd;
import com.meishu.sdk.core.p1175ad.draw.IDrawAd;

/* JADX INFO: loaded from: classes2.dex */
public class MsATDrawAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19717a = MsATDrawAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    Context f19718b;

    /* JADX INFO: renamed from: c */
    IDrawAd f19719c;

    /* JADX INFO: renamed from: d */
    FrameLayout f19720d;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATDrawAd$a */
    public class C5453a implements InteractionListener {
        public C5453a() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            Log.i(MsATDrawAd.this.f19717a, "onAdClicked()");
            MsATDrawAd.this.notifyAdClicked();
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            Log.i(MsATDrawAd.this.f19717a, "onAdClosed()");
            MsATDrawAd.this.notifyAdDislikeClick();
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            Log.i(MsATDrawAd.this.f19717a, "onAdExposure()");
            MsATDrawAd.this.notifyAdImpression();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATDrawAd$b */
    public class C5454b implements DrawAd.IDrawVideoListener {
        public C5454b() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void onClickRetry() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void onProgressUpdate(long j, long j2) {
            try {
                MsATDrawAd.this.notifyAdVideoPlayProgress((int) (j / j2));
            } catch (Exception unused) {
            }
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void onVideoError(int i, int i2) {
            MsATDrawAd.this.notifyAdVideoVideoPlayFail(String.valueOf(i), String.valueOf(i2));
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void onVideoLoad() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void pauseBtnClick() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void playCompletion() {
            MsATDrawAd.this.notifyAdVideoEnd();
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void playError() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void playPause() {
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void playRenderingStart() {
            MsATDrawAd.this.notifyAdVideoStart();
        }

        @Override // com.meishu.sdk.core.ad.draw.DrawAd.IDrawVideoListener
        public void playResume() {
        }
    }

    public MsATDrawAd(Context context, IDrawAd iDrawAd) {
        this.f19718b = context;
        this.f19719c = iDrawAd;
        m16566a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        IDrawAd iDrawAd = this.f19719c;
        if (iDrawAd != null) {
            iDrawAd.destroy();
            this.f19719c = null;
        }
        this.f19718b = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (this.f19719c == null) {
            return null;
        }
        if (this.f19720d == null) {
            FrameLayout frameLayout = new FrameLayout(this.f19718b);
            this.f19720d = frameLayout;
            this.f19719c.showAd(frameLayout);
        }
        return this.f19720d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
    }

    /* JADX INFO: renamed from: a */
    private void m16566a() {
        try {
            setNativeInteractionType(this.f19719c.getInteractionType() == 1 ? 1 : this.f19719c.getInteractionType() == 0 ? 2 : 0);
            int imageMode = this.f19719c.getImageMode();
            if (imageMode == 2) {
                this.mAdSourceType = "1";
            } else if (imageMode == 1 || imageMode == 12 || imageMode == 11 || imageMode == 13) {
                this.mAdSourceType = "2";
            }
            this.f19719c.setInteractionListener(new C5453a());
            this.f19719c.setOnDrawVideoListener(new C5454b());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
