package com.ubix.ssp.p1504ad.p1508d;

import android.view.View;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.express.NativeExpressAd;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressInteractionListener;
import com.ubix.ssp.open.nativee.express.UBiXNativeExpressVideoListener;
import com.ubix.ssp.p1504ad.p1569i.C23433d;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.j */
/* JADX INFO: loaded from: classes7.dex */
public class C23166j implements NativeExpressAd {

    /* JADX INFO: renamed from: a */
    private C23433d f71922a;

    /* JADX INFO: renamed from: b */
    private long f71923b;

    /* JADX INFO: renamed from: c */
    private int f71924c;

    /* JADX INFO: renamed from: d */
    private NativeAd f71925d;

    /* JADX INFO: renamed from: e */
    private boolean f71926e;

    /* JADX INFO: renamed from: f */
    private long f71927f;

    /* JADX INFO: renamed from: a */
    public void m79016a(int i) {
        this.f71924c = i;
    }

    /* JADX INFO: renamed from: a */
    public void m79017a(long j) {
        this.f71923b = j;
    }

    /* JADX INFO: renamed from: a */
    public void m79018a(C23433d c23433d) {
        this.f71922a = c23433d;
    }

    /* JADX INFO: renamed from: a */
    public void m79019a(NativeAd nativeAd) {
        this.f71925d = nativeAd;
    }

    /* JADX INFO: renamed from: a */
    public void m79020a(boolean z) {
        this.f71926e = z;
    }

    /* JADX INFO: renamed from: b */
    public void m79021b(long j) {
        this.f71927f = j;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public void destroy() {
        C23433d c23433d = this.f71922a;
        if (c23433d != null) {
            c23433d.m80721a(this.f71925d);
        }
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    @Deprecated
    public int getAdType() {
        return this.f71924c;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public int getCreativeType() {
        return this.f71924c;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public View getNativeExpressView() {
        return this.f71922a.m80728b(this.f71925d);
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public ParamsReview getParamsReview() {
        return this.f71922a.m80731c(this.f71925d);
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public long getPrice() {
        return this.f71923b;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public long getVideoDuration() {
        return this.f71927f;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public boolean isValid() {
        C23433d c23433d = this.f71922a;
        if (c23433d != null) {
            return c23433d.m80732d(this.f71925d);
        }
        return false;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public boolean isVideoAd() {
        return this.f71926e;
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        C23433d c23433d;
        if (uBiXAdLossInfo == null || (c23433d = this.f71922a) == null) {
            return;
        }
        c23433d.m80725a(this.f71925d, uBiXAdLossInfo.getInfo());
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public void renderExpressNativeAd(UBiXNativeExpressInteractionListener uBiXNativeExpressInteractionListener) {
        this.f71922a.m80723a(this.f71925d, uBiXNativeExpressInteractionListener);
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public void setNativeExpressVideoListener(UBiXNativeExpressVideoListener uBiXNativeExpressVideoListener) {
        this.f71922a.m80724a(this.f71925d, uBiXNativeExpressVideoListener);
    }

    @Override // com.ubix.ssp.open.nativee.express.NativeExpressAd
    public void winNotice(long j) {
        C23433d c23433d = this.f71922a;
        if (c23433d != null) {
            c23433d.m80722a(this.f71925d, j);
        }
    }
}
