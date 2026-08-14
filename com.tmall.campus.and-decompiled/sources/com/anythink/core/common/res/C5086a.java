package com.anythink.core.common.res;

import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.res.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5086a implements Closeable {

    /* JADX INFO: renamed from: a */
    static final String f16840a = "journal";

    /* JADX INFO: renamed from: b */
    static final String f16841b = "journal.tmp";

    /* JADX INFO: renamed from: c */
    static final String f16842c = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: d */
    static final String f16843d = "1";

    /* JADX INFO: renamed from: e */
    static final long f16844e = -1;

    /* JADX INFO: renamed from: f */
    private static final String f16845f = "CLEAN";

    /* JADX INFO: renamed from: g */
    private static final String f16846g = "DIRTY";

    /* JADX INFO: renamed from: h */
    private static final String f16847h = "REMOVE";

    /* JADX INFO: renamed from: i */
    private static final String f16848i = "READ";

    /* JADX INFO: renamed from: j */
    private static final Charset f16849j = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: k */
    private static final int f16850k = 8192;

    /* JADX INFO: renamed from: l */
    private final File f16851l;

    /* JADX INFO: renamed from: m */
    private final File f16852m;

    /* JADX INFO: renamed from: n */
    private final File f16853n;

    /* JADX INFO: renamed from: p */
    private final long f16855p;

    /* JADX INFO: renamed from: s */
    private Writer f16858s;

    /* JADX INFO: renamed from: u */
    private int f16860u;

    /* JADX INFO: renamed from: r */
    private long f16857r = 0;

    /* JADX INFO: renamed from: t */
    private final LinkedHashMap<String, b> f16859t = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: v */
    private long f16861v = 0;

    /* JADX INFO: renamed from: w */
    private final ExecutorService f16862w = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());

    /* JADX INFO: renamed from: x */
    private final Callable<Void> f16863x = new Callable<Void>() { // from class: com.anythink.core.common.res.a.1
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C5086a.this) {
                try {
                    if (C5086a.this.f16858s == null) {
                        return null;
                    }
                    C5086a.this.m13453l();
                    if (C5086a.this.m13449h()) {
                        C5086a.this.m13439d();
                        C5086a.m13442e(C5086a.this);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: o */
    private final int f16854o = 1;

    /* JADX INFO: renamed from: q */
    private final int f16856q = 1;

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m13442e(C5086a c5086a) {
        c5086a.f16860u = 0;
        return 0;
    }

    /* JADX INFO: renamed from: a */
    private static <T> T[] m13431a(T[] tArr, int i) {
        int length = tArr.length;
        if (2 > i) {
            throw new IllegalArgumentException();
        }
        if (2 > length) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int i2 = i - 2;
        int iMin = Math.min(i2, length - 2);
        T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), i2));
        System.arraycopy(tArr, 2, tArr2, 0, iMin);
        return tArr2;
    }

    /* JADX INFO: renamed from: a */
    private static String m13425a(Reader reader) throws IOException {
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[1024];
            while (true) {
                int i = reader.read(cArr);
                if (i != -1) {
                    stringWriter.write(cArr, 0, i);
                } else {
                    String string = stringWriter.toString();
                    reader.close();
                    return string;
                }
            }
        } catch (Throwable th) {
            reader.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m13432b(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder(80);
        while (true) {
            int i = inputStream.read();
            if (i == -1) {
                throw new EOFException();
            }
            if (i != 10) {
                sb.append((char) i);
            } else {
                int length = sb.length();
                if (length > 0) {
                    int i2 = length - 1;
                    if (sb.charAt(i2) == '\r') {
                        sb.setLength(i2);
                    }
                }
                return sb.toString();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13429a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m13430a(File file) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            throw new IllegalArgumentException("not a directory: ".concat(String.valueOf(file)));
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m13430a(file2);
            }
            if (!file2.delete()) {
                throw new IOException("failed to delete file: ".concat(String.valueOf(file2)));
            }
        }
    }

    private C5086a(File file, long j) {
        this.f16851l = file;
        this.f16852m = new File(file, f16840a);
        this.f16853n = new File(file, f16841b);
        this.f16855p = j;
    }

    /* JADX INFO: renamed from: a */
    public static C5086a m13422a(File file, long j) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        C5086a c5086a = new C5086a(file, j);
        if (c5086a.f16852m.exists()) {
            try {
                c5086a.m13433b();
                c5086a.m13437c();
                c5086a.f16858s = new BufferedWriter(new FileWriter(c5086a.f16852m, true), 8192);
                return c5086a;
            } catch (IOException unused) {
                c5086a.close();
                m13430a(c5086a.f16851l);
            }
        }
        file.mkdirs();
        C5086a c5086a2 = new C5086a(file, j);
        c5086a2.m13439d();
        return c5086a2;
    }

    /* JADX INFO: renamed from: b */
    private void m13433b() {
        String strM13432b;
        BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f16852m), 8192);
        try {
            String strM13432b2 = m13432b(bufferedInputStream);
            String strM13432b3 = m13432b(bufferedInputStream);
            String strM13432b4 = m13432b(bufferedInputStream);
            String strM13432b5 = m13432b(bufferedInputStream);
            String strM13432b6 = m13432b(bufferedInputStream);
            if (!f16842c.equals(strM13432b2) || !"1".equals(strM13432b3) || !Integer.toString(this.f16854o).equals(strM13432b4) || !Integer.toString(this.f16856q).equals(strM13432b5) || !"".equals(strM13432b6)) {
                throw new IOException("unexpected journal header: [" + strM13432b2 + ", " + strM13432b3 + ", " + strM13432b5 + ", " + strM13432b6 + "]");
            }
            while (true) {
                try {
                    strM13432b = m13432b(bufferedInputStream);
                    String[] strArrSplit = strM13432b.split(TextNode.PADDING_TEXT);
                    if (strArrSplit.length < 2) {
                        throw new IOException("unexpected journal line: ".concat(strM13432b));
                    }
                    String str = strArrSplit[1];
                    byte b2 = 0;
                    if (strArrSplit[0].equals(f16847h) && strArrSplit.length == 2) {
                        this.f16859t.remove(str);
                    } else {
                        b bVar = this.f16859t.get(str);
                        if (bVar == null) {
                            bVar = new b(this, str, b2);
                            this.f16859t.put(str, bVar);
                        }
                        if (strArrSplit[0].equals(f16845f) && strArrSplit.length == this.f16856q + 2) {
                            b.m13471a(bVar);
                            bVar.f16873e = null;
                            int length = strArrSplit.length;
                            int length2 = strArrSplit.length;
                            if (2 > length) {
                                throw new IllegalArgumentException();
                            }
                            if (2 > length2) {
                                throw new ArrayIndexOutOfBoundsException();
                            }
                            int i = length - 2;
                            int iMin = Math.min(i, length2 - 2);
                            Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
                            System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
                            b.m13469a(bVar, (String[]) objArr);
                        } else if (strArrSplit[0].equals(f16846g) && strArrSplit.length == 2) {
                            bVar.f16873e = new a(this, bVar, b2);
                        } else if (!strArrSplit[0].equals(f16848i) || strArrSplit.length != 2) {
                            break;
                        }
                    }
                } catch (EOFException unused) {
                    m13429a((Closeable) bufferedInputStream);
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strM13432b));
        } catch (Throwable th) {
            m13429a((Closeable) bufferedInputStream);
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m13441d(String str) throws IOException {
        String[] strArrSplit = str.split(TextNode.PADDING_TEXT);
        if (strArrSplit.length < 2) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        String str2 = strArrSplit[1];
        byte b2 = 0;
        if (strArrSplit[0].equals(f16847h) && strArrSplit.length == 2) {
            this.f16859t.remove(str2);
            return;
        }
        b bVar = this.f16859t.get(str2);
        if (bVar == null) {
            bVar = new b(this, str2, b2);
            this.f16859t.put(str2, bVar);
        }
        if (strArrSplit[0].equals(f16845f) && strArrSplit.length == this.f16856q + 2) {
            b.m13471a(bVar);
            bVar.f16873e = null;
            int length = strArrSplit.length;
            int length2 = strArrSplit.length;
            if (2 > length) {
                throw new IllegalArgumentException();
            }
            if (2 > length2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i = length - 2;
            int iMin = Math.min(i, length2 - 2);
            Object[] objArr = (Object[]) Array.newInstance(strArrSplit.getClass().getComponentType(), i);
            System.arraycopy(strArrSplit, 2, objArr, 0, iMin);
            b.m13469a(bVar, (String[]) objArr);
            return;
        }
        if (!strArrSplit[0].equals(f16846g) || strArrSplit.length != 2) {
            if (!strArrSplit[0].equals(f16848i) || strArrSplit.length != 2) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
            return;
        }
        bVar.f16873e = new a(this, bVar, b2);
    }

    /* JADX INFO: renamed from: c */
    private void m13437c() throws IOException {
        m13435b(this.f16853n);
        Iterator<b> it = this.f16859t.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i = 0;
            if (next.f16873e == null) {
                while (i < this.f16856q) {
                    this.f16857r += next.f16871c[i];
                    i++;
                }
            } else {
                next.f16873e = null;
                while (i < this.f16856q) {
                    m13435b(next.m13478a(i));
                    m13435b(next.m13480b(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public synchronized void m13439d() {
        try {
            Writer writer = this.f16858s;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(this.f16853n), 8192);
            bufferedWriter.write(f16842c);
            bufferedWriter.write("\n");
            bufferedWriter.write("1");
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f16854o));
            bufferedWriter.write("\n");
            bufferedWriter.write(Integer.toString(this.f16856q));
            bufferedWriter.write("\n");
            bufferedWriter.write("\n");
            for (b bVar : this.f16859t.values()) {
                if (bVar.f16873e != null) {
                    bufferedWriter.write("DIRTY " + bVar.f16870b + '\n');
                } else {
                    bufferedWriter.write("CLEAN " + bVar.f16870b + bVar.m13479a() + '\n');
                }
            }
            bufferedWriter.close();
            this.f16853n.renameTo(this.f16852m);
            this.f16858s = new BufferedWriter(new FileWriter(this.f16852m, true), 8192);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m13435b(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized c m13455a(String str) {
        m13451j();
        m13444e(str);
        b bVar = this.f16859t.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.f16872d) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f16856q];
        for (int i = 0; i < this.f16856q; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(bVar.m13478a(i));
            } catch (FileNotFoundException unused) {
                return null;
            }
        }
        this.f16860u++;
        this.f16858s.append((CharSequence) ("READ " + str + '\n'));
        if (m13449h()) {
            this.f16862w.submit(this.f16863x);
        }
        this.f16858s.flush();
        return new c(this, str, bVar.f16874f, inputStreamArr, (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public final a m13456b(String str) {
        return m13421a(str, -1L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized a m13421a(String str, long j) {
        m13451j();
        m13444e(str);
        b bVar = this.f16859t.get(str);
        if (j != -1 && (bVar == null || bVar.f16874f != j)) {
            return null;
        }
        byte b2 = 0;
        if (bVar == null) {
            bVar = new b(this, str, b2);
            this.f16859t.put(str, bVar);
        } else if (bVar.f16873e != null) {
            return null;
        }
        a aVar = new a(this, bVar, b2);
        bVar.f16873e = aVar;
        this.f16858s.write("DIRTY " + str + '\n');
        this.f16858s.flush();
        return aVar;
    }

    /* JADX INFO: renamed from: e */
    private File m13443e() {
        return this.f16851l;
    }

    /* JADX INFO: renamed from: f */
    private long m13446f() {
        return this.f16855p;
    }

    /* JADX INFO: renamed from: g */
    private synchronized long m13447g() {
        return this.f16857r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m13427a(a aVar, boolean z) {
        try {
            b bVar = aVar.f16866b;
            if (bVar.f16873e != aVar) {
                throw new IllegalStateException();
            }
            if (z && !bVar.f16872d) {
                for (int i = 0; i < this.f16856q; i++) {
                    if (!bVar.m13480b(i).exists()) {
                        aVar.m13466b();
                        throw new IllegalStateException("edit didn't create file ".concat(String.valueOf(i)));
                    }
                }
            }
            for (int i2 = 0; i2 < this.f16856q; i2++) {
                File fileM13480b = bVar.m13480b(i2);
                if (z) {
                    if (fileM13480b.exists()) {
                        File fileM13478a = bVar.m13478a(i2);
                        fileM13480b.renameTo(fileM13478a);
                        long j = bVar.f16871c[i2];
                        long length = fileM13478a.length();
                        bVar.f16871c[i2] = length;
                        this.f16857r = (this.f16857r - j) + length;
                    }
                } else {
                    m13435b(fileM13480b);
                }
            }
            this.f16860u++;
            bVar.f16873e = null;
            if (bVar.f16872d | z) {
                b.m13471a(bVar);
                this.f16858s.write("CLEAN " + bVar.f16870b + bVar.m13479a() + '\n');
                if (z) {
                    long j2 = this.f16861v;
                    this.f16861v = 1 + j2;
                    bVar.f16874f = j2;
                }
            } else {
                this.f16859t.remove(bVar.f16870b);
                this.f16858s.write("REMOVE " + bVar.f16870b + '\n');
            }
            this.f16858s.flush();
            if (this.f16857r > this.f16855p || m13449h()) {
                this.f16862w.submit(this.f16863x);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public boolean m13449h() {
        int i = this.f16860u;
        return i >= 2000 && i >= this.f16859t.size();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m13457c(String str) {
        try {
            m13451j();
            m13444e(str);
            b bVar = this.f16859t.get(str);
            if (bVar != null && bVar.f16873e == null) {
                for (int i = 0; i < this.f16856q; i++) {
                    File fileM13478a = bVar.m13478a(i);
                    if (!fileM13478a.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileM13478a)));
                    }
                    this.f16857r -= bVar.f16871c[i];
                    bVar.f16871c[i] = 0;
                }
                this.f16860u++;
                this.f16858s.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f16859t.remove(str);
                if (m13449h()) {
                    this.f16862w.submit(this.f16863x);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m13450i() {
        return this.f16858s == null;
    }

    /* JADX INFO: renamed from: j */
    private void m13451j() {
        if (this.f16858s == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m13452k() {
        m13451j();
        m13453l();
        this.f16858s.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f16858s == null) {
                return;
            }
            for (b bVar : new ArrayList(this.f16859t.values())) {
                if (bVar.f16873e != null) {
                    bVar.f16873e.m13466b();
                }
            }
            m13453l();
            this.f16858s.close();
            this.f16858s = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public void m13453l() {
        while (this.f16857r > this.f16855p) {
            m13457c(this.f16859t.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: renamed from: m */
    private void m13454m() throws IOException {
        close();
        m13430a(this.f16851l);
    }

    /* JADX INFO: renamed from: e */
    private static void m13444e(String str) {
        if (str.contains(TextNode.PADDING_TEXT) || str.contains("\n") || str.contains("\r")) {
            throw new IllegalArgumentException("keys must not contain spaces or newlines: \"" + str + "\"");
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m13436c(InputStream inputStream) {
        return m13425a((Reader) new InputStreamReader(inputStream, f16849j));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.a$c */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: b */
        private final String f16876b;

        /* JADX INFO: renamed from: c */
        private final long f16877c;

        /* JADX INFO: renamed from: d */
        private final InputStream[] f16878d;

        public /* synthetic */ c(C5086a c5086a, String str, long j, InputStream[] inputStreamArr, byte b) {
            this(str, j, inputStreamArr);
        }

        private c(String str, long j, InputStream[] inputStreamArr) {
            this.f16876b = str;
            this.f16877c = j;
            this.f16878d = inputStreamArr;
        }

        /* JADX INFO: renamed from: b */
        private a m13482b() {
            return C5086a.this.m13421a(this.f16876b, this.f16877c);
        }

        /* JADX INFO: renamed from: a */
        public final InputStream m13483a() {
            return this.f16878d[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.f16878d) {
                C5086a.m13429a((Closeable) inputStream);
            }
        }

        /* JADX INFO: renamed from: a */
        private String m13481a(int i) {
            return C5086a.m13424a(this.f16878d[i]);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.a$a */
    public final class a {

        /* JADX INFO: renamed from: b */
        private final b f16866b;

        /* JADX INFO: renamed from: c */
        private boolean f16867c;

        public /* synthetic */ a(C5086a c5086a, b bVar, byte b) {
            this(bVar);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ boolean m13462b(a aVar) {
            aVar.f16867c = true;
            return true;
        }

        private a(b bVar) {
            this.f16866b = bVar;
        }

        /* JADX INFO: renamed from: b */
        private InputStream m13461b(int i) {
            synchronized (C5086a.this) {
                try {
                    if (this.f16866b.f16873e != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f16866b.f16872d) {
                        return null;
                    }
                    return new FileInputStream(this.f16866b.m13478a(i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private String m13463c(int i) {
            InputStream inputStreamM13461b = m13461b(i);
            if (inputStreamM13461b != null) {
                return C5086a.m13424a(inputStreamM13461b);
            }
            return null;
        }

        /* JADX INFO: renamed from: a */
        public final OutputStream m13464a(int i) {
            C25902a c25902a;
            synchronized (C5086a.this) {
                try {
                    if (this.f16866b.f16873e != this) {
                        throw new IllegalStateException();
                    }
                    c25902a = new C25902a(this, new FileOutputStream(this.f16866b.m13480b(i)), (byte) 0);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c25902a;
        }

        /* JADX INFO: renamed from: a */
        private void m13460a(int i, String str) throws Throwable {
            OutputStreamWriter outputStreamWriter = null;
            try {
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(m13464a(i), C5086a.f16849j);
                try {
                    outputStreamWriter2.write(str);
                    C5086a.m13429a(outputStreamWriter2);
                } catch (Throwable th) {
                    th = th;
                    outputStreamWriter = outputStreamWriter2;
                    C5086a.m13429a(outputStreamWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m13465a() {
            if (this.f16867c) {
                C5086a.this.m13427a(this, false);
                C5086a.this.m13457c(this.f16866b.f16870b);
            } else {
                C5086a.this.m13427a(this, true);
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m13466b() {
            C5086a.this.m13427a(this, false);
        }

        /* JADX INFO: renamed from: com.anythink.core.common.res.a$a$a, reason: collision with other inner class name */
        public class C25902a extends FilterOutputStream {
            public /* synthetic */ C25902a(a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            private C25902a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.m13462b(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.m13462b(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.m13462b(a.this);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.m13462b(a.this);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.a$b */
    public final class b {

        /* JADX INFO: renamed from: b */
        private final String f16870b;

        /* JADX INFO: renamed from: c */
        private final long[] f16871c;

        /* JADX INFO: renamed from: d */
        private boolean f16872d;

        /* JADX INFO: renamed from: e */
        private a f16873e;

        /* JADX INFO: renamed from: f */
        private long f16874f;

        public /* synthetic */ b(C5086a c5086a, String str, byte b) {
            this(str);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m13471a(b bVar) {
            bVar.f16872d = true;
            return true;
        }

        private b(String str) {
            this.f16870b = str;
            this.f16871c = new long[C5086a.this.f16856q];
        }

        /* JADX INFO: renamed from: a */
        public final String m13479a() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f16871c) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: renamed from: a */
        private void m13470a(String[] strArr) throws IOException {
            if (strArr.length != C5086a.this.f16856q) {
                throw m13473b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f16871c[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m13473b(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private static IOException m13473b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: a */
        public final File m13478a(int i) {
            return new File(C5086a.this.f16851l, this.f16870b + "." + i);
        }

        /* JADX INFO: renamed from: b */
        public final File m13480b(int i) {
            return new File(C5086a.this.f16851l, this.f16870b + "." + i + ".tmp");
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m13469a(b bVar, String[] strArr) throws IOException {
            if (strArr.length != C5086a.this.f16856q) {
                throw m13473b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    bVar.f16871c[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m13473b(strArr);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m13424a(InputStream inputStream) {
        return m13425a((Reader) new InputStreamReader(inputStream, f16849j));
    }
}
