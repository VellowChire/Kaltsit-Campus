package com.meishu.sdk.core;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.meishu.sdk.core.utils.C16083g1;
import com.meishu.sdk.core.utils.C16108p;
import com.meishu.sdk.core.utils.C16114r;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.PckIdBean;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MAdManager implements IAdManager {
    private static final String TAG = "MsAdManager";

    @Override // com.meishu.sdk.core.IAdManager
    public String getBuyerId(Map<String, Object> map) {
        try {
            if (AdSdk.getContext() == null) {
                Log.d("MeiShuSdk_MsAdManager", "Sdk is not initialized. Please initialize the SDK first.");
                return "";
            }
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.put("ext", map);
            }
            map2.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, MSAdConfig.initUUID());
            map2.put("msec", String.valueOf(System.currentTimeMillis()));
            map2.put("code", Long.toString(2051300L));
            String str = C16135y0.f60353a;
            map2.put("ver", "20251125");
            map2.put("rext", 1);
            return C16108p.m71938a(map2);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b  */
    @Override // com.meishu.sdk.core.IAdManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getSDKInfo(String str) {
        String strM71891b;
        try {
            if (AdSdk.getContext() == null) {
                Log.d("MeiShuSdk_MsAdManager", "Sdk is not initialized. Please initialize the SDK first.");
                return "";
            }
            Context context = AdSdk.getContext();
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (C16114r.m71956a().m71960a("oaid_e")) {
                String strM71959a = C16114r.m71956a().m71959a("oaid_e", (String) null);
                strM71891b = !TextUtils.isEmpty(strM71959a) ? C16083g1.m71891b(strM71959a) : null;
            }
            if (TextUtils.isEmpty(strM71891b)) {
                strM71891b = C16114r.m71956a().m71960a("oaid") ? C16114r.m71956a().m71959a("oaid", (String) null) : AdSdk.getSharedPreferences().getString("oaid", null);
            }
            if (TextUtils.isEmpty(strM71891b) && Build.MANUFACTURER.equalsIgnoreCase("honor")) {
                strM71891b = C16114r.m71956a().m71959a("honor_oaid", (String) null);
            }
            if (TextUtils.isEmpty(strM71891b)) {
                strM71891b = AdSdk.getLocalOaid();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("msec", String.valueOf(System.currentTimeMillis()));
            linkedHashMap.put("pid", str);
            if (!TextUtils.isEmpty(strM71891b)) {
                linkedHashMap.put("oaid", strM71891b);
            }
            linkedHashMap.put("anid", C16135y0.m72001a(context));
            if (!TextUtils.isEmpty(C16135y0.m72023i(context))) {
                linkedHashMap.put("imsi", C16135y0.m72023i(context));
            }
            if (!TextUtils.isEmpty(C16135y0.m72021h(context))) {
                linkedHashMap.put("hmscore", C16135y0.m72021h(context));
            }
            if (!TextUtils.isEmpty(C16135y0.m72012d(context))) {
                linkedHashMap.put("appstore_ver", C16135y0.m72012d(context));
            }
            if (!TextUtils.isEmpty(C16135y0.m72007b())) {
                linkedHashMap.put("boot_mark", C16135y0.m72007b());
            }
            if (!TextUtils.isEmpty(C16135y0.m72026k())) {
                linkedHashMap.put("update_mark", C16135y0.m72026k());
            }
            PckIdBean pckIdBean = C16115r0.f60267b;
            if (pckIdBean != null) {
                String app_y = pckIdBean.getApp_y();
                String app_n = C16115r0.f60267b.getApp_n();
                if (!TextUtils.isEmpty(app_y)) {
                    if (app_y.startsWith(".")) {
                        app_y = app_y.substring(1);
                    }
                    linkedHashMap.put("app_y", app_y);
                }
                if (!TextUtils.isEmpty(app_n)) {
                    if (app_n.startsWith(".")) {
                        app_n = app_n.substring(1);
                    }
                    linkedHashMap.put("app_n", app_n);
                }
            }
            if (!TextUtils.isEmpty(C16135y0.m72032n(context))) {
                linkedHashMap.put("ua", C16135y0.m72032n(context));
            }
            return C16108p.m71938a(linkedHashMap);
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }
}
