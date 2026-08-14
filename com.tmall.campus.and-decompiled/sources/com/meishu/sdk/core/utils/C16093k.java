package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.utils.MiitHelper;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.k */
/* JADX INFO: compiled from: DeviceUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16093k implements MiitHelper.InterfaceC16055a {
    /* JADX INFO: renamed from: a */
    public void m71923a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C16090j.f60210a = str;
        try {
            try {
                String strM71892c = C16083g1.m71892c(str);
                AdSdk.getSharedPreferences().edit().putString("oaid_e", strM71892c).apply();
                C16114r.m71956a().m71964b("oaid_e", strM71892c);
            } catch (Exception e) {
                e.printStackTrace();
            }
            LogUtil.m71801d("DeviceUtil", "Write oaid to cache, oaid=" + C16090j.f60210a);
        } catch (Throwable th) {
            LogUtil.m71801d("DeviceUtil", "Write oaid to cache failed");
            th.printStackTrace();
        }
    }
}
