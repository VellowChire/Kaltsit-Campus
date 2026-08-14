package com.huawei.secure.android.common.encrypt.utils;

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

/* JADX INFO: renamed from: com.huawei.secure.android.common.encrypt.utils.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12762a {

    /* JADX INFO: renamed from: S */
    private static final int f53795S = 4096;
    private static final String TAG = "IOUtil";

    /* JADX INFO: renamed from: a */
    public static void m57442a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m57446a(Reader reader) {
        m57443a((Closeable) reader);
    }

    /* JADX INFO: renamed from: a */
    public static void m57447a(Writer writer) {
        m57443a((Closeable) writer);
    }

    /* JADX INFO: renamed from: a */
    public static void m57444a(InputStream inputStream) {
        m57443a((Closeable) inputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m57445a(OutputStream outputStream) {
        m57443a((Closeable) outputStream);
    }

    /* JADX INFO: renamed from: a */
    public static void m57443a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                C12763b.m57457f(TAG, "closeSecure IOException");
            }
        }
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) throws IOException {
        return m57441a(inputStream, outputStream, new byte[4096]);
    }

    /* JADX INFO: renamed from: a */
    public static long m57441a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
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

    /* JADX INFO: renamed from: b */
    public static byte[] m57449b(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        copy(inputStream, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: f */
    public static InputStream m57450f(byte[] bArr) throws IOException {
        return new ByteArrayInputStream(bArr);
    }

    /* JADX INFO: renamed from: b */
    public static void m57448b(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        C12763b.m57457f(TAG, "deleteSecure exception");
    }

    /* JADX INFO: renamed from: h */
    public static void m57451h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m57448b(new File(str));
    }
}
