package p007cj.mobile.p013jt.common.cryptor;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.utils.C2310e1;

/* JADX INFO: renamed from: cj.mobile.jt.common.cryptor.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2149e {
    /* JADX INFO: renamed from: a */
    public static String m1317a(String str) {
        String string = "";
        if (C2310e1.m1476a(str)) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer("");
            for (int i = 0; i < bArrDigest.length; i++) {
                int i2 = bArrDigest[i];
                if (i2 < 0) {
                    i2 += 256;
                }
                if (i2 < 16) {
                    stringBuffer.append("0");
                }
                stringBuffer.append(Integer.toHexString(i2));
            }
            string = stringBuffer.toString();
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e) {
            C2168a.m1335a(e.getMessage());
            return string;
        } catch (Exception e2) {
            e2.printStackTrace();
            return string;
        }
    }
}
