package com.byazt.wmo;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p675tg.InterfaceC10114vf;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: renamed from: com.byazt.wmo.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 433, 63})
public class C10475a {

    /* JADX INFO: renamed from: a */
    public static volatile C10475a f47661a = null;

    /* JADX INFO: renamed from: t */
    public static String f47662t = "OutProcessEncryptUtils";

    /* JADX INFO: renamed from: vf */
    public static String f47663vf = "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBALo9WqslO45/EjPWz6YMAu8PBgzV9Ujk3TSQSgebYdNPLJ2u0Y69eSj5DRk7uVplC+WkdEJGznST4OXTRZyKI9ECAwEAAQ==";

    /* JADX INFO: renamed from: dt */
    public PublicKey f47664dt = null;

    /* JADX INFO: renamed from: i */
    public C10476dt f47665i;

    private C10475a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10475a m51081vf() {
        if (f47661a == null) {
            synchronized (C10475a.class) {
                try {
                    if (f47661a == null) {
                        f47661a = new C10475a();
                    }
                } finally {
                }
            }
        }
        return f47661a;
    }

    /* JADX INFO: renamed from: a */
    private PublicKey m51078a(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        if (this.f47664dt == null) {
            this.f47664dt = m51080t(context);
        }
        return this.f47664dt;
    }

    /* JADX INFO: renamed from: t */
    private PublicKey m51080t(Context context) throws InvalidKeySpecException, NoSuchAlgorithmException {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(f47663vf, 2)));
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m51083vf(PublicKey publicKey, byte[] bArr) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
        cipher.init(1, publicKey);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: vf */
    public C10476dt m51084vf(Context context) {
        C10476dt c10476dtM51079dt;
        C10476dt c10476dt = this.f47665i;
        if (c10476dt != null) {
            return c10476dt;
        }
        synchronized (this) {
            c10476dtM51079dt = m51079dt(context);
            this.f47665i = c10476dtM51079dt;
        }
        return c10476dtM51079dt;
    }

    /* JADX INFO: renamed from: dt */
    private C10476dt m51079dt(Context context) {
        C10476dt c10476dt = new C10476dt();
        c10476dt.f47668vf = C10477t.m51085vf();
        c10476dt.f47666a = C10477t.m51085vf();
        String str = c10476dt.f47668vf + "#" + c10476dt.f47666a;
        for (int i = 2; i >= 0; i--) {
            byte[] bArrM51082vf = m51082vf(context, str);
            if (bArrM51082vf != null && bArrM51082vf.length > 0) {
                c10476dt.f47667t = Base64.encodeToString(bArrM51082vf, 2);
            }
            if (!TextUtils.isEmpty(c10476dt.f47667t)) {
                break;
            }
        }
        return c10476dt;
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m51082vf(Context context, String str) {
        try {
            return m51083vf(m51078a(context), str.getBytes());
        } catch (Exception unused) {
            return null;
        }
    }
}
