package com.ali.user.mobile.rpc.login.model;

/* JADX INFO: loaded from: classes.dex */
public class PasswordLoginRequest extends LoginRequestBase {
    public String hid;
    public String loginId;
    public String password;
    public boolean pwdEncrypted = false;
    public String loginType = "taobao";
}
