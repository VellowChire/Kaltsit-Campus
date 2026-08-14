package com.alipay.apmobilesecuritysdk.p042d;

import android.content.Context;
import com.alipay.sdk.p048m.p050a0.C3642a;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.alipay.apmobilesecuritysdk.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C3573a {
    /* JADX INFO: renamed from: a */
    public static synchronized Map<String, String> m2240a(Context context, Map<String, String> map) {
        HashMap map2;
        String strM3145a = C3799a.m3145a(map, "appchannel", "");
        map2 = new HashMap();
        map2.put("AA1", context.getPackageName());
        C3642a.m2400a();
        map2.put("AA2", C3642a.m2401a(context));
        map2.put("AA3", "APPSecuritySDK-ALIPAYSDK");
        map2.put("AA4", "3.4.0.202311031119");
        map2.put("AA6", strM3145a);
        return map2;
    }
}
