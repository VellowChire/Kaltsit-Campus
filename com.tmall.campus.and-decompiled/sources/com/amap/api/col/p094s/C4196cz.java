package com.amap.api.col.p094s;

import com.amap.api.col.p094s.AbstractC4218du;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.amap.api.col.s.cz */
/* JADX INFO: compiled from: LogUpdateRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4196cz extends AbstractC4168by {

    /* JADX INFO: renamed from: a */
    public byte[] f8680a;

    /* JADX INFO: renamed from: b */
    public String f8681b;

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: b_ */
    public final boolean mo6311b_() {
        return false;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public final Map<String, String> mo5789e() {
        return null;
    }

    public C4196cz(byte[] bArr, String str) {
        this.f8681b = "1";
        this.f8680a = (byte[]) bArr.clone();
        this.f8681b = str;
        m6496a(AbstractC4218du.a.SINGLE);
        m6498a(AbstractC4218du.c.HTTP);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public final Map<String, String> mo5706f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/zip");
        map.put(Constants.Protocol.CONTENT_LENGTH, String.valueOf(this.f8680a.length));
        return map;
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: h */
    public final String mo5711h() {
        String strM6167c = C4174cd.m6167c(C4183cm.f8600b);
        String str = this.f8681b;
        byte[] bArrM6162a = C4174cd.m6162a(C4183cm.f8599a);
        byte[] bArr = new byte[bArrM6162a.length + 50];
        System.arraycopy(this.f8680a, 0, bArr, 0, 50);
        System.arraycopy(bArrM6162a, 0, bArr, 50, bArrM6162a.length);
        return String.format(strM6167c, "1", str, "1", "open", C4169bz.m6092a(bArr));
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        return this.f8680a;
    }
}
