package com.octopus.p1218ad.p1221c.p1226e;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.octopus.ad.c.e.f */
/* JADX INFO: compiled from: ValueData.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17118f {

    /* JADX INFO: renamed from: a */
    public String f62884a;

    /* JADX INFO: renamed from: b */
    public int f62885b;

    /* JADX INFO: renamed from: c */
    public long f62886c = System.currentTimeMillis() + 86400000;

    public C17118f(String str, int i) {
        this.f62884a = str;
        this.f62885b = i;
    }

    public String toString() {
        return "ValueData{value='" + this.f62884a + "', code=" + this.f62885b + ", expired=" + this.f62886c + DinamicTokenizer.TokenRBR;
    }
}
