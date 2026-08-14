package com.ali.user.mobile.model;

import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class SSOMasterParam {
    public static final String TAO_KEY_APPKEY = "masterAppKey";
    public static final String TAO_KEY_SSO_TOKEN = "ssoToken";
    public static final String TAO_KEY_SSO_VERSION = "ssoVersion";
    public static final String TAO_KEY_TIMESTAMP = "t";
    public static final String TAO_KEY_USER_ID = "userId";
    public String appKey;
    public String sign;
    public String ssoToken;
    public String ssoVersion;

    /* JADX INFO: renamed from: t */
    public long f4297t;
    public String userId;
    public String uuidKey;

    public TreeMap<String, String> toMap() {
        TreeMap<String, String> treeMap = new TreeMap<>();
        treeMap.put("masterAppKey", this.appKey);
        treeMap.put("ssoVersion", this.ssoVersion);
        treeMap.put("t", String.valueOf(this.f4297t));
        treeMap.put("userId", this.userId);
        treeMap.put("ssoToken", this.ssoToken);
        return treeMap;
    }
}
