package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.AbstractC4020ia;
import java.util.Map;

/* JADX INFO: renamed from: com.amap.api.col.3l.hs */
/* JADX INFO: compiled from: ADIURequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4011hs extends AbstractC4020ia {

    /* JADX INFO: renamed from: a */
    public byte[] f7247a;

    /* JADX INFO: renamed from: b */
    public Map<String, String> f7248b;

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        return null;
    }

    public C4011hs(byte[] bArr, Map<String, String> map) {
        this.f7247a = bArr;
        this.f7248b = map;
        setDegradeAbility(AbstractC4020ia.a.SINGLE);
        setHttpProtocol(AbstractC4020ia.c.HTTPS);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return this.f7248b;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        return "https://adiu.amap.com/ws/device/adius";
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        return this.f7247a;
    }
}
