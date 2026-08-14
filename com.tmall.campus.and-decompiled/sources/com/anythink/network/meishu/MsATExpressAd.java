package com.anythink.network.meishu;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.anythink.nativead.api.ATNativePrepareInfo;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdData;
import com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class MsATExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    private final String f19723a = MsATExpressAd.class.getSimpleName();

    /* JADX INFO: renamed from: b */
    Context f19724b;

    /* JADX INFO: renamed from: c */
    RecyclerAdData f19725c;

    /* JADX INFO: renamed from: d */
    private final FrameLayout f19726d;

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATExpressAd$a */
    public class C5455a implements ExpressMediaListener {
        public C5455a() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoCompleted() {
            MsATExpressAd.this.notifyAdVideoEnd();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoError(int i, String str) {
            MsATExpressAd.this.notifyAdVideoVideoPlayFail(String.valueOf(i), str);
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoLoaded() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoPause() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoResume() {
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.ExpressMediaListener
        public void onVideoStart() {
            MsATExpressAd.this.notifyAdVideoStart();
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.meishu.MsATExpressAd$b */
    public class C5456b implements RecylcerAdInteractionListener {
        public C5456b() {
        }

        @Override // com.meishu.sdk.core.loader.InteractionListener
        public void onAdClicked() {
            Log.i(MsATExpressAd.this.f19723a, "onAdClicked()");
            MsATExpressAd.this.notifyAdClicked();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdClosed() {
            Log.i(MsATExpressAd.this.f19723a, "onAdClosed()");
            MsATExpressAd.this.notifyAdDislikeClick();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener, com.meishu.sdk.core.loader.InteractionListener
        public void onAdExposure() {
            Log.i(MsATExpressAd.this.f19723a, "onAdExposure()");
            MsATExpressAd.this.notifyAdImpression();
        }

        @Override // com.meishu.sdk.core.p1175ad.recycler.RecylcerAdInteractionListener
        public void onAdRenderFailed() {
            Log.i(MsATExpressAd.this.f19723a, "onAdRenderFailed()");
        }
    }

    public MsATExpressAd(Context context, RecyclerAdData recyclerAdData) {
        this.f19724b = context.getApplicationContext();
        this.f19725c = recyclerAdData;
        this.f19726d = new FrameLayout(context);
        m16568a();
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        RecyclerAdData recyclerAdData = this.f19725c;
        if (recyclerAdData != null) {
            recyclerAdData.destroy();
            this.f19725c = null;
        }
        this.f19724b = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        return this.f19726d;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a
    public void prepare(View view, ATNativePrepareInfo aTNativePrepareInfo) {
        if (this.f19725c != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f19726d);
            this.f19725c.bindAdToView(this.f19724b, this.f19726d, arrayList, new C5456b());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16568a() {
        try {
            setNativeInteractionType(this.f19725c.getInteractionType() == 1 ? 1 : this.f19725c.getInteractionType() == 0 ? 2 : 0);
            int adPatternType = this.f19725c.getAdPatternType();
            if (adPatternType == 2) {
                this.mAdSourceType = "1";
            } else if (adPatternType == 1 || adPatternType == 12 || adPatternType == 11 || adPatternType == 13) {
                this.mAdSourceType = "2";
            }
            this.f19725c.setExpressMediaListener(new C5455a());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
