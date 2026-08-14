package com.byazt.p718vf;

import com.byazt.p675tg.InterfaceC10114vf;
import java.security.MessageDigest;

/* JADX INFO: renamed from: com.byazt.vf.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 16, 63})
public class C10327a {
    /* JADX INFO: renamed from: vf */
    public static String m50454vf(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return C10334y.m50490vf(messageDigest.digest());
        } catch (Exception unused) {
            return "";
        }
    }
}
