package com.amap.api.col.p0933l;

import android.util.Base64;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: com.amap.api.col.3l.jm */
/* JADX INFO: compiled from: CollectionUploader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4059jm {
    /* JADX INFO: renamed from: a */
    public static boolean m5194a(byte[] bArr) {
        if (bArr == null) {
            return false;
        }
        try {
            C4093kt c4093kt = new C4093kt();
            c4093kt.f7657b.put("Content-Type", "application/octet-stream");
            c4093kt.f7657b.put("aps_c_src", Base64.encodeToString(C4093kt.m5429a().getBytes(), 2));
            c4093kt.f7657b.put("aps_c_key", Base64.encodeToString(C4093kt.m5430b().getBytes(), 2));
            c4093kt.f7659d = bArr;
            if (C4050jd.f7496a) {
                c4093kt.f7656a = "http://cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            } else {
                c4093kt.f7656a = (C4050jd.f7497b ? "https://" : "http://") + "cgicol.amap.com/collection/collectData?src=baseCol&ver=v74&";
            }
            C4094ku c4094kuMo5431a = C4081kh.m5368b().mo5431a(c4093kt);
            byte[] bArr2 = (c4094kuMo5431a == null || c4094kuMo5431a.f7661a != 200) ? null : c4094kuMo5431a.f7663c;
            if (bArr2 != null) {
                return "true".equals(new String(bArr2, StandardCharsets.UTF_8));
            }
            return false;
        } catch (Exception e) {
            C4092ks.m5427a(e);
            return false;
        }
    }
}
