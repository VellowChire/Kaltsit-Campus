package com.alipay.sdk.p048m.p063h;

/* JADX INFO: renamed from: com.alipay.sdk.m.h.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3700c extends AbstractC3699b {

    /* JADX INFO: renamed from: f */
    public final String f5018f;

    public C3700c(String str) {
        this.f5018f = str;
    }

    @Override // com.alipay.sdk.p048m.p063h.AbstractC3699b
    /* JADX INFO: renamed from: a */
    public void mo2537a() throws Exception {
        this.f5015a = (byte) 1;
        byte[] bytes = this.f5018f.getBytes("UTF-8");
        this.f5017c = bytes;
        this.f5016b = (byte) bytes.length;
    }
}
