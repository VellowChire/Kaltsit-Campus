package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import anet.channel.util.ByteCounterInputStream;
import com.huawei.secure.android.common.encrypt.utils.C12762a;
import com.huawei.secure.android.common.encrypt.utils.C12763b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FileSHA256 {
    private static final String TAG = "FileSHA256";

    /* JADX INFO: renamed from: i */
    private static final String f53742i = "";

    /* JADX INFO: renamed from: p */
    private static final int f53743p = 8192;

    /* JADX INFO: renamed from: q */
    private static final String f53744q = "SHA-256";

    /* JADX INFO: renamed from: r */
    private static final String[] f53745r = {f53744q, "SHA-384", "SHA-512"};

    public static String fileSHA256Encrypt(File file) {
        return fileSHAEncrypt(file, f53744q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String fileSHAEncrypt(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        byte[] bArr;
        boolean z;
        if (TextUtils.isEmpty(str) || !m57412d(str)) {
            C12763b.m57457f(TAG, "algorithm is empty or not safe");
            return "";
        }
        if (!m57411a(file)) {
            C12763b.m57457f(TAG, "file is not valid");
            return "";
        }
        ByteCounterInputStream byteCounterInputStream = 0;
        strByteArray2HexStr = null;
        strByteArray2HexStr = null;
        String strByteArray2HexStr = null;
        try {
            try {
                messageDigest = MessageDigest.getInstance(str);
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th) {
                th = th;
                byteCounterInputStream = "";
                C12762a.m57444a((InputStream) byteCounterInputStream);
                throw th;
            }
        } catch (IOException e) {
            e = e;
            fileInputStream = null;
        } catch (NoSuchAlgorithmException e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            C12762a.m57444a((InputStream) byteCounterInputStream);
            throw th;
        }
        try {
            bArr = new byte[8192];
            z = false;
        } catch (IOException e3) {
            e = e3;
            C12763b.m57457f(TAG, "IOException" + e.getMessage());
        } catch (NoSuchAlgorithmException e4) {
            e = e4;
            C12763b.m57457f(TAG, "NoSuchAlgorithmException" + e.getMessage());
        }
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i <= 0) {
                break;
            }
            messageDigest.update(bArr, 0, i);
            z = true;
            C12762a.m57444a((InputStream) fileInputStream);
            return strByteArray2HexStr;
        }
        if (z) {
            strByteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
        }
        C12762a.m57444a((InputStream) fileInputStream);
        return strByteArray2HexStr;
    }

    public static String inputStreamSHA256Encrypt(InputStream inputStream) {
        if (inputStream == null) {
            return "";
        }
        return inputStreamSHAEncrypt(inputStream, f53744q);
    }

    public static String inputStreamSHAEncrypt(InputStream inputStream, String str) {
        MessageDigest messageDigest;
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[8192];
        try {
            try {
                messageDigest = MessageDigest.getInstance(str);
            } catch (IOException | NoSuchAlgorithmException unused) {
                C12763b.m57457f(TAG, "inputstraem exception");
                C12762a.m57444a(inputStream);
                return "";
            }
        } catch (Throwable th) {
            C12762a.m57444a(inputStream);
            throw th;
        }
        while (true) {
            int i = inputStream.read(bArr);
            if (i < 0) {
                String strByteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
                C12762a.m57444a(inputStream);
                return strByteArray2HexStr;
            }
            if (i > 0) {
                messageDigest.update(bArr, 0, i);
            }
            C12762a.m57444a(inputStream);
            throw th;
        }
    }

    public static boolean validateFileSHA256(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(fileSHA256Encrypt(file));
    }

    public static boolean validateFileSHA(File file, String str, String str2) {
        if (TextUtils.isEmpty(str) || !m57412d(str2)) {
            C12763b.m57457f(TAG, "hash value is null || algorithm is illegal");
            return false;
        }
        return str.equals(fileSHAEncrypt(file, str2));
    }

    public static boolean validateInputStreamSHA256(InputStream inputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(inputStreamSHA256Encrypt(inputStream));
    }

    public static boolean validateInputStreamSHA(InputStream inputStream, String str, String str2) {
        if (TextUtils.isEmpty(str) || !m57412d(str2)) {
            C12763b.m57457f(TAG, "hash value is null || algorithm is illegal");
            return false;
        }
        return str.equals(inputStreamSHAEncrypt(inputStream, str2));
    }

    /* JADX INFO: renamed from: a */
    private static boolean m57411a(File file) {
        return file != null && file.exists() && file.length() > 0;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m57412d(String str) {
        for (String str2 : f53745r) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }
}
