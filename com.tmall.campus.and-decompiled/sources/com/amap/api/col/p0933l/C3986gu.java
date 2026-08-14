package com.amap.api.col.p0933l;

import com.amap.api.col.p0933l.AbstractC4020ia;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.amap.api.col.3l.gu */
/* JADX INFO: compiled from: LogUpdateRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3986gu extends AbstractC3951fm {

    /* JADX INFO: renamed from: a */
    public byte[] f7109a;

    /* JADX INFO: renamed from: b */
    public String f7110b;

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getParams() {
        return null;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final boolean isHostToIP() {
        return false;
    }

    public C3986gu(byte[] bArr, String str) {
        this.f7110b = "1";
        this.f7109a = (byte[]) bArr.clone();
        this.f7110b = str;
        setDegradeAbility(AbstractC4020ia.a.SINGLE);
        setHttpProtocol(AbstractC4020ia.c.HTTP);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final Map<String, String> getRequestHead() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put(Constants.Protocol.CONTENT_LENGTH, String.valueOf(this.f7109a.length));
        return map;
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final String getURL() {
        String strM4543c = C3957fs.m4543c(C3972gg.f7026b);
        String str = this.f7110b;
        byte[] bArrM4537a = C3957fs.m4537a(C3972gg.f7025a);
        byte[] bArr = new byte[bArrM4537a.length + 50];
        System.arraycopy(this.f7109a, 0, bArr, 0, 50);
        System.arraycopy(bArrM4537a, 0, bArr, 50, bArrM4537a.length);
        return String.format(strM4543c, "1", str, "1", "open", C3952fn.m4465a(bArr));
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        return this.f7109a;
    }
}
