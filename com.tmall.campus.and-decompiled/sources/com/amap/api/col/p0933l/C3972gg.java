package com.amap.api.col.p0933l;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.amap.api.col.3l.gg */
/* JADX INFO: compiled from: ConstConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3972gg {

    /* JADX INFO: renamed from: a */
    public static String f7025a = "9aj&#k81";

    /* JADX INFO: renamed from: b */
    public static String f7026b = "IaHR0cDovL2xvZ3MuYW1hcC5jb20vd3MvbG9nL3VwbG9hZD9wcm9kdWN0PSVzJnR5cGU9JXMmcGxhdGZvcm09JXMmY2hhbm5lbD0lcyZzaWduPSVz";

    /* JADX INFO: renamed from: c */
    public static byte[] f7027c = null;

    /* JADX INFO: renamed from: d */
    public static boolean f7028d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f7029e = false;

    /* JADX INFO: renamed from: k */
    public static String f7035k = "ADgAJQBdABEAbgAJAHcAFQCMAEEAzQBFARIAIQEzADkBbAA9AakAoQJKATEDewAJA4QADQORABFLWVc1a2NtOXBaQzV2Y3k1VFpYSjJhV05sVFdGdVlXZGxjZz09UVoyVjBVMlZ5ZG1salpRPT1JY0dodmJtVT1VYVhCb2IyNWxjM1ZpYVc1bWJ3PT1NWTI5dExtRnVaSEp2YVdRdWFXNTBaWEp1WVd3dWRHVnNaWEJvYjI1NUxrbFVaV3hsY0dodmJua2tVM1IxWWc9PVFZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOGtVM1IxWWc9PUdWRkpCVGxOQlExUkpUMDVmWjJWMFJHVjJhV05sU1dRPUVZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsVVpXeGxjR2h2Ym5rPUlZMjl0TG1GdVpISnZhV1F1YVc1MFpYSnVZV3d1ZEdWc1pYQm9iMjU1TGtsUWFHOXVaVk4xWWtsdVptOD1FSW10bGVTSTZJaVZ6SWl3aWNHeGhkR1p2Y20waU9pSmhibVJ5YjJsa0lpd2laR2wxSWpvaUpYTWlMQ0p3YTJjaU9pSWxjeUlzSW0xdlpHVnNJam9pSlhNaUxDSmhjSEJ1WVcxbElqb2lKWE1pTENKaGNIQjJaWEp6YVc5dUlqb2lKWE1pTENKemVYTjJaWEp6YVc5dUlqb2lKWE1pTEE9PVNJbXRsZVNJNklpVnpJaXdpY0d4aGRHWnZjbTBpT2lKaGJtUnliMmxrSWl3aVpHbDFJam9pSlhNaUxDSnRZV01pT2lJbGN5SXNJblJwWkNJNklpVnpJaXdpZFcxcFpIUWlPaUlsY3lJc0ltMWhiblZtWVdOMGRYSmxJam9pSlhNaUxDSmtaWFpwWTJVaU9pSWxjeUlzSW5OcGJTSTZJaVZ6SWl3aWNHdG5Jam9pSlhNaUxDSnRiMlJsYkNJNklpVnpJaXdpWVhCd2RtVnljMmx2YmlJNklpVnpJaXdpWVhCd2JtRnRaU0k2SWlWeklpd2liMkZwWkNJNklpVnpJaXdpWVdScGRTSTZJaVZ6SWl3aWIzTmZkbVZ5SWpvaUpYTWlMQ0poWVdsa0lqb2lKWE1pSVlXbGtQUT09TWZITmxjbWxoYkQwPVFZVzVrY205cFpGOXBaQT09";

    /* JADX INFO: renamed from: l */
    public static volatile ConcurrentHashMap<String, String> f7036l = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: f */
    public static final Integer f7030f = 1;

    /* JADX INFO: renamed from: g */
    public static final Integer f7031g = 2;

    /* JADX INFO: renamed from: h */
    public static final Integer f7032h = 3;

    /* JADX INFO: renamed from: i */
    public static final Integer f7033i = 4;

    /* JADX INFO: renamed from: j */
    public static final Integer f7034j = 5;

    /* JADX INFO: renamed from: a */
    public static byte[] m4703a(int i) {
        if (f7027c == null) {
            f7027c = C3949fk.m4447b(f7035k);
        }
        byte[] bArr = new byte[4];
        System.arraycopy(f7027c, i * 4, bArr, 0, 4);
        int i2 = ((bArr[0] & 255) * 256) + (bArr[1] & 255);
        int i3 = ((bArr[2] & 255) * 256) + (bArr[3] & 255);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(f7027c, i2, bArr2, 0, i3);
        return bArr2;
    }

    /* JADX INFO: renamed from: a */
    public static void m4702a(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                synchronized (f7036l) {
                    try {
                        if (f7036l == null) {
                            f7036l = new ConcurrentHashMap<>(8);
                        }
                        if (!f7036l.containsKey(str)) {
                            f7036l.put(str, str2);
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4701a(String str) {
        String str2 = "";
        try {
            synchronized (f7036l) {
                try {
                    if (f7036l != null && f7036l.containsKey(str)) {
                        str2 = f7036l.get(str);
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
        return str2;
    }
}
