package com.beizi.fusion;

import android.text.TextUtils;
import android.util.Base64;

/* JADX INFO: renamed from: com.beizi.fusion.g3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6215g3 implements InterfaceC6461oa {

    /* JADX INFO: renamed from: com.beizi.fusion.g3$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6215g3 f24048a = new C6215g3();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m21306a(String str) {
        try {
            return Base64.decode(str, 2);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m21307b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return new String(Base64.decode(str, 2));
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }

    private C6215g3() {
        if (b.f24048a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6215g3 m21305a() {
        return b.f24048a;
    }

    /* JADX INFO: renamed from: c */
    public static String m21309c(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return new String(Base64.decode(bArr, 2));
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m21310d(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            return Base64.encodeToString(bArr, 2);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: a */
    public byte[] mo21303a(byte[] bArr) {
        try {
            return Base64.decode(bArr, 2);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m21308c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Base64.encodeToString(str.getBytes(), 2);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return "";
        }
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: b */
    public byte[] mo21304b(byte[] bArr) {
        try {
            return Base64.encode(bArr, 2);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }
}
