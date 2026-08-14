package com.huawei.secure.android.common.encrypt.utils;

import android.util.Base64;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import org.bouncycastle.crypto.engines.AESEngine;
import org.bouncycastle.crypto.prng.SP800SecureRandomBuilder;

/* JADX INFO: loaded from: classes5.dex */
public class EncryptUtil {

    /* JADX INFO: renamed from: P */
    private static final String f53790P = "RSA";

    /* JADX INFO: renamed from: Q */
    private static boolean f53791Q = false;

    /* JADX INFO: renamed from: R */
    private static boolean f53792R = true;
    private static final String TAG = "EncryptUtil";

    /* JADX INFO: renamed from: a */
    private static boolean m57436a() {
        return true;
    }

    public static byte[] generateSecureRandom(int i) {
        if (!f53791Q || !m57436a()) {
            try {
                byte[] bArr = new byte[i];
                new SecureRandom().nextBytes(bArr);
                return bArr;
            } catch (Exception e) {
                C12763b.m57457f(TAG, "generate secure random error" + e.getMessage());
                return new byte[0];
            }
        }
        return m57438b(i);
    }

    public static String generateSecureRandomStr(int i) {
        return HexUtil.byteArray2HexStr(generateSecureRandom(i));
    }

    public static SecureRandom genSecureRandom() {
        if (!f53791Q || !m57436a()) {
            return new SecureRandom();
        }
        return m57437b();
    }

    /* JADX INFO: renamed from: b */
    private static SecureRandom m57437b() {
        try {
            SecureRandom instanceStrong = SecureRandom.getInstanceStrong();
            AESEngine aESEngine = new AESEngine();
            byte[] bArr = new byte[32];
            instanceStrong.nextBytes(bArr);
            return new SP800SecureRandomBuilder(instanceStrong, true).setEntropyBitsRequired(MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_STALL_500).buildCTR(aESEngine, 256, bArr, false);
        } catch (NoSuchAlgorithmException unused) {
            C12763b.m57457f(TAG, "NoSuchAlgorithmException");
            return new SecureRandom();
        } catch (Throwable th) {
            if (f53792R) {
                C12763b.m57457f(TAG, "exception : " + th.getMessage() + " , you should implementation bcprov-jdk15on library");
                f53792R = false;
            }
            return new SecureRandom();
        }
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m57438b(int i) {
        C12763b.m57454c(TAG, "generateSecureRandomNew ");
        SecureRandom secureRandomM57437b = m57437b();
        if (secureRandomM57437b == null) {
            return new byte[0];
        }
        byte[] bArr = new byte[i];
        secureRandomM57437b.nextBytes(bArr);
        return bArr;
    }

    public static boolean isBouncycastleFlag() {
        return f53791Q;
    }

    public static void setBouncycastleFlag(boolean z) {
        C12763b.m57455d(TAG, "setBouncycastleFlag: " + z);
        f53791Q = z;
    }

    public static RSAPublicKey getPublicKey(String str) {
        try {
            try {
                return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e) {
                C12763b.m57457f(TAG, "load Key Exception:" + e.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            C12763b.m57457f(TAG, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "base64 decode Exception" + e2.getMessage());
            return null;
        }
    }

    public static PrivateKey getPrivateKey(String str) {
        try {
            try {
                return KeyFactory.getInstance("RSA").generatePrivate(new PKCS8EncodedKeySpec(Base64.decode(str, 0)));
            } catch (GeneralSecurityException e) {
                C12763b.m57457f(TAG, "load Key Exception:" + e.getMessage());
                return null;
            }
        } catch (IllegalArgumentException unused) {
            C12763b.m57457f(TAG, "base64 decode IllegalArgumentException");
            return null;
        } catch (Exception e2) {
            C12763b.m57457f(TAG, "base64 decode Exception" + e2.getMessage());
            return null;
        }
    }
}
