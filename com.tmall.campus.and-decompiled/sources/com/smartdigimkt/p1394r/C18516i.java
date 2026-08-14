package com.smartdigimkt.p1394r;

import android.content.Context;
import android.view.View;
import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1429w3.AbstractC19173a;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.r.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18516i extends AbstractC19173a {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ C17847a val$adCacheInfo;
    final /* synthetic */ Context val$context;
    final /* synthetic */ boolean val$isRefresh;

    public C18516i(SDMBannerView sDMBannerView, Context context, C17847a c17847a, boolean z) {
        this.this$0 = sDMBannerView;
        this.val$context = context;
        this.val$adCacheInfo = c17847a;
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
