package com.byazt.jkh;

import android.text.TextUtils;
import android.util.Base64;
import com.amap.api.services.core.AMapException;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p718vf.C10330mj;
import com.byazt.p817zn.C11143tn;
import com.byazt.xjb.C10735vf;
import java.io.ByteArrayOutputStream;
import java.security.KeyFactory;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.jkh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, AMapException.CODE_AMAP_CLIENT_SOCKET_TIMEOUT_EXCEPTION, 16})
public class C8529vf {
    /* JADX INFO: renamed from: vf */
    public static void m39114vf(C10330mj c10330mj, int i, String str, int i2) throws Exception {
        if (c10330mj == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (i2 != 2 && i2 != 3) {
            String[] strArrM54638vf = C11143tn.m54638vf(true, C10735vf.m52727i());
            jSONObject.put("ipv4List", strArrM54638vf[0]);
            jSONObject.put("ipv6List", strArrM54638vf[1]);
        }
        jSONObject.put("networkType", String.valueOf(i));
        jSONObject.put("packageName", str);
        String string = jSONObject.toString();
        byte[] bArrM39115vf = m39115vf(16);
        String strM39111vf = m39111vf(bArrM39115vf, "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAkzi87lcyX1t/OSjlmjmj\nUFTAb0Y0wPZ79j10sjVrDtV+lMZXz/hOalITFyXRpmS8g8I1H3AlhihQQsierIFa\nQj5omUsXhzvNO+4DorkMJ14n1o1sfL0iOLTrzydghuUpyspj0M8v5bJTBbLv8DGM\nreKtJ8sbIYC5aj8pAdxn+YTnZ4Rhp/pNRbmIAlxs4Btu3whJt/RTfEASgsDRaTgO\nr9Rlj2YDiyEM4T3d0LsLjNed7B0Ogulzj6OzvHj+foIyb+YEEn6C5F9r+uNY2l2i\nYlHfaizd1HKfISrcAseJu6lGKRP0I3mv538Twqg1u0DFV6waQ9gwgOhq4ORCiNpd\nIQIDAQAB");
        String strM39112vf = m39112vf(string.getBytes(), bArrM39115vf);
        c10330mj.m50465vf("sdkSecret", strM39111vf);
        c10330mj.m50465vf("sdkData", strM39112vf);
    }

    /* JADX INFO: renamed from: vf */
    public static String m39112vf(byte[] bArr, byte[] bArr2) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, Arrays.copyOf(bArr2, 12)));
        return Base64.encodeToString(cipher.doFinal(bArr), 2);
    }

    /* JADX INFO: renamed from: vf */
    public static String m39111vf(byte[] bArr, String str) throws Exception {
        if (bArr == null || TextUtils.isEmpty(str)) {
            return null;
        }
        RSAPublicKey rSAPublicKeyM39113vf = m39113vf(str);
        Cipher cipher = Cipher.getInstance("RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
        cipher.init(1, rSAPublicKeyM39113vf);
        return Base64.encodeToString(m39116vf(bArr, cipher, (rSAPublicKeyM39113vf.getModulus().bitLength() / 8) - 66), 2);
    }

    /* JADX INFO: renamed from: vf */
    private static RSAPublicKey m39113vf(String str) throws Exception {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    /* JADX INFO: renamed from: vf */
    private static byte[] m39116vf(byte[] bArr, Cipher cipher, int i) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int length = bArr.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                int i4 = length - i2;
                if (i4 > 0) {
                    byte[] bArrDoFinal = cipher.doFinal(bArr, i2, Math.min(i4, i));
                    byteArrayOutputStream.write(bArrDoFinal, 0, bArrDoFinal.length);
                    i3++;
                    i2 = i3 * i;
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m39115vf(int i) {
        byte[] bArr = new byte[i];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }
}
