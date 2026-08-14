package com.taobao.tao.remotebusiness.login;

/* JADX INFO: loaded from: classes6.dex */
public interface IRemoteLogin {
    LoginContext getLoginContext();

    boolean isLogining();

    boolean isSessionValid();

    void login(onLoginListener onloginlistener, boolean z);
}
