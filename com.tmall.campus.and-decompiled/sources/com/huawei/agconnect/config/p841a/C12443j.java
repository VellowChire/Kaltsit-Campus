package com.huawei.agconnect.config.p841a;

import android.util.Log;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.j */
/* JADX INFO: loaded from: classes4.dex */
public final class C12443j {
    /* JADX INFO: renamed from: a */
    public static String m56092a(InputStream inputStream, String str) throws IOException {
        StringWriter stringWriter = new StringWriter();
        m56094a(new InputStreamReader(inputStream, str), stringWriter);
        return stringWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m56093a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Log.e("Utils", "Exception when closing the 'Closeable'.");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m56094a(Reader reader, Writer writer) throws IOException {
        m56095a(reader, writer, new char[4096]);
    }

    /* JADX INFO: renamed from: a */
    public static void m56095a(Reader reader, Writer writer, char[] cArr) throws IOException {
        while (true) {
            int i = reader.read(cArr);
            if (-1 == i) {
                return;
            } else {
                writer.write(cArr, 0, i);
            }
        }
    }
}
