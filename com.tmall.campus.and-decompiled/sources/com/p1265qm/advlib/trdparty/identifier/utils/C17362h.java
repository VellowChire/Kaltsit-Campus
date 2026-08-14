package com.p1265qm.advlib.trdparty.identifier.utils;

import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.h */
/* JADX INFO: loaded from: classes6.dex */
public class C17362h {
    /* JADX INFO: renamed from: a */
    public static byte[] m75991a(String str) {
        return m75992a(str, null);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m75992a(String str, byte[] bArr) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if ((bArr == null || bArr.length == 0) && TextUtils.isEmpty(str)) {
            return null;
        }
        if (bArr == null) {
            bArr = str.getBytes();
        }
        byte[] byteArray = new byte[0];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            gZIPOutputStream.write(bArr);
            byteArray = byteArrayOutputStream.toByteArray();
            C17371a.m76054a(gZIPOutputStream);
            C17371a.m76054a(byteArrayOutputStream);
        } catch (IOException e2) {
            e = e2;
            gZIPOutputStream2 = gZIPOutputStream;
            C17373a.m76069a((Throwable) e);
            C17371a.m76054a(gZIPOutputStream2);
            C17371a.m76054a(byteArrayOutputStream);
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            C17371a.m76054a(gZIPOutputStream2);
            C17371a.m76054a(byteArrayOutputStream);
            throw th;
        }
        return byteArray;
    }
}
