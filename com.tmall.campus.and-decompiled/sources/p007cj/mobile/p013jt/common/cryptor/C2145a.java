package p007cj.mobile.p013jt.common.cryptor;

import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: cj.mobile.jt.common.cryptor.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2145a {
    /* JADX INFO: renamed from: a */
    public static String m1311a(String str) {
        try {
            byte[] bArr = C2148d.f3011a;
            byte[] bArrM1313a = AbstractC2146b.m1313a(str);
            SecretKeySpec secretKeySpec = new SecretKeySpec("7HLBgl44sHyOkzEoN5bDNMBtJv1hLG4P".getBytes(Charset.forName("UTF-8")), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, secretKeySpec, new IvParameterSpec("ttjXLwdBPdiGTGBg".getBytes(Charset.forName("UTF-8"))));
            return new String(cipher.doFinal(bArrM1313a), Charset.forName("UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m1312b(String str) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("7HLBgl44sHyOkzEoN5bDNMBtJv1hLG4P".getBytes(Charset.forName("UTF-8")), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(1, secretKeySpec, new IvParameterSpec("ttjXLwdBPdiGTGBg".getBytes(Charset.forName("UTF-8"))));
            byte[] bArrDoFinal = cipher.doFinal(str.getBytes(Charset.forName("UTF-8")));
            byte[] bArr = C2148d.f3011a;
            return new C2147c(true, false).m1314a(bArrDoFinal);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
