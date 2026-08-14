package com.alipay.sdk.p048m.p066i0;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.alipay.sdk.m.i0.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3709d {

    /* JADX INFO: renamed from: a */
    public String f5039a;

    /* JADX INFO: renamed from: b */
    public int f5040b;

    /* JADX INFO: renamed from: c */
    public long f5041c = System.currentTimeMillis() + 86400000;

    public C3709d(String str, int i) {
        this.f5039a = str;
        this.f5040b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f5039a + DinamicTokenizer.TokenSQ + ", code=" + this.f5040b + ", expired=" + this.f5041c + DinamicTokenizer.TokenRBR;
    }
}
