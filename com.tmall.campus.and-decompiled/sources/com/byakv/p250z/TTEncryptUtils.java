package com.byakv.p250z;

import com.byazt.p399gv.C8071mj;
import com.byazt.p600qa.C9549fo;

/* JADX INFO: loaded from: classes3.dex */
public class TTEncryptUtils {
    public static native String clientPackedBase64(byte[] bArr, int i);

    public static native byte[] clientUnpackedBase64(String str);

    public static native String getDA0Result(String str);

    public static native int[] getDI0Result(String[] strArr);

    private static native byte[] ttDecrypt(byte[] bArr, int i);

    private static native byte[] ttEncrypt(byte[] bArr, int i);

    static {
        try {
            C8071mj.m36180vf("tobEmbedEncrypt");
        } catch (UnsatisfiedLinkError e) {
            C9549fo.m45783a(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m26483vf(byte[] bArr, int i) {
        try {
            return ttEncrypt(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m26482a(byte[] bArr, int i) {
        try {
            return ttDecrypt(bArr, i);
        } catch (Throwable unused) {
            return null;
        }
    }
}
