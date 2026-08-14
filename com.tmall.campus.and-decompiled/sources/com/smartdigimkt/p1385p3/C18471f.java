package com.smartdigimkt.p1385p3;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.smartdigimkt.p3.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C18471f implements Closeable {

    /* JADX INFO: renamed from: a */
    public final File f68272a;

    /* JADX INFO: renamed from: b */
    public final File f68273b;

    /* JADX INFO: renamed from: c */
    public final File f68274c;

    /* JADX INFO: renamed from: e */
    public final long f68276e;

    /* JADX INFO: renamed from: h */
    public BufferedWriter f68279h;

    /* JADX INFO: renamed from: j */
    public int f68281j;

    /* JADX INFO: renamed from: g */
    public long f68278g = 0;

    /* JADX INFO: renamed from: i */
    public final LinkedHashMap f68280i = new LinkedHashMap(0, 0.75f, true);

    /* JADX INFO: renamed from: k */
    public long f68282k = 0;

    /* JADX INFO: renamed from: l */
    public final ThreadPoolExecutor f68283l = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: m */
    public final CallableC18466a f68284m = new CallableC18466a(this);

    /* JADX INFO: renamed from: d */
    public final int f68275d = 1;

    /* JADX INFO: renamed from: f */
    public final int f68277f = 1;

    static {
        Charset.forName("UTF-8");
    }

    public C18471f(File file, long j) {
        this.f68272a = file;
        this.f68273b = new File(file, "journal");
        this.f68274c = new File(file, "journal.tmp");
        this.f68276e = j;
    }

    /* JADX INFO: renamed from: a */
    public static void m77442a(C18471f c18471f, C18468c c18468c, boolean z) {
        synchronized (c18471f) {
            try {
                C18469d c18469d = c18468c.f68263a;
                if (c18469d.f68269d != c18468c) {
                    throw new IllegalStateException();
                }
                if (z && !c18469d.f68268c) {
                    for (int i = 0; i < c18471f.f68277f; i++) {
                        if (!c18469d.m77439b(i).exists()) {
                            m77442a(c18468c.f68265c, c18468c, false);
                            throw new IllegalStateException("edit didn't create file " + i);
                        }
                    }
                }
                for (int i2 = 0; i2 < c18471f.f68277f; i2++) {
                    File fileM77439b = c18469d.m77439b(i2);
                    if (z) {
                        if (fileM77439b.exists()) {
                            File fileM77438a = c18469d.m77438a(i2);
                            fileM77439b.renameTo(fileM77438a);
                            long j = c18469d.f68267b[i2];
                            long length = fileM77438a.length();
                            c18469d.f68267b[i2] = length;
                            c18471f.f68278g = (c18471f.f68278g - j) + length;
                        }
                    } else if (fileM77439b.exists() && !fileM77439b.delete()) {
                        throw new IOException();
                    }
                }
                c18471f.f68281j++;
                c18469d.f68269d = null;
                if (c18469d.f68268c || z) {
                    c18469d.f68268c = true;
                    BufferedWriter bufferedWriter = c18471f.f68279h;
                    StringBuilder sb = new StringBuilder("CLEAN ");
                    sb.append(c18469d.f68266a);
                    StringBuilder sb2 = new StringBuilder();
                    for (long j2 : c18469d.f68267b) {
                        sb2.append(' ');
                        sb2.append(j2);
                    }
                    sb.append(sb2.toString());
                    sb.append('\n');
                    bufferedWriter.write(sb.toString());
                    if (z) {
                        c18471f.f68282k++;
                    }
                } else {
                    c18471f.f68280i.remove(c18469d.f68266a);
                    c18471f.f68279h.write("REMOVE " + c18469d.f68266a + '\n');
                }
                c18471f.f68279h.flush();
                if (c18471f.f68278g > c18471f.f68276e || c18471f.m77446a()) {
                    c18471f.f68283l.submit(c18471f.f68284m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m77444e(String str) {
        if (str.contains(TextNode.PADDING_TEXT) || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m77448b() throws IOException {
        File file = this.f68274c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.f68280i.values().iterator();
        while (it.hasNext()) {
            C18469d c18469d = (C18469d) it.next();
            int i = 0;
            if (c18469d.f68269d == null) {
                while (i < this.f68277f) {
                    this.f68278g += c18469d.f68267b[i];
                    i++;
                }
            } else {
                c18469d.f68269d = null;
                while (i < this.f68277f) {
                    File fileM77438a = c18469d.m77438a(i);
                    if (fileM77438a.exists() && !fileM77438a.delete()) {
                        throw new IOException();
                    }
                    File fileM77439b = c18469d.m77439b(i);
                    if (fileM77439b.exists() && !fileM77439b.delete()) {
                        throw new IOException();
                    }
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m77449c() {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f68273b), 8192);
        try {
            String strM77441a = m77441a(bufferedInputStream);
            String strM77441a2 = m77441a(bufferedInputStream);
            String strM77441a3 = m77441a(bufferedInputStream);
            String strM77441a4 = m77441a(bufferedInputStream);
            String strM77441a5 = m77441a(bufferedInputStream);
            if (!"libcore.io.DiskLruCache".equals(strM77441a) || !"1".equals(strM77441a2) || !Integer.toString(this.f68275d).equals(strM77441a3) || !Integer.toString(this.f68277f).equals(strM77441a4) || !"".equals(strM77441a5)) {
                throw new IOException("unexpected journal header: [" + strM77441a + ", " + strM77441a2 + ", " + strM77441a4 + ", " + strM77441a5 + "]");
            }
            while (true) {
                try {
                    try {
                        m77450c(m77441a(bufferedInputStream));
                    } catch (EOFException unused) {
                        bufferedInputStream.close();
                        return;
                    }
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused2) {
                    return;
                }
            }
        } catch (Throwable th) {
            try {
                bufferedInputStream.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused3) {
            }
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f68279h == null) {
                return;
            }
            Iterator it = new ArrayList(this.f68280i.values()).iterator();
            while (it.hasNext()) {
                C18468c c18468c = ((C18469d) it.next()).f68269d;
                if (c18468c != null) {
                    m77442a(c18468c.f68265c, c18468c, false);
                }
            }
            while (this.f68278g > this.f68276e) {
                m77452d((String) ((Map.Entry) this.f68280i.entrySet().iterator().next()).getKey());
            }
            this.f68279h.close();
            this.f68279h = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m77451d() {
        try {
            BufferedWriter bufferedWriter = this.f68279h;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(this.f68274c), 8192);
            bufferedWriter2.write("libcore.io.DiskLruCache");
            bufferedWriter2.write("\n");
            bufferedWriter2.write("1");
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f68275d));
            bufferedWriter2.write("\n");
            bufferedWriter2.write(Integer.toString(this.f68277f));
            bufferedWriter2.write("\n");
            bufferedWriter2.write("\n");
            for (C18469d c18469d : this.f68280i.values()) {
                if (c18469d.f68269d != null) {
                    bufferedWriter2.write("DIRTY " + c18469d.f68266a + '\n');
                } else {
                    StringBuilder sb = new StringBuilder("CLEAN ");
                    sb.append(c18469d.f68266a);
                    StringBuilder sb2 = new StringBuilder();
                    for (long j : c18469d.f68267b) {
                        sb2.append(' ');
                        sb2.append(j);
                    }
                    sb.append(sb2.toString());
                    sb.append('\n');
                    bufferedWriter2.write(sb.toString());
                }
            }
            bufferedWriter2.close();
            this.f68274c.renameTo(this.f68273b);
            this.f68279h = new BufferedWriter(new FileWriter(this.f68273b, true), 8192);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized C18470e m77447b(String str) {
        if (this.f68279h != null) {
            m77444e(str);
            C18469d c18469d = (C18469d) this.f68280i.get(str);
            if (c18469d == null) {
                return null;
            }
            if (!c18469d.f68268c) {
                return null;
            }
            InputStream[] inputStreamArr = new InputStream[this.f68277f];
            for (int i = 0; i < this.f68277f; i++) {
                try {
                    inputStreamArr[i] = new FileInputStream(c18469d.m77438a(i));
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
            this.f68281j++;
            this.f68279h.append((CharSequence) ("READ " + str + '\n'));
            if (m77446a()) {
                this.f68283l.submit(this.f68284m);
            }
            this.f68279h.flush();
            return new C18470e(inputStreamArr);
        }
        throw new IllegalStateException("cache is closed");
    }

    /* JADX INFO: renamed from: c */
    public final void m77450c(String str) throws IOException {
        String[] strArrSplit = str.split(TextNode.PADDING_TEXT);
        if (strArrSplit.length >= 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].equals("REMOVE") && strArrSplit.length == 2) {
                this.f68280i.remove(str2);
                return;
            }
            C18469d c18469d = (C18469d) this.f68280i.get(str2);
            if (c18469d == null) {
                c18469d = new C18469d(this, str2);
                this.f68280i.put(str2, c18469d);
            }
            if (strArrSplit[0].equals("CLEAN") && strArrSplit.length == this.f68277f + 2) {
                c18469d.f68268c = true;
                c18469d.f68269d = null;
                int length = strArrSplit.length;
                int length2 = strArrSplit.length;
                if (2 > length) {
                    throw new IllegalArgumentException();
                }
                if (2 <= length2) {
                    int i = length - 2;
                    int iMin = Math.min(i, length2 - 2);
                    Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                    System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                    String[] strArr = (String[]) objArr;
                    if (strArr.length == c18469d.f68270e.f68277f) {
                        for (int i2 = 0; i2 < strArr.length; i2++) {
                            try {
                                c18469d.f68267b[i2] = Long.parseLong(strArr[i2]);
                            } catch (NumberFormatException unused) {
                                throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                            }
                        }
                        return;
                    }
                    throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            if (strArrSplit[0].equals("DIRTY") && strArrSplit.length == 2) {
                c18469d.f68269d = new C18468c(this, c18469d);
                return;
            } else {
                if (!strArrSplit[0].equals("READ") || strArrSplit.length != 2) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m77452d(String str) {
        try {
            if (this.f68279h != null) {
                m77444e(str);
                C18469d c18469d = (C18469d) this.f68280i.get(str);
                if (c18469d != null && c18469d.f68269d == null) {
                    for (int i = 0; i < this.f68277f; i++) {
                        File fileM77438a = c18469d.m77438a(i);
                        if (fileM77438a.delete()) {
                            long j = this.f68278g;
                            long[] jArr = c18469d.f68267b;
                            this.f68278g = j - jArr[i];
                            jArr[i] = 0;
                        } else {
                            throw new IOException("failed to delete " + fileM77438a);
                        }
                    }
                    this.f68281j++;
                    this.f68279h.append((CharSequence) ("REMOVE " + str + '\n'));
                    this.f68280i.remove(str);
                    if (m77446a()) {
                        this.f68283l.submit(this.f68284m);
                    }
                    return;
                }
                return;
            }
            throw new IllegalStateException("cache is closed");
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m77441a(BufferedInputStream bufferedInputStream) throws IOException {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int i = bufferedInputStream.read();
            if (i == -1) {
                throw new EOFException();
            }
            if (i == 10) {
                int length = sb.length();
                if (length > 0) {
                    int i2 = length - 1;
                    if (sb.charAt(i2) == '\r') {
                        sb.setLength(i2);
                    }
                }
                return sb.toString();
            }
            sb.append((char) i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77443a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m77443a(file2);
                }
                if (!file2.delete()) {
                    throw new IOException("failed to delete file: " + file2);
                }
            }
            return;
        }
        throw new IllegalArgumentException("not a directory: " + file);
    }

    /* JADX INFO: renamed from: a */
    public static C18471f m77440a(File file, long j) throws IOException {
        if (j > 0) {
            C18471f c18471f = new C18471f(file, j);
            if (c18471f.f68273b.exists()) {
                try {
                    c18471f.m77449c();
                    c18471f.m77448b();
                    c18471f.f68279h = new BufferedWriter(new FileWriter(c18471f.f68273b, true), 8192);
                    return c18471f;
                } catch (IOException unused) {
                    c18471f.close();
                    m77443a(c18471f.f68272a);
                }
            }
            file.mkdirs();
            C18471f c18471f2 = new C18471f(file, j);
            c18471f2.m77451d();
            return c18471f2;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    /* JADX INFO: renamed from: a */
    public final C18468c m77445a(String str) {
        synchronized (this) {
            try {
                if (this.f68279h != null) {
                    m77444e(str);
                    C18469d c18469d = (C18469d) this.f68280i.get(str);
                    if (c18469d == null) {
                        c18469d = new C18469d(this, str);
                        this.f68280i.put(str, c18469d);
                    } else if (c18469d.f68269d != null) {
                        return null;
                    }
                    C18468c c18468c = new C18468c(this, c18469d);
                    c18469d.f68269d = c18468c;
                    this.f68279h.write("DIRTY " + str + '\n');
                    this.f68279h.flush();
                    return c18468c;
                }
                throw new IllegalStateException("cache is closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77446a() {
        int i = this.f68281j;
        return i >= 2000 && i >= this.f68280i.size();
    }
}
