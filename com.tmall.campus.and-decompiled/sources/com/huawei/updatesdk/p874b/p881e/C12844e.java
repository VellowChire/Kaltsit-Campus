package com.huawei.updatesdk.p874b.p881e;

import android.text.TextUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.huawei.updatesdk.b.e.e */
/* JADX INFO: loaded from: classes5.dex */
public class C12844e {

    /* JADX INFO: renamed from: a */
    private static final Map<String, AbstractC12840a> f54059a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static AbstractC12840a m57864a(String str) {
        if (TextUtils.isEmpty(str)) {
            return new C12842c();
        }
        Map<String, AbstractC12840a> map = f54059a;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        map.put(str, "apptouch".equals(str) ? new C12841b() : new C12842c());
        return map.get(str);
    }
}
