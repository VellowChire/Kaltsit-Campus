package com.meishu.sdk.core.loader;

import android.util.Base64;
import com.google.gson.Gson;
import com.meishu.sdk.activity.C15897a;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes5.dex */
public class AdParallelLoader {

    /* JADX INFO: renamed from: a */
    public static BigInteger f59871a = new BigInteger(1, new byte[]{1, 0, 1});

    /* JADX INFO: renamed from: b */
    public static BigInteger f59872b = new BigInteger(1, new byte[]{-62, -46, -40, 69, -27, 118, 33, -72, -76, -70, -47, -80, 13, 42, 44, -107, 77, -88, -72, -67, 121, 27, -126, -72, -96, -123, -52, 38, -69, -44, 110, 46, -78, 124, 20, 62, -88, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, -33, 21, -18, 117, -95, -45, -66, -50, -117, -26, -76, 56, 36, 114, -70, 101, 22, 68, -87, -123, -109, 4, -109, -100, -121, 77});

    /* JADX INFO: renamed from: c */
    public static SecureRandom f59873c = new SecureRandom();

    /* JADX INFO: renamed from: d */
    public static final Gson f59874d = new Gson();

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.AdParallelLoader$a */
    public class C15972a extends GZIPOutputStream {
        public C15972a(OutputStream outputStream) throws IOException {
            super(outputStream);
            ((GZIPOutputStream) this).def.setLevel(5);
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m71708a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        C15972a c15972a = new C15972a(byteArrayOutputStream);
        try {
            c15972a.write(bArr);
            c15972a.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            c15972a.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m71709b(byte[] bArr) {
        byte[] bArr2 = new byte[64];
        int length = bArr.length;
        int i = 64 - length;
        int i2 = 63 - length;
        System.arraycopy(bArr, 0, bArr2, i, bArr.length);
        bArr2[0] = 0;
        bArr2[1] = 2;
        bArr2[i2] = 0;
        for (int i3 = 2; i3 < i2; i3++) {
            bArr2[i3] = (byte) (f59873c.nextInt(255) + 1);
        }
        byte[] byteArray = new BigInteger(1, bArr2).modPow(f59871a, f59872b).toByteArray();
        PrintStream printStream = System.out;
        StringBuilder sbM71655a = C15897a.m71655a("L=");
        sbM71655a.append(byteArray.length);
        printStream.println(sbM71655a.toString());
        if (byteArray.length == 64) {
            return byteArray;
        }
        if (byteArray.length > 64) {
            return Arrays.copyOfRange(byteArray, byteArray.length - 64, byteArray.length);
        }
        int length2 = 64 - byteArray.length;
        System.arraycopy(byteArray, 0, bArr2, length2, byteArray.length);
        for (int i4 = 0; i4 < length2; i4++) {
            bArr2[i4] = 0;
        }
        return bArr2;
    }

    public static Map<String, String> wrapParams(Map<String, String> map) {
        try {
            return wrapParams(f59874d.toJson(map).getBytes("UTF-8"));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Map<String, String> wrapParams(byte[] bArr) {
        try {
            String hexString = Long.toHexString(((System.currentTimeMillis() / 3) * 3) + 2);
            byte[] bytes = hexString.getBytes();
            byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length + bytes.length);
            System.arraycopy(bytes, 0, bArrCopyOf, bArr.length, bytes.length);
            HashMap map = new HashMap();
            map.put("nonce", hexString);
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(bArrCopyOf);
            map.put(ProtocolConst.KEY_SIGNATURE, Base64.encodeToString(m71709b(bArrDigest), 10));
            try {
                byte[] bArrM71708a = m71708a(bArr);
                map.put("enc", "3");
                bArr = bArrM71708a;
            } catch (IOException unused) {
                map.put("enc", "1");
            }
            byte[] bArr2 = new byte[16];
            f59873c.nextBytes(bArr2);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, new SecretKeySpec(bArrDigest, "AES"), new IvParameterSpec(bArr2));
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            byte[] bArrCopyOf2 = Arrays.copyOf(bArrDoFinal, bArrDoFinal.length + 16);
            System.arraycopy(bArr2, 0, bArrCopyOf2, bArrDoFinal.length, 16);
            map.put("message", Base64.encodeToString(bArrCopyOf2, 10));
            return map;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
