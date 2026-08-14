package com.p1580ut.mini.core.sign;

/* JADX INFO: loaded from: classes8.dex */
public class UTSecurityThridRequestAuthentication implements IUTRequestAuthentication {
    private static final String TAG = "UTSecurityThridRequestAuthentication";
    private String mAppkey;
    private String mAuthcode;
    private SecuritySDK mSecuritySDK;

    @Override // com.p1580ut.mini.core.sign.IUTRequestAuthentication
    public String getAppkey() {
        return this.mAppkey;
    }

    public String getAuthcode() {
        return this.mAuthcode;
    }

    public UTSecurityThridRequestAuthentication(String str, String str2) {
        this.mSecuritySDK = null;
        this.mAppkey = str;
        this.mAuthcode = str2;
        this.mSecuritySDK = new SecuritySDK(str, str2);
    }

    @Override // com.p1580ut.mini.core.sign.IUTRequestAuthentication
    public String getSign(String str) {
        return this.mSecuritySDK.getSign(str);
    }
}
