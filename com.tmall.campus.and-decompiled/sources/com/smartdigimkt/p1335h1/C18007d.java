package com.smartdigimkt.p1335h1;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1341i1.AbstractC18055t;
import com.smartdigimkt.p1341i1.C18056u;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1359l1.C18180q;
import com.smartdigimkt.sdk.api.business.express.IExpressComponent;
import java.util.Map;

/* JADX INFO: renamed from: com.smartdigimkt.h1.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18007d implements InterfaceC18008e {

    /* JADX INFO: renamed from: a */
    public final IExpressComponent f66581a;

    public C18007d(IExpressComponent iExpressComponent) {
        this.f66581a = iExpressComponent;
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final void mo77022a(C18180q c18180q) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            iExpressComponent.setListener(c18180q);
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: b */
    public final void mo77023b(Activity activity, Map map, String str, String str2, String str3) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            iExpressComponent.showInterstitial(activity, map, str3, str2);
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    public final void destroy() {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            iExpressComponent.destroy();
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    public final boolean isAdReady() {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            return iExpressComponent.isReady();
        }
        return false;
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final void mo77020a(Activity activity, Map map, String str, String str2, String str3) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            iExpressComponent.showRewardedVideo(activity, map, str3, str2);
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final void mo77021a(ViewGroup viewGroup, Map map, boolean z) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            iExpressComponent.showSplash(viewGroup, map);
        }
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final View mo77018a(Context context) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent == null) {
            return null;
        }
        iExpressComponent.registerBannerListener();
        return this.f66581a.getBannerView();
    }

    @Override // com.smartdigimkt.p1335h1.InterfaceC18008e
    /* JADX INFO: renamed from: a */
    public final AbstractC18055t mo77019a(Context context, AbstractC18079h abstractC18079h, C18016a c18016a, boolean z) {
        IExpressComponent iExpressComponent = this.f66581a;
        if (iExpressComponent != null) {
            return new C18056u(context, abstractC18079h, c18016a, iExpressComponent, z);
        }
        return null;
    }
}
