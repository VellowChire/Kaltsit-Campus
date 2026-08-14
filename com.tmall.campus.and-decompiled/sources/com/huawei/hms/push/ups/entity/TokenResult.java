package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes5.dex */
public class TokenResult extends CodeResult {

    /* JADX INFO: renamed from: c */
    public String f53609c;

    public TokenResult() {
    }

    public String getToken() {
        return this.f53609c;
    }

    public void setToken(String str) {
        this.f53609c = str;
    }

    public TokenResult(int i) {
        super(i);
    }

    public TokenResult(int i, String str) {
        super(i, str);
    }

    public TokenResult(String str) {
        this.f53609c = str;
    }
}
