package com.amap.api.col.p094s;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.amap.api.col.s.dl */
/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4209dl implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final Pattern f8710a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: b */
    public static final Charset f8711b = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: c */
    public static final Charset f8712c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: d */
    public static ThreadPoolExecutor f8713d;

    /* JADX INFO: renamed from: r */
    public static final ThreadFactory f8714r;

    /* JADX INFO: renamed from: t */
    public static final OutputStream f8715t;

    /* JADX INFO: renamed from: e */
    public final File f8716e;

    /* JADX INFO: renamed from: f */
    public final File f8717f;

    /* JADX INFO: renamed from: g */
    public final File f8718g;

    /* JADX INFO: renamed from: h */
    public final File f8719h;

    /* JADX INFO: renamed from: j */
    public long f8721j;

    /* JADX INFO: renamed from: m */
    public Writer f8724m;

    /* JADX INFO: renamed from: p */
    public int f8727p;

    /* JADX INFO: renamed from: l */
    public long f8723l = 0;

    /* JADX INFO: renamed from: n */
    public int f8725n = 1000;

    /* JADX INFO: renamed from: o */
    public final LinkedHashMap<String, c> f8726o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q */
    public long f8728q = 0;

    /* JADX INFO: renamed from: s */
    public final Callable<Void> f8729s = new Callable<Void>() { // from class: com.amap.api.col.s.dl.2
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void call() throws Exception {
            synchronized (C4209dl.this) {
                try {
                    if (C4209dl.this.f8724m == null) {
                        return null;
                    }
                    C4209dl.this.m6387k();
                    if (C4209dl.this.m6385i()) {
                        C4209dl.this.m6384h();
                        C4209dl.m6368e(C4209dl.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: i */
    public final int f8720i = 1;

    /* JADX INFO: renamed from: k */
    public final int f8722k = 1;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m6368e(C4209dl c4209dl) {
        c4209dl.f8727p = 0;
        return 0;
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.amap.api.col.s.dl.1

            /* JADX INFO: renamed from: a */
            public final AtomicInteger f8730a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "disklrucache#" + this.f8730a.getAndIncrement());
            }
        };
        f8714r = threadFactory;
        f8713d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        f8715t = new OutputStream() { // from class: com.amap.api.col.s.dl.3
            @Override // java.io.OutputStream
            public final void write(int i) throws IOException {
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0004 A[PHI: r0
  0x0004: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0002, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6375a(int i) {
        int i2 = 10;
        if (i < 10) {
            i = i2;
        } else {
            i2 = 10000;
            if (i > 10000) {
            }
        }
        this.f8725n = i;
    }

    /* JADX INFO: renamed from: e */
    public static ThreadPoolExecutor m6369e() {
        try {
            ThreadPoolExecutor threadPoolExecutor = f8713d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                f8713d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f8714r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f8713d;
    }

    public C4209dl(File file, long j) {
        this.f8716e = file;
        this.f8717f = new File(file, "journal");
        this.f8718g = new File(file, "journal.tmp");
        this.f8719h = new File(file, "journal.bkp");
        this.f8721j = j;
    }

    /* JADX INFO: renamed from: a */
    public static C4209dl m6357a(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m6362a(file2, file3, false);
            }
        }
        C4209dl c4209dl = new C4209dl(file, j);
        if (c4209dl.f8717f.exists()) {
            try {
                c4209dl.m6382f();
                c4209dl.m6383g();
                c4209dl.f8724m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c4209dl.f8717f, true), f8711b));
                return c4209dl;
            } catch (Throwable unused) {
                c4209dl.m6379c();
            }
        }
        file.mkdirs();
        C4209dl c4209dl2 = new C4209dl(file, j);
        c4209dl2.m6384h();
        return c4209dl2;
    }

    /* JADX INFO: renamed from: f */
    public final void m6382f() throws IOException {
        String strM6410a;
        String strSubstring;
        C4210dm c4210dm = new C4210dm(new FileInputStream(this.f8717f), f8711b);
        try {
            String strM6410a2 = c4210dm.m6410a();
            String strM6410a3 = c4210dm.m6410a();
            String strM6410a4 = c4210dm.m6410a();
            String strM6410a5 = c4210dm.m6410a();
            String strM6410a6 = c4210dm.m6410a();
            if (!"libcore.io.DiskLruCache".equals(strM6410a2) || !"1".equals(strM6410a3) || !Integer.toString(this.f8720i).equals(strM6410a4) || !Integer.toString(this.f8722k).equals(strM6410a5) || !"".equals(strM6410a6)) {
                throw new IOException("unexpected journal header: [" + strM6410a2 + ", " + strM6410a3 + ", " + strM6410a5 + ", " + strM6410a6 + "]");
            }
            byte b2 = 0;
            int i = 0;
            while (true) {
                try {
                    strM6410a = c4210dm.m6410a();
                    int iIndexOf = strM6410a.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strM6410a));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strM6410a.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strM6410a.substring(i2);
                        if (iIndexOf == 6 && strM6410a.startsWith("REMOVE")) {
                            this.f8726o.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strM6410a.substring(i2, iIndexOf2);
                    }
                    c cVar = this.f8726o.get(strSubstring);
                    if (cVar == null) {
                        cVar = new c(this, strSubstring, b2);
                        this.f8726o.put(strSubstring, cVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strM6410a.startsWith("CLEAN")) {
                        String[] strArrSplit = strM6410a.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
                        c.m6400a(cVar);
                        cVar.f8747e = null;
                        c.m6399a(cVar, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strM6410a.startsWith("DIRTY")) {
                        cVar.f8747e = new a(this, cVar, b2);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strM6410a.startsWith("READ")) {
                        break;
                    }
                    i++;
                } catch (EOFException unused) {
                    this.f8727p = i - this.f8726o.size();
                    m6360a(c4210dm);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strM6410a));
        } catch (Throwable th) {
            m6360a(c4210dm);
            throw th;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6383g() throws IOException {
        m6361a(this.f8718g);
        Iterator<c> it = this.f8726o.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.f8747e == null) {
                while (i < this.f8722k) {
                    this.f8723l += next.f8745c[i];
                    i++;
                }
            } else {
                next.f8747e = null;
                while (i < this.f8722k) {
                    m6361a(next.m6406a(i));
                    m6361a(next.m6408b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m6384h() throws IOException {
        try {
            Writer writer = this.f8724m;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8718g), f8711b));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f8720i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f8722k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (c cVar : this.f8726o.values()) {
                    if (cVar.f8747e != null) {
                        bufferedWriter.write("DIRTY " + cVar.f8744b + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + cVar.f8744b + cVar.m6407a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f8717f.exists()) {
                    m6362a(this.f8717f, this.f8719h, true);
                }
                m6362a(this.f8718g, this.f8717f, false);
                this.f8719h.delete();
                this.f8724m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f8717f, true), f8711b));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6361a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6362a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m6361a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized b m6373a(String str) throws IOException {
        InputStream inputStream;
        m6386j();
        m6370e(str);
        c cVar = this.f8726o.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f8746d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f8722k];
        for (int i = 0; i < this.f8722k; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.m6406a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f8722k && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    m6360a(inputStream);
                }
                return null;
            }
        }
        this.f8727p++;
        this.f8724m.append((CharSequence) ("READ " + str + '\n'));
        if (m6385i()) {
            m6369e().submit(this.f8729s);
        }
        return new b(this, str, cVar.f8748f, inputStreamArr, cVar.f8745c, (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public final a m6377b(String str) throws IOException {
        return m6381d(str);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized a m6381d(String str) throws IOException {
        try {
            m6386j();
            m6370e(str);
            c cVar = this.f8726o.get(str);
            byte b2 = 0;
            if (cVar == null) {
                cVar = new c(this, str, b2);
                this.f8726o.put(str, cVar);
            } else if (cVar.f8747e != null) {
                return null;
            }
            a aVar = new a(this, cVar, b2);
            cVar.f8747e = aVar;
            this.f8724m.write("DIRTY " + str + '\n');
            this.f8724m.flush();
            return aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m6374a() {
        return this.f8716e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m6376a(a aVar, boolean z) throws IOException {
        c cVar = aVar.f8733b;
        if (cVar.f8747e != aVar) {
            throw new IllegalStateException();
        }
        if (z && !cVar.f8746d) {
            for (int i = 0; i < this.f8722k; i++) {
                if (!aVar.f8734c[i]) {
                    aVar.m6394c();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!cVar.m6408b(i).exists()) {
                    aVar.m6394c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f8722k; i2++) {
            File fileM6408b = cVar.m6408b(i2);
            if (z) {
                if (fileM6408b.exists()) {
                    File fileM6406a = cVar.m6406a(i2);
                    fileM6408b.renameTo(fileM6406a);
                    long j = cVar.f8745c[i2];
                    long length = fileM6406a.length();
                    cVar.f8745c[i2] = length;
                    this.f8723l = (this.f8723l - j) + length;
                }
            } else {
                m6361a(fileM6408b);
            }
        }
        this.f8727p++;
        cVar.f8747e = null;
        if (cVar.f8746d | z) {
            c.m6400a(cVar);
            this.f8724m.write("CLEAN " + cVar.f8744b + cVar.m6407a() + '\n');
            if (z) {
                long j2 = this.f8728q;
                this.f8728q = 1 + j2;
                cVar.f8748f = j2;
            }
        } else {
            this.f8726o.remove(cVar.f8744b);
            this.f8724m.write("REMOVE " + cVar.f8744b + '\n');
        }
        this.f8724m.flush();
        if (this.f8723l > this.f8721j || m6385i()) {
            m6369e().submit(this.f8729s);
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m6385i() {
        int i = this.f8727p;
        return i >= 2000 && i >= this.f8726o.size();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m6380c(String str) throws IOException {
        try {
            m6386j();
            m6370e(str);
            c cVar = this.f8726o.get(str);
            if (cVar != null && cVar.f8747e == null) {
                for (int i = 0; i < this.f8722k; i++) {
                    File fileM6406a = cVar.m6406a(i);
                    if (fileM6406a.exists() && !fileM6406a.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileM6406a)));
                    }
                    this.f8723l -= cVar.f8745c[i];
                    cVar.f8745c[i] = 0;
                }
                this.f8727p++;
                this.f8724m.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f8726o.remove(str);
                if (m6385i()) {
                    m6369e().submit(this.f8729s);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m6386j() {
        if (this.f8724m == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m6378b() throws IOException {
        m6386j();
        m6387k();
        this.f8724m.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f8724m == null) {
                return;
            }
            for (c cVar : new ArrayList(this.f8726o.values())) {
                if (cVar.f8747e != null) {
                    cVar.f8747e.m6394c();
                }
            }
            m6387k();
            this.f8724m.close();
            this.f8724m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m6387k() throws IOException {
        while (true) {
            if (this.f8723l <= this.f8721j && this.f8726o.size() <= this.f8725n) {
                return;
            } else {
                m6380c(this.f8726o.entrySet().iterator().next().getKey());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m6379c() throws IOException {
        close();
        m6364b(this.f8716e);
    }

    /* JADX INFO: renamed from: e */
    public static void m6370e(String str) {
        if (f8710a.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dl$b */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class b implements Closeable {

        /* JADX INFO: renamed from: b */
        public final String f8739b;

        /* JADX INFO: renamed from: c */
        public final long f8740c;

        /* JADX INFO: renamed from: d */
        public final InputStream[] f8741d;

        /* JADX INFO: renamed from: e */
        public final long[] f8742e;

        public /* synthetic */ b(C4209dl c4209dl, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, inputStreamArr, jArr);
        }

        public b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f8739b = str;
            this.f8740c = j;
            this.f8741d = inputStreamArr;
            this.f8742e = jArr;
        }

        /* JADX INFO: renamed from: a */
        public final InputStream m6395a() {
            return this.f8741d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f8741d) {
                C4209dl.m6360a(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dl$a */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class a {

        /* JADX INFO: renamed from: b */
        public final c f8733b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f8734c;

        /* JADX INFO: renamed from: d */
        public boolean f8735d;

        /* JADX INFO: renamed from: e */
        public boolean f8736e;

        public /* synthetic */ a(C4209dl c4209dl, c cVar, byte b) {
            this(cVar);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ boolean m6391c(a aVar) {
            aVar.f8735d = true;
            return true;
        }

        public a(c cVar) {
            this.f8733b = cVar;
            this.f8734c = cVar.f8746d ? null : new boolean[C4209dl.this.f8722k];
        }

        /* JADX INFO: renamed from: a */
        public final OutputStream m6392a() throws IOException {
            FileOutputStream fileOutputStream;
            C25891a c25891a;
            if (C4209dl.this.f8722k <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + C4209dl.this.f8722k);
            }
            synchronized (C4209dl.this) {
                try {
                    if (this.f8733b.f8747e != this) {
                        throw new IllegalStateException();
                    }
                    byte b = 0;
                    if (!this.f8733b.f8746d) {
                        this.f8734c[0] = true;
                    }
                    File fileM6408b = this.f8733b.m6408b(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileM6408b);
                    } catch (FileNotFoundException unused) {
                        C4209dl.this.f8716e.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM6408b);
                        } catch (FileNotFoundException unused2) {
                            return C4209dl.f8715t;
                        }
                    }
                    c25891a = new C25891a(this, fileOutputStream, b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c25891a;
        }

        /* JADX INFO: renamed from: b */
        public final void m6393b() throws IOException {
            if (this.f8735d) {
                C4209dl.this.m6376a(this, false);
                C4209dl.this.m6380c(this.f8733b.f8744b);
            } else {
                C4209dl.this.m6376a(this, true);
            }
            this.f8736e = true;
        }

        /* JADX INFO: renamed from: c */
        public final void m6394c() throws IOException {
            C4209dl.this.m6376a(this, false);
        }

        /* JADX INFO: renamed from: com.amap.api.col.s.dl$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.java */
        public class C25891a extends FilterOutputStream {
            public /* synthetic */ C25891a(a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            public C25891a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.m6391c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.m6391c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.m6391c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.m6391c(a.this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m6364b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m6364b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6360a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.dl$c */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: b */
        public final String f8744b;

        /* JADX INFO: renamed from: c */
        public final long[] f8745c;

        /* JADX INFO: renamed from: d */
        public boolean f8746d;

        /* JADX INFO: renamed from: e */
        public a f8747e;

        /* JADX INFO: renamed from: f */
        public long f8748f;

        public /* synthetic */ c(C4209dl c4209dl, String str, byte b) {
            this(str);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m6400a(c cVar) {
            cVar.f8746d = true;
            return true;
        }

        public c(String str) {
            this.f8744b = str;
            this.f8745c = new long[C4209dl.this.f8722k];
        }

        /* JADX INFO: renamed from: a */
        public final String m6407a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f8745c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: a */
        public static IOException m6398a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: a */
        public final File m6406a(int i) {
            return new File(C4209dl.this.f8716e, this.f8744b + "." + i);
        }

        /* JADX INFO: renamed from: b */
        public final File m6408b(int i) {
            return new File(C4209dl.this.f8716e, this.f8744b + "." + i + ".tmp");
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m6399a(c cVar, String[] strArr) throws IOException {
            if (strArr.length != C4209dl.this.f8722k) {
                throw m6398a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    cVar.f8745c[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m6398a(strArr);
                }
            }
        }
    }
}
