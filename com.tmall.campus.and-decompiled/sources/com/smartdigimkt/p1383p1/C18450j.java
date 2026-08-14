package com.smartdigimkt.p1383p1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.p1.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C18450j implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68208a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18453m f68209b;

    public C18450j(C18453m c18453m, Context context) {
        this.f68209b = c18453m;
        this.f68208a = context;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        String string = obj != null ? obj.toString() : "";
        String str = this.f68209b.f68216a;
        string.getClass();
        if (!TextUtils.isEmpty(string)) {
            C18453m c18453m = this.f68209b;
            Context context = this.f68208a;
            String str2 = c18453m.f68219d;
            synchronized (c18453m) {
                c18453m.f68227l = str2;
                AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "omsdk_sdk_js_url", str2);
            }
            this.f68209b.f68220e = string;
            C18453m c18453m2 = this.f68209b;
            if (c18453m2.f68223h != null) {
                C19202e.m78157a().m78165c(new RunnableC18452l(c18453m2, "omsdk_sdk_js.txt", string));
            }
        }
        this.f68209b.f68224i = false;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        C18453m c18453m = this.f68209b;
        c18453m.f68228m = c18453m.f68219d;
        C18453m c18453m2 = this.f68209b;
        c18453m2.f68224i = false;
        String str2 = c18453m2.f68219d;
        String errorInfo = adError.getErrorInfo();
        C18240c c18240c = new C18240c("", "");
        c18240c.f67763a = "1004765";
        c18240c.f67774l = String.valueOf(1);
        c18240c.f67775m = str2;
        c18240c.f67776n = errorInfo;
        AbstractC19029h.m77931a(c18240c);
    }
}
