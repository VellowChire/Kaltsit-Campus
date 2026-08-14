package com.octopus.p1218ad.internal.p1260c;

import androidx.annotation.Nullable;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.p */
/* JADX INFO: compiled from: StringUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17248p {
    /* JADX INFO: renamed from: a */
    public static boolean m75148a(@Nullable String str) {
        return str == null || str.length() == 0;
    }

    /* JADX INFO: renamed from: b */
    public static String m75149b(String str) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(str.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & 255;
                if (i < 16) {
                    sb.append("0");
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UnsupportedEncodingException", e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException("NoSuchAlgorithmException", e2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m75147a() {
        String strM75149b = m75149b(UUID.randomUUID().toString());
        C17177f.m74449a("OctopusAd", "createRequestId:" + strM75149b);
        return strM75149b;
    }
}
