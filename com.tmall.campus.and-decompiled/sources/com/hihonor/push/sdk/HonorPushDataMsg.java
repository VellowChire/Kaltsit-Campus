package com.hihonor.push.sdk;

/* JADX INFO: loaded from: classes4.dex */
public class HonorPushDataMsg {

    /* JADX INFO: renamed from: a */
    public int f52641a = 1;

    /* JADX INFO: renamed from: b */
    public int f52642b = 0;

    /* JADX INFO: renamed from: c */
    public long f52643c;

    /* JADX INFO: renamed from: d */
    public String f52644d;

    public String getData() {
        return this.f52644d;
    }

    public long getMsgId() {
        return this.f52643c;
    }

    public int getType() {
        return this.f52642b;
    }

    public int getVersion() {
        return this.f52641a;
    }

    public void setData(String str) {
        this.f52644d = str;
    }

    public void setMsgId(long j) {
        this.f52643c = j;
    }

    public void setType(int i) {
        this.f52642b = i;
    }

    public void setVersion(int i) {
        this.f52641a = i;
    }
}
