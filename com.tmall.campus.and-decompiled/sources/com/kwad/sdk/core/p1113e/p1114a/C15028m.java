package com.kwad.sdk.core.p1113e.p1114a;

import android.content.Context;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.m */
/* JADX INFO: loaded from: classes5.dex */
public final class C15028m {
    private Context mContext;

    public C15028m(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        String str;
        Exception e;
        try {
            str = (String) C15024i.callMethod(C15024i.newInstance("com.android.id.impl.IdProviderImpl", new Object[0]), "getOAID", this.mContext);
        } catch (Exception e2) {
            str = "";
            e = e2;
        }
        try {
            C14994c.m68254i("XiaomiDeviceIDHelper", "getOAID oaid:" + str);
        } catch (Exception e3) {
            e = e3;
            C14994c.m68254i("XiaomiDeviceIDHelper", "getOAID fail");
            C14994c.printStackTraceOnly(e);
        }
        return str;
    }
}
