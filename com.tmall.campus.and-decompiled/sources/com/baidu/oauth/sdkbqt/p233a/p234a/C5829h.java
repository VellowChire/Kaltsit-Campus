package com.baidu.oauth.sdkbqt.p233a.p234a;

import android.os.Build;
import com.baidu.oauth.sdkbqt.auth.AuthInfo;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.byazt.p545nl.PluginConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.a.h */
/* JADX INFO: loaded from: classes2.dex */
public class C5829h {
    /* JADX INFO: renamed from: a */
    public static Map<String, String> m18722a() {
        C5832d.m18731b("Utils", "buildCommonParams begin");
        HashMap map = new HashMap();
        map.put("client", "android");
        map.put("v", String.valueOf(System.currentTimeMillis()));
        map.put("device", Build.MODEL);
        map.put(PluginConstants.KEY_SDK_VERSION, "2.0.6.10");
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            map.put("app_key", authInfo.getAppKey());
            map.put("pkg", authInfo.getPackageName());
            map.put("cuid", authInfo.getDeviceId());
            map.put("app_version", C5835h.m18744b(authInfo.getContext()));
        }
        return map;
    }
}
