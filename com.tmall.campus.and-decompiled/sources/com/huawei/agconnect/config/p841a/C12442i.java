package com.huawei.agconnect.config.p841a;

import android.content.Context;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.i */
/* JADX INFO: loaded from: classes4.dex */
class C12442i extends C12441h {

    /* JADX INFO: renamed from: c */
    private final Map<String, String> f52781c;

    /* JADX INFO: renamed from: d */
    private final Object f52782d;

    /* JADX INFO: renamed from: e */
    private SecretKey f52783e;

    /* JADX INFO: renamed from: f */
    private boolean f52784f;

    public C12442i(Context context, String str) {
        super(context, str);
        this.f52781c = new HashMap();
        this.f52782d = new Object();
        this.f52784f = true;
        try {
            String strM56091b = m56091b("/AD91D45E3E72DB6989DDCB13287E75061FABCB933D886E6C6ABEF0939B577138");
            String strM56091b2 = m56091b("/B314B3BF013DF5AC4134E880AF3D2B7C9FFBE8F0305EAC1C898145E2BCF1F21C");
            String strM56091b3 = m56091b("/C767BD8FDF53E53D059BE95B09E2A71056F5F180AECC62836B287ACA5793421B");
            String strM56091b4 = m56091b("/DCB3E6D4C2CF80F30D89CDBC412C964DA8381BB84668769391FBCC3E329AD0FD");
            if (strM56091b == null || strM56091b2 == null || strM56091b3 == null || strM56091b4 == null) {
                this.f52784f = false;
            } else {
                this.f52783e = C12440g.m56084a(C12438e.m56081a(strM56091b), C12438e.m56081a(strM56091b2), C12438e.m56081a(strM56091b3), C12438e.m56081a(strM56091b4));
            }
        } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
            Log.e("SecurityResourcesReader", "Exception when reading the 'K&I' for 'Config'.");
            this.f52783e = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m56090a(SecretKey secretKey, byte[] bArr) throws GeneralSecurityException {
        if (secretKey == null || bArr == null) {
            throw new NullPointerException("key or cipherText must not be null.");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 1, 17);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKey, new IvParameterSpec(bArrCopyOfRange));
        return cipher.doFinal(bArr, bArrCopyOfRange.length + 1, (bArr.length - bArrCopyOfRange.length) - 1);
    }

    /* JADX INFO: renamed from: b */
    private String m56091b(String str) {
        return super.getString(str, null);
    }

    @Override // com.huawei.agconnect.config.p841a.C12441h, com.huawei.agconnect.config.p841a.InterfaceC12437d
    public String getString(String str, String str2) {
        if (!this.f52784f) {
            String strM56091b = m56091b(str);
            return strM56091b != null ? strM56091b : str2;
        }
        if (this.f52783e == null) {
            Log.e("SecurityResourcesReader", "KEY is null return def directly");
            return str2;
        }
        synchronized (this.f52782d) {
            try {
                String str3 = this.f52781c.get(str);
                if (str3 != null) {
                    return str3;
                }
                String strM56091b2 = m56091b(str);
                if (strM56091b2 == null) {
                    return str2;
                }
                try {
                    String str4 = new String(m56090a(this.f52783e, C12438e.m56081a(strM56091b2)), "UTF-8");
                    this.f52781c.put(str, str4);
                    return str4;
                } catch (UnsupportedEncodingException | GeneralSecurityException unused) {
                    Log.e("SecurityResourcesReader", "Exception when reading the 'V' for 'Config'.");
                    return str2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
