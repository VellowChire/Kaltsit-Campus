package com.baidu.oauth.sdkbqt.auth;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class BdOauthSdk {

    /* JADX INFO: renamed from: c */
    public static BdOauthSdk f21937c = new BdOauthSdk();

    /* JADX INFO: renamed from: a */
    public boolean f21938a = false;

    /* JADX INFO: renamed from: b */
    public AuthInfo f21939b;

    public static void init(AuthInfo authInfo) {
        if (f21937c.f21938a) {
            return;
        }
        if (authInfo == null || TextUtils.isEmpty(authInfo.getAppKey()) || TextUtils.isEmpty(authInfo.getRedirectUrl())) {
            throw new RuntimeException("please set right app info (appKey,redirect");
        }
        BdOauthSdk bdOauthSdk = f21937c;
        bdOauthSdk.f21939b = authInfo;
        bdOauthSdk.f21938a = true;
    }

    /* JADX INFO: renamed from: a */
    public static void m18751a() {
        if (!f21937c.f21938a) {
            throw new RuntimeException("bd sdk was not initall! please use: BdSdk.init() in your app Application or your main Activity. when you want to use bd sdk function, make sure call BdSdk.init() before this function");
        }
    }

    public static AuthInfo getAuthInfo() {
        m18751a();
        return f21937c.f21939b;
    }
}
