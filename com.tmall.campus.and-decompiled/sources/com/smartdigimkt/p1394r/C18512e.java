package com.smartdigimkt.p1394r;

import com.smartdigimkt.p1292a5.InterfaceC17498h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.sdk.api.format.SDMBannerView;

/* JADX INFO: renamed from: com.smartdigimkt.r.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18512e implements InterfaceC17498h {
    final /* synthetic */ SDMBannerView this$0;

    public C18512e(SDMBannerView sDMBannerView) {
        this.this$0 = sDMBannerView;
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerClicked() {
        this.this$0.onAdStatus("click", "success");
        C19202e.m78157a().m78162a(new RunnableC18507a(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerClose() {
        this.this$0.onAdStatus("close", "success");
        C19202e.m78157a().m78162a(new RunnableC18510c(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onBannerShow(boolean z) {
        this.this$0.onAdStatus("impression", "success");
        C19202e.m78157a().m78162a(new RunnableC18509b(this));
    }

    @Override // com.smartdigimkt.p1292a5.InterfaceC17498h
    public void onDeeplinkCallback(boolean z) {
        this.this$0.onAdStatus("deeplink", z ? "success" : "fail");
        C19202e.m78157a().m78162a(new RunnableC18511d(this, z));
    }
}
