package com.taobao.tao.remotebusiness.auth;

/* JADX INFO: loaded from: classes6.dex */
public interface IRemoteAuth {
    void authorize(String str, String str2, String str3, boolean z, AuthListener authListener);

    String getAuthToken();

    boolean isAuthInfoValid();

    boolean isAuthorizing();
}
