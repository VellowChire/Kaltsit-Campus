package com.baidu.oauth.sdkbqt.p233a;

import android.text.TextUtils;
import com.baidu.oauth.sdkbqt.p233a.p234a.C5825a;
import com.baidu.oauth.sdkbqt.p233a.p234a.C5828g;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5833f {

    /* JADX INFO: renamed from: e */
    public static final HashMap<String, String> f21927e;

    static {
        HashMap<String, String> map = new HashMap<>();
        f21927e = map;
        map.put("pid", BiddingConst.ADN_ID.f2467MM);
        map.put("type", "1023");
        map.put("device", "android");
    }

    /* JADX INFO: renamed from: a */
    public static void m18734a(String str, HashMap<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            C5828g c5828g = new C5828g();
            c5828g.m18854a(f21927e);
            c5828g.m18853a("name", str);
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        c5828g.m18853a(entry.getKey(), entry.getValue());
                    }
                }
            }
            new C5825a().m18708a(C5831c.m18725c(), c5828g, new C5834g(true));
        } catch (Throwable th) {
            C5832d.m18730a(th);
        }
    }
}
