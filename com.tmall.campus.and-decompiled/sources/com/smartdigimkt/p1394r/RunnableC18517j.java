package com.smartdigimkt.p1394r;

import com.smartdigimkt.p1323f1.C17847a;
import com.smartdigimkt.p1417u3.C19025d;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.r.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18517j implements Runnable {
    final /* synthetic */ SDMBannerView this$0;
    final /* synthetic */ C17847a val$adCacheInfo;

    public RunnableC18517j(SDMBannerView sDMBannerView, C17847a c17847a) {
        this.this$0 = sDMBannerView;
        this.val$adCacheInfo = c17847a;
    }

    @Override // java.lang.Runnable
    public void run() {
        C17847a c17847a = this.val$adCacheInfo;
        if (c17847a != null) {
            c17847a.m76832c();
        }
        C19025d.m77907a(C19229g.m78213f().m78225d()).m77909a(13, this.val$adCacheInfo.f66037l);
    }
}
