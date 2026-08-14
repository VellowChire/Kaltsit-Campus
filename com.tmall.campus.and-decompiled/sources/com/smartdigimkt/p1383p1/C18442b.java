package com.smartdigimkt.p1383p1;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1338h4.InterfaceC18021b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.sdk.api.AdError;

/* JADX INFO: renamed from: com.smartdigimkt.p1.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18442b implements InterfaceC18021b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Context f68179a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18444d f68180b;

    public C18442b(C18444d c18444d, Context context) {
        this.f68180b = c18444d;
        this.f68179a = context;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76494a(int i) {
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76495a(int i, Object obj) {
        String string = obj != null ? obj.toString() : "";
        String str = this.f68180b.f68185a;
        string.getClass();
        if (!TextUtils.isEmpty(string)) {
            C18444d c18444d = this.f68180b;
            Context context = this.f68179a;
            String str2 = c18444d.f68187c;
            synchronized (c18444d) {
                c18444d.f68192h = str2;
                AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "adx_optional_res_url", str2);
            }
            C18444d c18444d2 = this.f68180b;
            c18444d2.f68191g = c18444d2.m77411a(string);
            C18444d c18444d3 = this.f68180b;
            if (c18444d3.f68188d != null) {
                C19202e.m78157a().m78165c(new RunnableC18443c(c18444d3, string));
            }
        }
        this.f68180b.f68189e = false;
    }

    @Override // com.smartdigimkt.p1338h4.InterfaceC18021b
    /* JADX INFO: renamed from: a */
    public final void mo76496a(int i, String str, AdError adError) {
        C18444d c18444d = this.f68180b;
        String str2 = c18444d.f68187c;
        c18444d.f68193i = str2;
        c18444d.f68189e = false;
        String errorInfo = adError.getErrorInfo();
        C18240c c18240c = new C18240c("", "");
        c18240c.f67763a = "1004765";
        c18240c.f67774l = String.valueOf(3);
        c18240c.f67775m = str2;
        c18240c.f67776n = errorInfo;
        AbstractC19029h.m77931a(c18240c);
    }
}
