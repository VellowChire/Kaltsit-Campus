package com.anythink.core.common;

import android.text.TextUtils;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.appsflyer.AppsFlyerLib;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.p */
/* JADX INFO: loaded from: classes2.dex */
public class C5066p {

    /* JADX INFO: renamed from: c */
    private static volatile C5066p f16709c;

    /* JADX INFO: renamed from: a */
    private final String f16710a = "1";

    /* JADX INFO: renamed from: b */
    private final String f16711b = "2";

    private C5066p() {
    }

    /* JADX INFO: renamed from: a */
    public static C5066p m13317a() {
        if (f16709c == null) {
            synchronized (C5066p.class) {
                try {
                    if (f16709c == null) {
                        f16709c = new C5066p();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16709c;
    }

    /* JADX INFO: renamed from: a */
    public static void m13318a(C4672n c4672n) {
        if (c4672n == null) {
            return;
        }
        try {
            C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(c4672n.m9532aO());
            if (c5273lM15749a != null) {
                String strM15622X = c5273lM15749a.m15622X();
                if (TextUtils.isEmpty(strM15622X)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(strM15622X);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("1");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("token");
                    if (!TextUtils.isEmpty(strOptString)) {
                        String strM10131D = c4672n.m10131D();
                        double dM10148L = c4672n.m10148L() / 1000.0d;
                        String strM10357z = c4672n.m10357z();
                        try {
                            AdjustEvent adjustEvent = new AdjustEvent(strOptString);
                            adjustEvent.setRevenue(dM10148L, strM10131D);
                            adjustEvent.setOrderId(strM10357z);
                            Adjust.trackEvent(adjustEvent);
                        } catch (Throwable unused) {
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("2");
                if (jSONObjectOptJSONObject2 != null) {
                    int iOptInt = jSONObjectOptJSONObject2.optInt("rtye");
                    HashMap map = new HashMap();
                    map.put("af_order_id", c4672n.m10357z());
                    map.put("af_content_id", c4672n.m9532aO());
                    map.put("af_content_type", c4672n.m9534aQ());
                    map.put("af_revenue", Double.valueOf(iOptInt == 2 ? c4672n.m10148L() : c4672n.m10148L() / 1000.0d));
                    map.put("af_currency", C4559i.k.f11437a);
                    AppsFlyerLib.getInstance().trackEvent(C4569s.m8182b().m8317g(), "af_ad_view", map);
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13319a(String str, double d, String str2, String str3) {
        try {
            AdjustEvent adjustEvent = new AdjustEvent(str);
            adjustEvent.setRevenue(d, str2);
            adjustEvent.setOrderId(str3);
            Adjust.trackEvent(adjustEvent);
        } catch (Throwable unused) {
        }
    }
}
