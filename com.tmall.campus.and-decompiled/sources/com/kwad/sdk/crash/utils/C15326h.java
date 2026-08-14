package com.kwad.sdk.crash.utils;

import android.content.Context;
import android.os.StatFs;
import android.text.TextUtils;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C15326h {
    public static final char bgq = File.separatorChar;
    public static final String bgr;

    static {
        PrintWriter printWriter;
        Throwable th;
        StringBuilderWriter stringBuilderWriter;
        Exception e;
        String string;
        try {
            stringBuilderWriter = new StringBuilderWriter(4);
            try {
                printWriter = new PrintWriter(stringBuilderWriter);
                try {
                    try {
                        printWriter.println();
                        string = stringBuilderWriter.toString();
                        C15320b.closeQuietly(printWriter);
                        C15320b.closeQuietly(stringBuilderWriter);
                    } catch (Exception e2) {
                        e = e2;
                        e.printStackTrace();
                        C15320b.closeQuietly(printWriter);
                        C15320b.closeQuietly(stringBuilderWriter);
                        string = "\n";
                    }
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(printWriter);
                    C15320b.closeQuietly(stringBuilderWriter);
                    throw th;
                }
            } catch (Exception e3) {
                printWriter = null;
                e = e3;
            } catch (Throwable th3) {
                printWriter = null;
                th = th3;
                C15320b.closeQuietly(printWriter);
                C15320b.closeQuietly(stringBuilderWriter);
                throw th;
            }
        } catch (Exception e4) {
            printWriter = null;
            e = e4;
            stringBuilderWriter = null;
        } catch (Throwable th4) {
            printWriter = null;
            th = th4;
            stringBuilderWriter = null;
        }
        bgr = string;
    }

    /* JADX INFO: renamed from: c */
    public static String m69883c(InputStream inputStream) throws Throwable {
        InputStreamReader inputStreamReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            inputStreamReader = new InputStreamReader(inputStream);
            try {
                bufferedReader = new BufferedReader(inputStreamReader, 1024);
                try {
                    String strM69878a = m69878a(bufferedReader);
                    C15320b.closeQuietly(bufferedReader);
                    C15320b.closeQuietly(inputStreamReader);
                    return strM69878a;
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(bufferedReader);
                    C15320b.closeQuietly(inputStreamReader);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            inputStreamReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m69878a(Reader reader) throws Throwable {
        StringWriter stringWriter;
        Throwable th;
        StringWriter stringWriter2 = new StringWriter();
        try {
            stringWriter = new StringWriter();
        } catch (Throwable th2) {
            stringWriter = stringWriter2;
            th = th2;
        }
        try {
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    String string = stringWriter.toString();
                    C15320b.closeQuietly(reader);
                    C15320b.closeQuietly(stringWriter);
                    return string;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            C15320b.closeQuietly(reader);
            C15320b.closeQuietly(stringWriter);
            throw th;
        }
    }

    /* JADX INFO: renamed from: J */
    public static String m69870J(File file) {
        return m69878a(new InputStreamReader(new BufferedInputStream(new FileInputStream(file)), C15319a.UTF_8));
    }

    public static long getAvailableBytes(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m69871K(new File(str));
    }

    /* JADX INFO: renamed from: K */
    public static long m69871K(File file) {
        try {
            if (!file.exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return statFs.getBlockSizeLong() * statFs.getAvailableBlocksLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long getTotalBytes(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return m69872L(new File(str));
    }

    /* JADX INFO: renamed from: L */
    public static long m69872L(File file) {
        try {
            if (!file.exists()) {
                return 0L;
            }
            StatFs statFs = new StatFs(file.getAbsolutePath());
            return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m69887k(String str, String str2, boolean z) {
        FileWriter fileWriter;
        try {
            File file = new File(str);
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
            fileWriter = new FileWriter(str, false);
        } catch (Throwable unused) {
            fileWriter = null;
        }
        try {
            fileWriter.write(str2);
            fileWriter.flush();
            C15320b.closeQuietly(fileWriter);
        } catch (Throwable unused2) {
            C15320b.closeQuietly(fileWriter);
        }
    }

    /* JADX INFO: renamed from: O */
    public static String m69873O(Context context, String str) {
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            return m69877a(inputStreamOpen, C15319a.m69820a(Charset.defaultCharset()));
        } finally {
            C15320b.closeQuietly(inputStreamOpen);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m69884d(InputStream inputStream) {
        return m69877a(inputStream, Charset.defaultCharset());
    }

    /* JADX INFO: renamed from: a */
    public static String m69877a(InputStream inputStream, Charset charset) {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        m69879a(inputStream, stringBuilderWriter, charset);
        return stringBuilderWriter.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m69882b(Reader reader) {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        m69874a(reader, stringBuilderWriter);
        return stringBuilderWriter.toString();
    }

    /* JADX INFO: renamed from: a */
    public static void m69880a(String str, OutputStream outputStream, Charset charset) throws IOException {
        if (str != null) {
            outputStream.write(str.getBytes(C15319a.m69820a(charset)));
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m69885e(InputStream inputStream, OutputStream outputStream) {
        long jM69886f = m69886f(inputStream, outputStream);
        if (jM69886f > 2147483647L) {
            return -1;
        }
        return (int) jM69886f;
    }

    /* JADX INFO: renamed from: f */
    private static long m69886f(InputStream inputStream, OutputStream outputStream) {
        return m69875a(inputStream, outputStream, new byte[4096]);
    }

    /* JADX INFO: renamed from: a */
    private static long m69875a(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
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
    private static void m69879a(InputStream inputStream, Writer writer, Charset charset) {
        m69874a(new InputStreamReader(inputStream, C15319a.m69820a(charset)), writer);
    }

    /* JADX INFO: renamed from: a */
    private static int m69874a(Reader reader, Writer writer) {
        long jM69881b = m69881b(reader, writer);
        if (jM69881b > 2147483647L) {
            return -1;
        }
        return (int) jM69881b;
    }

    /* JADX INFO: renamed from: b */
    private static long m69881b(Reader reader, Writer writer) {
        return m69876a(reader, writer, new char[4096]);
    }

    /* JADX INFO: renamed from: a */
    private static long m69876a(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j = 0;
        while (true) {
            int i = reader.read(cArr);
            if (-1 == i) {
                return j;
            }
            writer.write(cArr, 0, i);
            j += (long) i;
        }
    }

    public static String inputStream2String(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray());
                    C15320b.closeQuietly(inputStream);
                    C15320b.closeQuietly(byteArrayOutputStream);
                    return str;
                }
            } catch (IOException unused) {
                C15320b.closeQuietly(inputStream);
                C15320b.closeQuietly(byteArrayOutputStream);
                return null;
            } catch (Throwable th) {
                C15320b.closeQuietly(inputStream);
                C15320b.closeQuietly(byteArrayOutputStream);
                throw th;
            }
        }
    }
}
