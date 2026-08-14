package com.beizi.fusion;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.beizi.fusion.a5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C5992a5 extends AbstractC6806z3 {

    /* JADX INFO: renamed from: a */
    private String f22765a;

    /* JADX INFO: renamed from: b */
    private String f22766b;

    /* JADX INFO: renamed from: c */
    private String f22767c;

    /* JADX INFO: renamed from: d */
    private String f22768d;

    /* JADX INFO: renamed from: a */
    public long m19462a() {
        return AbstractC6586so.m24534d(this.f22766b);
    }

    /* JADX INFO: renamed from: b */
    public void m19467b(String str) {
        this.f22765a = str;
    }

    /* JADX INFO: renamed from: c */
    public String m19468c() {
        return this.f22768d;
    }

    /* JADX INFO: renamed from: d */
    public String m19469d() {
        return this.f22765a;
    }

    public String toString() {
        return "{\"spaceId\":\"" + this.f22765a + "\",\"cacheTime\":\"" + this.f22766b + "\",\"expireTime\":\"" + this.f22767c + "\",\"requestId\":\"" + this.f22768d + "\"" + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    public void m19463a(long j) {
        this.f22766b = String.valueOf(j);
    }

    /* JADX INFO: renamed from: b */
    public long m19465b() {
        return AbstractC6586so.m24534d(this.f22767c);
    }

    /* JADX INFO: renamed from: a */
    public void m19464a(String str) {
        this.f22768d = str;
    }

    /* JADX INFO: renamed from: b */
    public void m19466b(long j) {
        this.f22767c = String.valueOf(j);
    }
}
