package com.alipay.mobilesecuritysdk.face;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.face.APSecuritySdk;
import com.alipay.apmobilesecuritysdk.p039a.C3568a;
import com.alipay.sdk.p048m.p092z.C3799a;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityClientMobile {
    public static synchronized String GetApdid(Context context, Map<String, String> map) {
        HashMap map2 = new HashMap();
        map2.put("utdid", C3799a.m3145a(map, "utdid", ""));
        map2.put("tid", C3799a.m3145a(map, "tid", ""));
        map2.put("userId", C3799a.m3145a(map, "userId", ""));
        APSecuritySdk.getInstance(context).initToken(0, map2, null);
        return C3568a.m2222a(context);
    }
}
