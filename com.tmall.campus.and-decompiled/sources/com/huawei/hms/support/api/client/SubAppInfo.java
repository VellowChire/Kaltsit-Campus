package com.huawei.hms.support.api.client;

/* JADX INFO: loaded from: classes5.dex */
public class SubAppInfo {

    /* JADX INFO: renamed from: a */
    private String f53635a;

    public SubAppInfo(SubAppInfo subAppInfo) {
        if (subAppInfo != null) {
            this.f53635a = subAppInfo.getSubAppID();
        }
    }

    public String getSubAppID() {
        return this.f53635a;
    }

    public void setSubAppID(String str) {
        this.f53635a = str;
    }

    public SubAppInfo(String str) {
        this.f53635a = str;
    }
}
