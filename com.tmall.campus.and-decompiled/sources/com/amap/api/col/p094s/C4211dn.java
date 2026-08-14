package com.amap.api.col.p094s;

import com.amap.api.col.p094s.AbstractC4218du;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.s.dn */
/* JADX INFO: compiled from: ADIURequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4211dn extends AbstractC4218du {

    /* JADX INFO: renamed from: a */
    public byte[] f8756a;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f8757b;

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public final Map<String, String> mo5706f() {
        return null;
    }

    public C4211dn(byte[] bArr, Map<String, String> map) {
        this.f8756a = bArr;
        this.f8757b = map;
        m6496a(AbstractC4218du.a.SINGLE);
        m6498a(AbstractC4218du.c.HTTPS);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        return this.f8757b;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        return this.f8756a;
    }
}
