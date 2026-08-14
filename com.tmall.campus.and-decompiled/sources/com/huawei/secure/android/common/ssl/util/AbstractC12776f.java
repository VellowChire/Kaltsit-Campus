package com.huawei.secure.android.common.ssl.util;

import android.database.Cursor;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12776f {

    /* JADX INFO: renamed from: a */
    private static final String f53914a = "IOUtil";

    /* JADX INFO: renamed from: b */
    private static final int f53915b = 4096;

    /* JADX INFO: renamed from: a */
    public static void m57527a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m57535b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m57524a(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: a */
    public static void m57532a(Reader reader) {
        m57528a((Closeable) reader);
    }

    /* JADX INFO: renamed from: a */
    public static void m57533a(Writer writer) {
        m57528a((Closeable) writer);
    }

    /* JADX INFO: renamed from: a */
    public static void m57530a(InputStream inputStream) {
        m57528a((Closeable) inputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m57531a(OutputStream outputStream) {
        m57528a((Closeable) outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m57528a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C12777g.m57539b(f53914a, "closeSecure IOException");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m57524a(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m57525a(inputStream, outputStream, new byte[4096]);
    }

    /* JADX INFO: renamed from: a */
    public static long m57525a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        long j = 0;
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return j;
            }
            outputStream.write(bArr, 0, i);
            j += (long) i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m57526a(byte[] bArr) throws IOException {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m57529a(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        C12777g.m57539b(f53914a, "deleteSecure exception");
    }

    /* JADX INFO: renamed from: a */
    public static void m57534a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m57529a(new File(str));
    }
}
