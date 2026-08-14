package com.beizi.fusion;

import android.text.TextUtils;
import java.util.UUID;
import java.util.zip.CRC32;

/* JADX INFO: renamed from: com.beizi.fusion.qn */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6530qn {
    /* JADX INFO: renamed from: a */
    public static String m24024a() {
        return m24028e();
    }

    /* JADX INFO: renamed from: b */
    public static String m24025b() {
        return m24029f();
    }

    /* JADX INFO: renamed from: c */
    public static String m24026c() {
        return m24028e();
    }

    /* JADX INFO: renamed from: d */
    public static String m24027d() {
        return m24028e();
    }

    /* JADX INFO: renamed from: e */
    private static String m24028e() {
        String string = UUID.randomUUID().toString();
        String strM24641a = AbstractC6607th.m24641a(string);
        return TextUtils.isEmpty(strM24641a) ? string : strM24641a;
    }

    /* JADX INFO: renamed from: f */
    private static String m24029f() {
        String string = UUID.randomUUID().toString();
        String strM24642b = AbstractC6607th.m24642b(string);
        return TextUtils.isEmpty(strM24642b) ? string : strM24642b;
    }

    /* JADX INFO: renamed from: a */
    public static int m24023a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        byte[] bytes = str.getBytes();
        CRC32 crc32 = new CRC32();
        crc32.update(bytes);
        return ((int) (crc32.getValue() % 100)) + 1;
    }
}
