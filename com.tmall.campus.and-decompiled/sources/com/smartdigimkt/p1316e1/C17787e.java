package com.smartdigimkt.p1316e1;

import android.content.Context;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19060g0;
import com.smartdigimkt.p1419v.C19079y;
import com.smartdigimkt.sdk.api.IOfferClickHandler;

/* JADX INFO: renamed from: com.smartdigimkt.e1.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C17787e extends IOfferClickHandler {
    @Override // com.smartdigimkt.sdk.api.IOfferClickHandler
    public final boolean startDataFetchApp(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, String str) {
        C19079y c19079yM77982a = C19079y.m77982a();
        int iMo76847e = abstractC18074c.mo76847e();
        String str2 = abstractC18074c.f66765a;
        return AbstractC19070p.m77976a(context, c18016a, abstractC18074c, (C17632e) c19079yM77982a.f70325a.get(iMo76847e + str2), str, new C19060g0());
    }
}
