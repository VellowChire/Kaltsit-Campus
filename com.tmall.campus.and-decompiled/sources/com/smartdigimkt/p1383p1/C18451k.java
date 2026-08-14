package com.smartdigimkt.p1383p1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.p1.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18451k implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68210a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18453m f68211b;

    public C18451k(C18453m c18453m, Context context) {
        this.f68211b = c18453m;
        this.f68210a = context;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        String string = obj != null ? obj.toString() : "";
        String str = this.f68211b.f68216a;
        string.getClass();
        if (!TextUtils.isEmpty(string)) {
            C18453m c18453m = this.f68211b;
            Context context = this.f68210a;
            String str2 = c18453m.f68221f;
            synchronized (c18453m) {
                c18453m.f68229n = str2;
                AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "omsdk_webview_injection_content_url", str2);
            }
            this.f68211b.f68222g = string;
            C18453m c18453m2 = this.f68211b;
            if (c18453m2.f68223h != null) {
                C19202e.m78157a().m78165c(new RunnableC18452l(c18453m2, "omsdk_webview_injection_content.txt", string));
            }
        }
        this.f68211b.f68225j = false;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        C18453m c18453m = this.f68211b;
        c18453m.f68230o = c18453m.f68221f;
        C18453m c18453m2 = this.f68211b;
        c18453m2.f68225j = false;
        String str2 = c18453m2.f68221f;
        String errorInfo = adError.getErrorInfo();
        C18240c c18240c = new C18240c("", "");
        c18240c.f67763a = "1004765";
        c18240c.f67774l = String.valueOf(2);
        c18240c.f67775m = str2;
        c18240c.f67776n = errorInfo;
        AbstractC19029h.m77931a(c18240c);
    }
}
