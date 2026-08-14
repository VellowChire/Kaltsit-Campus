package com.huawei.hms.push.ups.entity;

/* JADX INFO: loaded from: classes5.dex */
public class CodeResult {

    /* JADX INFO: renamed from: a */
    public int f53607a;

    /* JADX INFO: renamed from: b */
    public String f53608b;

    public CodeResult() {
    }

    public String getReason() {
        return this.f53608b;
    }

    public int getReturnCode() {
        return this.f53607a;
    }

    public void setReason(String str) {
        this.f53608b = str;
    }

    public void setReturnCode(int i) {
        this.f53607a = i;
    }

    public CodeResult(int i) {
        this.f53607a = i;
    }

    public CodeResult(int i, String str) {
        this.f53607a = i;
        this.f53608b = str;
    }
}
