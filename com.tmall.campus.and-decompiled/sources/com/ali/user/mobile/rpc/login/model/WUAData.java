package com.ali.user.mobile.rpc.login.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class WUAData implements Serializable {
    public String appKey;

    /* JADX INFO: renamed from: t */
    public String f4302t;
    public String wua;

    public WUAData(String str, String str2, String str3) {
        this.appKey = str;
        this.f4302t = str2;
        this.wua = str3;
    }

    public WUAData() {
    }
}
