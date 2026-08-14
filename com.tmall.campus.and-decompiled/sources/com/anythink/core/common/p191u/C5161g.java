package com.anythink.core.common.p191u;

import com.anythink.core.api.BaseAd;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;

/* JADX INFO: renamed from: com.anythink.core.common.u.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5161g {
    /* JADX INFO: renamed from: a */
    public static void m14186a(String str, ATBaseAdAdapter aTBaseAdAdapter, BaseAd baseAd) {
        String str2;
        String string;
        try {
            String strM8338r = C4569s.m8182b().m8338r();
            String string2 = "null";
            if (aTBaseAdAdapter == null) {
                str2 = "null";
                string = str2;
            } else {
                String string3 = aTBaseAdAdapter.toString();
                C4672n trackingInfo = aTBaseAdAdapter.getTrackingInfo();
                if (trackingInfo == null) {
                    string = "null";
                } else {
                    string = trackingInfo.toString();
                }
                C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
                if (unitGroupInfo != null) {
                    string2 = unitGroupInfo.toString();
                }
                str2 = string2;
                string2 = string3;
            }
            String str3 = "format: " + str + " | adapter: " + string2 + " | tracking: " + string + " | unitGroupInfo: " + str2;
            if (baseAd != null) {
                str3 = str3 + " | baseAd: " + baseAd.toString();
            }
            C5160f.m14180b("Empty ATAdInfo", str3, strM8338r);
        } catch (Throwable unused) {
        }
    }
}
