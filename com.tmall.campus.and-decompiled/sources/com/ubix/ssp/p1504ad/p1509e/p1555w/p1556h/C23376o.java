package com.ubix.ssp.p1504ad.p1509e.p1555w.p1556h;

import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.w.h.o */
/* JADX INFO: loaded from: classes7.dex */
public class C23376o {
    /* JADX INFO: renamed from: a */
    public static String m80477a(String str) {
        try {
            return m80478a(MessageDigest.getInstance("MD5").digest(str.getBytes()));
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m80478a(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (byte b : bArr) {
            stringBuffer.append(String.format("%02x", Byte.valueOf(b)));
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m80479a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.e("Error closing resource", e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m80480a(byte[] bArr, long j, int i) {
        C23373l.m80459a(bArr, "Buffer must be not null!");
        boolean z = false;
        C23373l.m80461a(j >= 0, "Data offset must be positive!");
        if (i >= 0 && i <= bArr.length) {
            z = true;
        }
        C23373l.m80461a(z, "Length must be in range [0..buffer.length]");
    }

    /* JADX INFO: renamed from: b */
    public static String m80481b(String str) {
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error decoding url", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m80482c(String str) {
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("Error encoding url", e);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m80483d(String str) {
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
        if (TextUtils.isEmpty(fileExtensionFromUrl)) {
            return null;
        }
        return singleton.getMimeTypeFromExtension(fileExtensionFromUrl);
    }
}
