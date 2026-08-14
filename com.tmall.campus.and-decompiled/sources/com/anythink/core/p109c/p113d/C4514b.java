package com.anythink.core.p109c.p113d;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4652bx;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.d.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4514b {
    /* JADX INFO: renamed from: a */
    public static void m7683a(JSONObject jSONObject, String str, C4652bx c4652bx, C4601a c4601a) {
        if (jSONObject != null) {
            try {
                if (c4652bx.m9680ak() == -1) {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, str);
                } else {
                    jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.FORMAT, String.valueOf(c4652bx.m9680ak()));
                }
                jSONObject.put("ad_source_id", c4652bx.m9576G());
                jSONObject.put("nw_firm_id", c4652bx.m9795n());
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BIDDING_FLOOR, m7682a(c4601a, c4652bx));
                if (C4569s.m8182b().m8224A()) {
                    jSONObject.put(AtomString.ATOM_EXT_test, 1);
                }
                jSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.P_BIDFLOOR, c4652bx.m9686aq());
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m7682a(C4601a c4601a, C4652bx c4652bx) {
        if (c4601a.f12373t == 8) {
            Map<String, Double> map = c4601a.f12374u;
            Double d = map != null ? map.get(c4652bx.m9576G()) : null;
            if (d == null) {
                return 0.0d;
            }
            double dDoubleValue = d.doubleValue();
            c4652bx.m9746d(dDoubleValue);
            return dDoubleValue;
        }
        double dM9695az = c4652bx.m9695az();
        if (c4601a.f12348C <= 0.0d || c4652bx.m9713ba() != 1) {
            return dM9695az;
        }
        double dMax = Math.max(dM9695az, c4601a.f12348C);
        c4652bx.m9746d(dMax);
        return dMax;
    }
}
