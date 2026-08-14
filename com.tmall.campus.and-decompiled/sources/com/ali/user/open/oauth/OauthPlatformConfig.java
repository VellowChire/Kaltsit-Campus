package com.ali.user.open.oauth;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class OauthPlatformConfig {
    private static Map<String, AppCredential> sPlateformConfigs = new HashMap();

    public static void setOauthConfig(String str, AppCredential appCredential) {
        sPlateformConfigs.put(str, appCredential);
    }

    public static AppCredential getOauthConfigByPlatform(String str) {
        return sPlateformConfigs.get(str);
    }
}
