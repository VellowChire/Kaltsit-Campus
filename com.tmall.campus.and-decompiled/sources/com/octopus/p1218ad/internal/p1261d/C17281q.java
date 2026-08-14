package com.octopus.p1218ad.internal.p1261d;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.io.Closeable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.q */
/* JADX INFO: compiled from: ProxyCacheUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17281q {
    /* JADX INFO: renamed from: a */
    public static String m75311a(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }

    /* JADX INFO: renamed from: a */
    public static void m75314a(byte[] bArr, long j, int i) {
        C17278n.m75293a(bArr, "Buffer must be not null!");
        boolean z = false;
        C17278n.m75295a(j >= 0, "Data offset must be positive!");
        if (i >= 0 && i <= bArr.length) {
            z = true;
        }
        C17278n.m75295a(z, "Length must be in range [0..buffer.length]");
    }

    /* JADX INFO: renamed from: b */
    public static String m75315b(String str) {
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m75316c(String str) {
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75313a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e) {
                C17238f.m75099b(C17238f.f63751t, "Error closing resource", e);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m75317d(String str) {
        try {
            return m75312a(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m75312a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
        }
        return stringBuffer.toString();
    }
}
