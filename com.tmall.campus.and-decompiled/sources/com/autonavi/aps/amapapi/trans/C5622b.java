package com.autonavi.aps.amapapi.trans;

import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC3951fm;
import java.util.Map;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.b */
/* JADX INFO: compiled from: HttpRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5622b extends AbstractC3951fm {

    /* JADX INFO: renamed from: a */
    Map<String, String> f20746a = null;

    /* JADX INFO: renamed from: b */
    Map<String, String> f20747b = null;

    /* JADX INFO: renamed from: c */
    String f20748c = "";

    /* JADX INFO: renamed from: d */
    byte[] f20749d = null;

    /* JADX INFO: renamed from: e */
    private String f20750e = null;

    /* JADX INFO: renamed from: a */
    public final void m17569a(Map<String, String> map) {
        this.f20746a = map;
    }

    /* JADX INFO: renamed from: b */
    public final void m17572b(Map<String, String> map) {
        this.f20747b = map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        return this.f20746a;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return this.f20747b;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return this.f20748c;
    }

    /* JADX INFO: renamed from: a */
    public final void m17568a(String str) {
        this.f20748c = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m17570a(byte[] bArr) {
        this.f20749d = bArr;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        return this.f20749d;
    }

    /* JADX INFO: renamed from: b */
    public final void m17571b(String str) {
        this.f20750e = str;
    }

    @Override // com.amap.api.col.p0933l.AbstractC3951fm, com.amap.api.col.p0933l.AbstractC4020ia
    public final String getIPV6URL() {
        if (!TextUtils.isEmpty(this.f20750e)) {
            return this.f20750e;
        }
        return super.getIPV6URL();
    }
}
