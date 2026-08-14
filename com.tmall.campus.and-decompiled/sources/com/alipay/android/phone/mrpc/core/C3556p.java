package com.alipay.android.phone.mrpc.core;

/* JADX INFO: renamed from: com.alipay.android.phone.mrpc.core.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C3556p extends C3561u {

    /* JADX INFO: renamed from: c */
    public int f4745c;

    /* JADX INFO: renamed from: d */
    public String f4746d;

    /* JADX INFO: renamed from: e */
    public long f4747e;

    /* JADX INFO: renamed from: f */
    public long f4748f;

    /* JADX INFO: renamed from: g */
    public String f4749g;

    /* JADX INFO: renamed from: h */
    public HttpUrlHeader f4750h;

    public C3556p(HttpUrlHeader httpUrlHeader, int i, String str, byte[] bArr) {
        this.f4750h = httpUrlHeader;
        this.f4745c = i;
        this.f4746d = str;
        this.f4771a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public final HttpUrlHeader m2193a() {
        return this.f4750h;
    }

    /* JADX INFO: renamed from: a */
    public final void m2194a(long j) {
        this.f4747e = j;
    }

    /* JADX INFO: renamed from: a */
    public final void m2195a(String str) {
        this.f4749g = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m2196b(long j) {
        this.f4748f = j;
    }
}
