package com.bykv.p828vk.component.ttvideo.mediakit.net;

/* JADX INFO: loaded from: classes4.dex */
public class Error {
    int code;
    public String errStr;
    public String host;

    /* JADX INFO: renamed from: id */
    public String f51875id;

    public Error(int i, String str, String str2) {
        this.code = i;
        this.host = str;
        this.f51875id = str2;
        this.errStr = null;
    }

    public Error(int i, String str, String str2, String str3) {
        this.code = i;
        this.host = str;
        this.f51875id = str2;
        this.errStr = str3;
    }
}
