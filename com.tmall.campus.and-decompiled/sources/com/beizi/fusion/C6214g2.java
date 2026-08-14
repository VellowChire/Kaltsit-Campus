package com.beizi.fusion;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.beizi.fusion.g2 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6214g2 implements InterfaceC6461oa {

    /* JADX INFO: renamed from: a */
    private final a f24047a;

    /* JADX INFO: renamed from: com.beizi.fusion.g2$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface a {
        /* JADX INFO: renamed from: a */
        String mo20792a();

        /* JADX INFO: renamed from: b */
        String mo20793b();
    }

    public C6214g2(a aVar) {
        this.f24047a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m21299a(byte[] bArr, a aVar) {
        if (aVar != null) {
            return m21298a(aVar.mo20793b(), aVar.mo20792a(), bArr);
        }
        AbstractC6556rm.m24195b("AesUtil", "configGenerate is null");
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m21302b(byte[] bArr, a aVar) {
        if (aVar != null) {
            return m21301b(aVar.mo20793b(), aVar.mo20792a(), bArr);
        }
        AbstractC6556rm.m24195b("AesUtil", "configGenerate is null");
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m21298a(String str, String str2, byte[] bArr) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m21301b(String str, String str2, byte[] bArr) {
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(str2.getBytes("UTF-8"));
            SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes("UTF-8"), "AES");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5PADDING");
            cipher.init(1, secretKeySpec, ivParameterSpec);
            return cipher.doFinal(bArr);
        } catch (Exception e) {
            AbstractC6556rm.m24193a(e);
            return null;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: a */
    public byte[] mo21303a(byte[] bArr) {
        return m21299a(bArr, this.f24047a);
    }

    /* JADX INFO: renamed from: a */
    public static String m21297a(String str) {
        try {
            Charset charset = StandardCharsets.UTF_8;
            return Base64.encodeToString(m21300a("666f430a0400462dbf62eb4e175186db".getBytes(charset), Base64.encode(str.getBytes(charset), 10)), 10);
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.beizi.fusion.InterfaceC6461oa
    /* JADX INFO: renamed from: b */
    public byte[] mo21304b(byte[] bArr) {
        return m21302b(bArr, this.f24047a);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m21300a(byte[] bArr, byte[] bArr2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        Cipher cipher = Cipher.getInstance("AES/CFB/NoPadding");
        int blockSize = cipher.getBlockSize();
        byte[] bArr3 = new byte[blockSize];
        new SecureRandom().nextBytes(bArr3);
        cipher.init(1, secretKeySpec, new IvParameterSpec(bArr3));
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        byte[] bArr4 = new byte[bArrDoFinal.length + blockSize];
        System.arraycopy(bArr3, 0, bArr4, 0, blockSize);
        System.arraycopy(bArrDoFinal, 0, bArr4, blockSize, bArrDoFinal.length);
        return bArr4;
    }
}
