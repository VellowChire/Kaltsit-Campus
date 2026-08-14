package com.amap.api.col.p0933l;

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

/* JADX INFO: renamed from: com.amap.api.col.3l.hq */
/* JADX INFO: compiled from: DiskLruCache.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4009hq implements Closeable {

    /* JADX INFO: renamed from: a */
    public static final Pattern f7201a = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: b */
    public static final Charset f7202b = Charset.forName("US-ASCII");

    /* JADX INFO: renamed from: c */
    public static final Charset f7203c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: d */
    public static ThreadPoolExecutor f7204d;

    /* JADX INFO: renamed from: r */
    public static final ThreadFactory f7205r;

    /* JADX INFO: renamed from: t */
    public static final OutputStream f7206t;

    /* JADX INFO: renamed from: e */
    public final File f7207e;

    /* JADX INFO: renamed from: f */
    public final File f7208f;

    /* JADX INFO: renamed from: g */
    public final File f7209g;

    /* JADX INFO: renamed from: h */
    public final File f7210h;

    /* JADX INFO: renamed from: j */
    public long f7212j;

    /* JADX INFO: renamed from: m */
    public Writer f7215m;

    /* JADX INFO: renamed from: p */
    public int f7218p;

    /* JADX INFO: renamed from: l */
    public long f7214l = 0;

    /* JADX INFO: renamed from: n */
    public int f7216n = 1000;

    /* JADX INFO: renamed from: o */
    public final LinkedHashMap<String, c> f7217o = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: q */
    public long f7219q = 0;

    /* JADX INFO: renamed from: s */
    public final Callable<Void> f7220s = new Callable<Void>() { // from class: com.amap.api.col.3l.hq.2
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void call() throws Exception {
            synchronized (C4009hq.this) {
                try {
                    if (C4009hq.this.f7215m == null) {
                        return null;
                    }
                    C4009hq.this.m4938l();
                    if (C4009hq.this.m4936j()) {
                        C4009hq.this.m4935i();
                        C4009hq.m4918e(C4009hq.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: i */
    public final int f7211i = 1;

    /* JADX INFO: renamed from: k */
    public final int f7213k = 1;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m4918e(C4009hq c4009hq) {
        c4009hq.f7218p = 0;
        return 0;
    }

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.amap.api.col.3l.hq.1

            /* JADX INFO: renamed from: a */
            public final AtomicInteger f7221a = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new Thread(runnable, "disklrucache#" + this.f7221a.getAndIncrement());
            }
        };
        f7205r = threadFactory;
        f7204d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
        f7206t = new OutputStream() { // from class: com.amap.api.col.3l.hq.3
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
    public final void m4925a(int i) {
        int i2 = 10;
        if (i < 10) {
            i = i2;
        } else {
            i2 = 10000;
            if (i > 10000) {
            }
        }
        this.f7216n = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m4909a() {
        ThreadPoolExecutor threadPoolExecutor = f7204d;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            return;
        }
        f7204d.shutdown();
    }

    /* JADX INFO: renamed from: f */
    public static ThreadPoolExecutor m4922f() {
        try {
            ThreadPoolExecutor threadPoolExecutor = f7204d;
            if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
                f7204d = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(256), f7205r);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return f7204d;
    }

    public C4009hq(File file, long j) {
        this.f7207e = file;
        this.f7208f = new File(file, "journal");
        this.f7209g = new File(file, "journal.tmp");
        this.f7210h = new File(file, "journal.bkp");
        this.f7212j = j;
    }

    /* JADX INFO: renamed from: a */
    public static C4009hq m4907a(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m4913a(file2, file3, false);
            }
        }
        C4009hq c4009hq = new C4009hq(file, j);
        if (c4009hq.f7208f.exists()) {
            try {
                c4009hq.m4933g();
                c4009hq.m4934h();
                c4009hq.f7215m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c4009hq.f7208f, true), f7202b));
                return c4009hq;
            } catch (Throwable unused) {
                c4009hq.m4932d();
            }
        }
        file.mkdirs();
        C4009hq c4009hq2 = new C4009hq(file, j);
        c4009hq2.m4935i();
        return c4009hq2;
    }

    /* JADX INFO: renamed from: g */
    public final void m4933g() throws IOException {
        String strM4961a;
        String strSubstring;
        C4010hr c4010hr = new C4010hr(new FileInputStream(this.f7208f), f7202b);
        try {
            String strM4961a2 = c4010hr.m4961a();
            String strM4961a3 = c4010hr.m4961a();
            String strM4961a4 = c4010hr.m4961a();
            String strM4961a5 = c4010hr.m4961a();
            String strM4961a6 = c4010hr.m4961a();
            if (!"libcore.io.DiskLruCache".equals(strM4961a2) || !"1".equals(strM4961a3) || !Integer.toString(this.f7211i).equals(strM4961a4) || !Integer.toString(this.f7213k).equals(strM4961a5) || !"".equals(strM4961a6)) {
                throw new IOException("unexpected journal header: [" + strM4961a2 + ", " + strM4961a3 + ", " + strM4961a5 + ", " + strM4961a6 + "]");
            }
            byte b2 = 0;
            int i = 0;
            while (true) {
                try {
                    strM4961a = c4010hr.m4961a();
                    int iIndexOf = strM4961a.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strM4961a));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strM4961a.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strM4961a.substring(i2);
                        if (iIndexOf == 6 && strM4961a.startsWith("REMOVE")) {
                            this.f7217o.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strM4961a.substring(i2, iIndexOf2);
                    }
                    c cVar = this.f7217o.get(strSubstring);
                    if (cVar == null) {
                        cVar = new c(this, strSubstring, b2);
                        this.f7217o.put(strSubstring, cVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strM4961a.startsWith("CLEAN")) {
                        String[] strArrSplit = strM4961a.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
                        c.m4951a(cVar);
                        cVar.f7238e = null;
                        c.m4950a(cVar, strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strM4961a.startsWith("DIRTY")) {
                        cVar.f7238e = new a(this, cVar, b2);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strM4961a.startsWith("READ")) {
                        break;
                    }
                    i++;
                } catch (EOFException unused) {
                    this.f7218p = i - this.f7217o.size();
                    m4911a(c4010hr);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strM4961a));
        } catch (Throwable th) {
            m4911a(c4010hr);
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m4934h() throws IOException {
        m4912a(this.f7209g);
        Iterator<c> it = this.f7217o.values().iterator();
        while (it.hasNext()) {
            c next = it.next();
            int i = 0;
            if (next.f7238e == null) {
                while (i < this.f7213k) {
                    this.f7214l += next.f7236c[i];
                    i++;
                }
            } else {
                next.f7238e = null;
                while (i < this.f7213k) {
                    m4912a(next.m4957a(i));
                    m4912a(next.m4959b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m4935i() throws IOException {
        try {
            Writer writer = this.f7215m;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7209g), f7202b));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f7211i));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f7213k));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (c cVar : this.f7217o.values()) {
                    if (cVar.f7238e != null) {
                        bufferedWriter.write("DIRTY " + cVar.f7235b + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + cVar.f7235b + cVar.m4958a() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f7208f.exists()) {
                    m4913a(this.f7208f, this.f7210h, true);
                }
                m4913a(this.f7209g, this.f7208f, false);
                this.f7210h.delete();
                this.f7215m = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f7208f, true), f7202b));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4912a(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4913a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m4912a(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized b m4924a(String str) throws IOException {
        InputStream inputStream;
        m4937k();
        m4920e(str);
        c cVar = this.f7217o.get(str);
        if (cVar == null) {
            return null;
        }
        if (!cVar.f7237d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f7213k];
        for (int i = 0; i < this.f7213k; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(cVar.m4957a(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f7213k && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    m4911a(inputStream);
                }
                return null;
            }
        }
        this.f7218p++;
        this.f7215m.append((CharSequence) ("READ " + str + '\n'));
        if (m4936j()) {
            m4922f().submit(this.f7220s);
        }
        return new b(this, str, cVar.f7239f, inputStreamArr, cVar.f7236c, (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public final a m4927b(String str) throws IOException {
        return m4931d(str);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized a m4931d(String str) throws IOException {
        try {
            m4937k();
            m4920e(str);
            c cVar = this.f7217o.get(str);
            byte b2 = 0;
            if (cVar == null) {
                cVar = new c(this, str, b2);
                this.f7217o.put(str, cVar);
            } else if (cVar.f7238e != null) {
                return null;
            }
            a aVar = new a(this, cVar, b2);
            cVar.f7238e = aVar;
            this.f7215m.write("DIRTY " + str + '\n');
            this.f7215m.flush();
            return aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final File m4928b() {
        return this.f7207e;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m4926a(a aVar, boolean z) throws IOException {
        c cVar = aVar.f7224b;
        if (cVar.f7238e != aVar) {
            throw new IllegalStateException();
        }
        if (z && !cVar.f7237d) {
            for (int i = 0; i < this.f7213k; i++) {
                if (!aVar.f7225c[i]) {
                    aVar.m4945c();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!cVar.m4959b(i).exists()) {
                    aVar.m4945c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f7213k; i2++) {
            File fileM4959b = cVar.m4959b(i2);
            if (z) {
                if (fileM4959b.exists()) {
                    File fileM4957a = cVar.m4957a(i2);
                    fileM4959b.renameTo(fileM4957a);
                    long j = cVar.f7236c[i2];
                    long length = fileM4957a.length();
                    cVar.f7236c[i2] = length;
                    this.f7214l = (this.f7214l - j) + length;
                }
            } else {
                m4912a(fileM4959b);
            }
        }
        this.f7218p++;
        cVar.f7238e = null;
        if (cVar.f7237d | z) {
            c.m4951a(cVar);
            this.f7215m.write("CLEAN " + cVar.f7235b + cVar.m4958a() + '\n');
            if (z) {
                long j2 = this.f7219q;
                this.f7219q = 1 + j2;
                cVar.f7239f = j2;
            }
        } else {
            this.f7217o.remove(cVar.f7235b);
            this.f7215m.write("REMOVE " + cVar.f7235b + '\n');
        }
        this.f7215m.flush();
        if (this.f7214l > this.f7212j || m4936j()) {
            m4922f().submit(this.f7220s);
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m4936j() {
        int i = this.f7218p;
        return i >= 2000 && i >= this.f7217o.size();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m4930c(String str) throws IOException {
        try {
            m4937k();
            m4920e(str);
            c cVar = this.f7217o.get(str);
            if (cVar != null && cVar.f7238e == null) {
                for (int i = 0; i < this.f7213k; i++) {
                    File fileM4957a = cVar.m4957a(i);
                    if (fileM4957a.exists() && !fileM4957a.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileM4957a)));
                    }
                    this.f7214l -= cVar.f7236c[i];
                    cVar.f7236c[i] = 0;
                }
                this.f7218p++;
                this.f7215m.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f7217o.remove(str);
                if (m4936j()) {
                    m4922f().submit(this.f7220s);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4937k() {
        if (this.f7215m == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m4929c() throws IOException {
        m4937k();
        m4938l();
        this.f7215m.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        try {
            if (this.f7215m == null) {
                return;
            }
            for (c cVar : new ArrayList(this.f7217o.values())) {
                if (cVar.f7238e != null) {
                    cVar.f7238e.m4945c();
                }
            }
            m4938l();
            this.f7215m.close();
            this.f7215m = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4938l() throws IOException {
        while (true) {
            if (this.f7214l <= this.f7212j && this.f7217o.size() <= this.f7216n) {
                return;
            } else {
                m4930c(this.f7217o.entrySet().iterator().next().getKey());
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4932d() throws IOException {
        close();
        m4915b(this.f7207e);
    }

    /* JADX INFO: renamed from: e */
    public static void m4920e(String str) {
        if (f7201a.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hq$b */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class b implements Closeable {

        /* JADX INFO: renamed from: b */
        public final String f7230b;

        /* JADX INFO: renamed from: c */
        public final long f7231c;

        /* JADX INFO: renamed from: d */
        public final InputStream[] f7232d;

        /* JADX INFO: renamed from: e */
        public final long[] f7233e;

        public /* synthetic */ b(C4009hq c4009hq, String str, long j, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, inputStreamArr, jArr);
        }

        public b(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f7230b = str;
            this.f7231c = j;
            this.f7232d = inputStreamArr;
            this.f7233e = jArr;
        }

        /* JADX INFO: renamed from: a */
        public final InputStream m4946a() {
            return this.f7232d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f7232d) {
                C4009hq.m4911a(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hq$a */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class a {

        /* JADX INFO: renamed from: b */
        public final c f7224b;

        /* JADX INFO: renamed from: c */
        public final boolean[] f7225c;

        /* JADX INFO: renamed from: d */
        public boolean f7226d;

        /* JADX INFO: renamed from: e */
        public boolean f7227e;

        public /* synthetic */ a(C4009hq c4009hq, c cVar, byte b) {
            this(cVar);
        }

        /* JADX INFO: renamed from: c */
        public static /* synthetic */ boolean m4942c(a aVar) {
            aVar.f7226d = true;
            return true;
        }

        public a(c cVar) {
            this.f7224b = cVar;
            this.f7225c = cVar.f7237d ? null : new boolean[C4009hq.this.f7213k];
        }

        /* JADX INFO: renamed from: a */
        public final OutputStream m4943a() throws IOException {
            FileOutputStream fileOutputStream;
            C25889a c25889a;
            if (C4009hq.this.f7213k <= 0) {
                throw new IllegalArgumentException("Expected index 0 to be greater than 0 and less than the maximum value count of " + C4009hq.this.f7213k);
            }
            synchronized (C4009hq.this) {
                try {
                    if (this.f7224b.f7238e != this) {
                        throw new IllegalStateException();
                    }
                    byte b = 0;
                    if (!this.f7224b.f7237d) {
                        this.f7225c[0] = true;
                    }
                    File fileM4959b = this.f7224b.m4959b(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileM4959b);
                    } catch (FileNotFoundException unused) {
                        C4009hq.this.f7207e.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM4959b);
                        } catch (FileNotFoundException unused2) {
                            return C4009hq.f7206t;
                        }
                    }
                    c25889a = new C25889a(this, fileOutputStream, b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c25889a;
        }

        /* JADX INFO: renamed from: b */
        public final void m4944b() throws IOException {
            if (this.f7226d) {
                C4009hq.this.m4926a(this, false);
                C4009hq.this.m4930c(this.f7224b.f7235b);
            } else {
                C4009hq.this.m4926a(this, true);
            }
            this.f7227e = true;
        }

        /* JADX INFO: renamed from: c */
        public final void m4945c() throws IOException {
            C4009hq.this.m4926a(this, false);
        }

        /* JADX INFO: renamed from: com.amap.api.col.3l.hq$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DiskLruCache.java */
        public class C25889a extends FilterOutputStream {
            public /* synthetic */ C25889a(a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            public C25889a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.m4942c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.m4942c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.m4942c(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.m4942c(a.this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4915b(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IOException("not a readable directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m4915b(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4911a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.hq$c */
    /* JADX INFO: compiled from: DiskLruCache.java */
    public final class c {

        /* JADX INFO: renamed from: b */
        public final String f7235b;

        /* JADX INFO: renamed from: c */
        public final long[] f7236c;

        /* JADX INFO: renamed from: d */
        public boolean f7237d;

        /* JADX INFO: renamed from: e */
        public a f7238e;

        /* JADX INFO: renamed from: f */
        public long f7239f;

        public /* synthetic */ c(C4009hq c4009hq, String str, byte b) {
            this(str);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m4951a(c cVar) {
            cVar.f7237d = true;
            return true;
        }

        public c(String str) {
            this.f7235b = str;
            this.f7236c = new long[C4009hq.this.f7213k];
        }

        /* JADX INFO: renamed from: a */
        public final String m4958a() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f7236c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: a */
        public static IOException m4949a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: a */
        public final File m4957a(int i) {
            return new File(C4009hq.this.f7207e, this.f7235b + "." + i);
        }

        /* JADX INFO: renamed from: b */
        public final File m4959b(int i) {
            return new File(C4009hq.this.f7207e, this.f7235b + "." + i + ".tmp");
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m4950a(c cVar, String[] strArr) throws IOException {
            if (strArr.length != C4009hq.this.f7213k) {
                throw m4949a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    cVar.f7236c[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m4949a(strArr);
                }
            }
        }
    }
}
