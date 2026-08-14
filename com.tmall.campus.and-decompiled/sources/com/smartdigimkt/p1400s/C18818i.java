package com.smartdigimkt.p1400s;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.p1371n1.C18302a;
import com.smartdigimkt.p1429w3.AbstractC19173a;
import com.smartdigimkt.sdk.api.format.myoffer.SDMMyOfferBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.s.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18818i extends AbstractC19173a {
    final /* synthetic */ SDMMyOfferBannerView this$0;
    final /* synthetic */ C18302a val$adCacheInfo;
    final /* synthetic */ Context val$context;
    final /* synthetic */ boolean val$isRefresh;

    public C18818i(SDMMyOfferBannerView sDMMyOfferBannerView, Context context, C18302a c18302a, boolean z) {
        this.this$0 = sDMMyOfferBannerView;
        this.val$context = context;
        this.val$adCacheInfo = c18302a;
        this.val$isRefresh = z;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public int getImpressionMinPercentageViewed() {
        return 50;
    }

    public int getImpressionMinTimeViewed() {
        return 0;
    }

    @Override // com.smartdigimkt.p1429w3.AbstractC19173a
    public void recordImpression(View view) {
        this.this$0.notifyBannerShow(this.val$context, this.val$adCacheInfo, this.val$isRefresh);
    }
}
