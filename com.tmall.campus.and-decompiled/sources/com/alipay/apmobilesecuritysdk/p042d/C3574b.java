package com.alipay.apmobilesecuritysdk.p042d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p043e.C3585h;
import com.alipay.sdk.p048m.p092z.C3799a;
import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.d.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3574b {
    /* JADX INFO: renamed from: a */
    public static synchronized Map<String, String> m2241a(Context context, Map<String, String> map) {
        HashMap map2;
        map2 = new HashMap();
        String strM3145a = C3799a.m3145a(map, "tid", "");
        String strM3145a2 = C3799a.m3145a(map, "utdid", "");
        String strM3145a3 = C3799a.m3145a(map, "userId", "");
        String strM3145a4 = C3799a.m3145a(map, "appName", "");
        String strM3145a5 = C3799a.m3145a(map, "appKeyClient", "");
        String strM3145a6 = C3799a.m3145a(map, "tmxSessionId", "");
        String strM2292f = C3585h.m2292f(context);
        String strM3145a7 = C3799a.m3145a(map, ChannelProtocol.SessionId, "");
        map2.put("AC1", strM3145a);
        map2.put("AC2", strM3145a2);
        map2.put("AC3", "");
        map2.put("AC4", strM2292f);
        map2.put("AC5", strM3145a3);
        map2.put("AC6", strM3145a6);
        map2.put("AC7", "");
        map2.put("AC8", strM3145a4);
        map2.put("AC9", strM3145a5);
        if (C3799a.m3149b(strM3145a7)) {
            map2.put("AC10", strM3145a7);
        }
        return map2;
    }
}
