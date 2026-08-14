package com.ali.user.mobile.model;

/* JADX INFO: loaded from: classes.dex */
public class LoginParam extends LoginBaseParam {
    private static final long serialVersionUID = 1;
    public String bindProtocolUrl;
    public boolean callRpc;
    public String errorCode;
    public String headImg;
    public String helpUrl;
    public boolean supportOverseaMobile = true;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LoginParam m86915clone() {
        try {
            return (LoginParam) super.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
            return null;
        }
    }
}
