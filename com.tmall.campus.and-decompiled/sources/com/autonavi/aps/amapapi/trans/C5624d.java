package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC4013hu;
import com.amap.api.col.p0933l.C3956fr;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.d */
/* JADX INFO: compiled from: LocationRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5624d extends AbstractC4013hu {

    /* JADX INFO: renamed from: d */
    Map<String, String> f20757d;

    /* JADX INFO: renamed from: e */
    String f20758e;

    /* JADX INFO: renamed from: f */
    String f20759f;

    /* JADX INFO: renamed from: g */
    byte[] f20760g;

    /* JADX INFO: renamed from: h */
    byte[] f20761h;

    /* JADX INFO: renamed from: i */
    boolean f20762i;

    /* JADX INFO: renamed from: j */
    String f20763j;

    /* JADX INFO: renamed from: k */
    Map<String, String> f20764k;

    /* JADX INFO: renamed from: p */
    boolean f20765p;

    /* JADX INFO: renamed from: q */
    private String f20766q;

    /* JADX INFO: renamed from: b */
    public final void m17584b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            if (bArr != null) {
                try {
                    byteArrayOutputStream2.write(AbstractC4013hu.m4974a(bArr));
                    byteArrayOutputStream2.write(bArr);
                } catch (Throwable th) {
                    th = th;
                    byteArrayOutputStream = byteArrayOutputStream2;
                    try {
                        th.printStackTrace();
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    } catch (Throwable th2) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            }
            this.f20761h = byteArrayOutputStream2.toByteArray();
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu, com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return this.f20764k;
    }

    /* JADX INFO: renamed from: a */
    public final void m17579a(Map<String, String> map) {
        this.f20764k = map;
    }

    /* JADX INFO: renamed from: a */
    public final void m17578a(String str) {
        this.f20763j = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu
    /* JADX INFO: renamed from: f */
    public final boolean mo4979f() {
        return this.f20762i;
    }

    /* JADX INFO: renamed from: a */
    public final void m17580a(boolean z) {
        this.f20762i = z;
    }

    /* JADX INFO: renamed from: c */
    public final void m17586c(byte[] bArr) {
        this.f20760g = bArr;
    }

    /* JADX INFO: renamed from: b */
    public final void m17581b(String str) {
        this.f20758e = str;
    }

    /* JADX INFO: renamed from: c */
    public final void m17585c(String str) {
        this.f20759f = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m17582b(Map<String, String> map) {
        this.f20757d = map;
    }

    public C5624d(Context context, C3956fr c3956fr) {
        super(context, c3956fr);
        this.f20757d = null;
        this.f20766q = "";
        this.f20758e = "";
        this.f20759f = "";
        this.f20760g = null;
        this.f20761h = null;
        this.f20762i = false;
        this.f20763j = null;
        this.f20764k = null;
        this.f20765p = false;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu
    /* JADX INFO: renamed from: c */
    public final byte[] mo4349c() {
        return this.f20760g;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        return this.f20757d;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu
    /* JADX INFO: renamed from: d */
    public final byte[] mo4350d() {
        return this.f20761h;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu
    /* JADX INFO: renamed from: g */
    public final String mo4980g() {
        return this.f20763j;
    }

    /* JADX INFO: renamed from: b */
    public final void m17583b(boolean z) {
        this.f20765p = z;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4013hu
    /* JADX INFO: renamed from: h */
    public final boolean mo4981h() {
        return this.f20765p;
    }

    /* JADX INFO: renamed from: d */
    public final void m17587d(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f20766q = str;
        } else {
            this.f20766q = "";
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPDNSName() {
        return this.f20766q;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return this.f20758e;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3951fm, com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        return this.f20759f;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getSDKName() {
        return "loc";
    }
}
