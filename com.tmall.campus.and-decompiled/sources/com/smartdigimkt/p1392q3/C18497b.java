package com.smartdigimkt.p1392q3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import com.smartdigimkt.p1448z4.AbstractC19306a;
import java.io.File;

/* JADX INFO: renamed from: com.smartdigimkt.q3.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18497b implements InterfaceC18504i {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC18498c f68348a;

    public C18497b(RunnableC18498c runnableC18498c) {
        this.f68348a = runnableC18498c;
    }

    @Override // com.smartdigimkt.p1392q3.InterfaceC18504i
    /* JADX INFO: renamed from: a */
    public final void mo77491a(C18480o c18480o) {
        C18499d c18499d = this.f68348a.f68350b;
        String str = c18499d.f68352a;
        String str2 = c18480o.f68316b;
        c18499d.f68354c.set(false);
        String strM78314b = AbstractC19245i.m78314b(c18480o.f68316b);
        String strM77471b = C18479n.m77464a().m77471b(5, strM78314b);
        String strM77471b2 = C18479n.m77464a().m77471b(6, strM78314b);
        File file = new File(strM77471b2);
        if (file.exists()) {
            file.delete();
        }
        if (AbstractC19306a.m78410a(strM77471b, strM77471b2) != 0) {
            String str3 = this.f68348a.f68350b.f68352a;
            return;
        }
        if (TextUtils.isEmpty(C18479n.m77464a().m77472b(c18480o.f68316b))) {
            String str4 = this.f68348a.f68350b.f68352a;
            return;
        }
        RunnableC18498c runnableC18498c = this.f68348a;
        C18499d c18499d2 = runnableC18498c.f68350b;
        String str5 = c18499d2.f68352a;
        String str6 = c18480o.f68316b;
        Context context = runnableC18498c.f68349a;
        synchronized (c18499d2) {
            c18499d2.f68353b = str6;
            AbstractC19261y.m78365a(context, "sdm_adx_rp_sdk", "app_default_h5_zip_url", str6);
        }
    }

    @Override // com.smartdigimkt.p1392q3.InterfaceC18504i
    /* JADX INFO: renamed from: a */
    public final void mo77492a(C18480o c18480o, String str) {
        C18499d c18499d = this.f68348a.f68350b;
        String str2 = c18499d.f68352a;
        String str3 = c18480o.f68316b;
        c18499d.f68354c.set(false);
    }
}
