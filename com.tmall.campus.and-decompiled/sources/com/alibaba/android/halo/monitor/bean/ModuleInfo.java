package com.alibaba.android.halo.monitor.bean;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ModuleInfo {
    public String appCode;
    public String bizCode;
    public String module;
    public String page;
    public String pageid;
    public String version;

    public ModuleInfo(String str, String str2, String str3, String str4, String str5, String str6) {
        this.module = TextUtils.isEmpty(str) ? "halo-trade-sdk" : str;
        this.page = str2;
        this.version = str3;
        this.bizCode = str4;
        this.appCode = str5;
        this.pageid = str6;
    }

    public String getModule() {
        return this.module;
    }

    public String getPage() {
        return this.page;
    }

    public String getVersion() {
        return this.version;
    }

    public String getBizCode() {
        return this.bizCode;
    }

    public String getAppCode() {
        return this.appCode;
    }

    public String getPageId() {
        return this.pageid;
    }
}
