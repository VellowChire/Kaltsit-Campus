package com.kwad.sdk.core.diskcache.p1109a;

import com.kwad.sdk.crash.utils.C15319a;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.utils.C15637y;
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

/* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14998a implements Closeable {
    private int aRB;
    private final File aRs;
    private final File aRt;
    private final File aRu;
    private final File aRv;
    private final int aRw;
    private int aRx;
    private final int aRy;
    private Writer aRz;
    private long maxSize;
    static final Pattern aRr = Pattern.compile("[a-z0-9_-]{1,64}");
    private static final OutputStream aRF = new OutputStream() { // from class: com.kwad.sdk.core.diskcache.a.a.3
        @Override // java.io.OutputStream
        public final void write(int i) {
        }
    };
    private long size = 0;
    private int aiu = 0;
    private final LinkedHashMap<String, b> aRA = new LinkedHashMap<>(0, 0.75f, true);
    private long aRC = 0;
    final ThreadPoolExecutor aRD = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.kwad.sdk.core.diskcache.a.a.1
        private final AtomicInteger poolNumber = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ksad-DiskLruCache-" + this.poolNumber.getAndIncrement());
        }
    });
    private final Callable<Void> aRE = new Callable<Void>() { // from class: com.kwad.sdk.core.diskcache.a.a.2
        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: Ln, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (C14998a.this) {
                try {
                    if (C14998a.this.aRz == null) {
                        return null;
                    }
                    C14998a.this.trimToSize();
                    C14998a.this.m68283Lt();
                    if (C14998a.this.m68282Ls()) {
                        C14998a.this.m68281Lq();
                        C14998a.m68285a(C14998a.this, 0);
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m68285a(C14998a c14998a, int i) {
        c14998a.aRB = 0;
        return 0;
    }

    private C14998a(File file, int i, int i2, long j, int i3) {
        this.aRs = file;
        this.aRw = i;
        this.aRt = new File(file, "journal");
        this.aRu = new File(file, "journal.tmp");
        this.aRv = new File(file, "journal.bkp");
        this.aRy = i2;
        this.maxSize = j;
        this.aRx = i3;
    }

    /* JADX INFO: renamed from: a */
    public static C14998a m68286a(File file, int i, int i2, long j) {
        return m68287a(file, 1, 1, 209715200L, Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: a */
    public static C14998a m68287a(File file, int i, int i2, long j, int i3) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        if (i3 <= 0) {
            throw new IllegalArgumentException("maxFileCount <= 0");
        }
        if (i2 <= 0) {
            throw new IllegalArgumentException("valueCount <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m68291a(file2, file3, false);
            }
        }
        C14998a c14998a = new C14998a(file, i, i2, j, i3);
        if (c14998a.aRt.exists()) {
            try {
                c14998a.m68279Lo();
                c14998a.m68280Lp();
                c14998a.aRz = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(c14998a.aRt, true), C15319a.US_ASCII));
                return c14998a;
            } catch (IOException e) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e.getMessage() + ", removing");
                c14998a.delete();
            }
        }
        file.mkdirs();
        C14998a c14998a2 = new C14998a(file, i, i2, j, i3);
        c14998a2.m68281Lq();
        return c14998a2;
    }

    /* JADX INFO: renamed from: Lo */
    private void m68279Lo() {
        C14999b c14999b = new C14999b(new FileInputStream(this.aRt), C15319a.US_ASCII);
        try {
            String line = c14999b.readLine();
            String line2 = c14999b.readLine();
            String line3 = c14999b.readLine();
            String line4 = c14999b.readLine();
            String line5 = c14999b.readLine();
            if (!"libcore.io.DiskLruCache".equals(line) || !"1".equals(line2) || !Integer.toString(this.aRw).equals(line3) || !Integer.toString(this.aRy).equals(line4) || !"".equals(line5)) {
                throw new IOException("unexpected journal header: [" + line + ", " + line2 + ", " + line4 + ", " + line5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m68297em(c14999b.readLine());
                    i++;
                } catch (EOFException unused) {
                    this.aRB = i - this.aRA.size();
                    C15320b.closeQuietly(c14999b);
                    return;
                }
            }
        } catch (Throwable th) {
            C15320b.closeQuietly(c14999b);
            throw th;
        }
    }

    /* JADX INFO: renamed from: em */
    private void m68297em(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: " + str);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.aRA.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        b bVar = this.aRA.get(strSubstring);
        byte b2 = 0;
        if (bVar == null) {
            bVar = new b(this, strSubstring, b2);
            this.aRA.put(strSubstring, bVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
            b.m68314a(bVar, true);
            bVar.aRO = null;
            bVar.m68315b(strArrSplit);
            return;
        }
        if (iIndexOf2 != -1 || iIndexOf != 5 || !str.startsWith("DIRTY")) {
            if (iIndexOf2 == -1 && iIndexOf == 4 && str.startsWith("READ")) {
                return;
            }
            throw new IOException("unexpected journal line: " + str);
        }
        bVar.aRO = new a(this, bVar, b2);
    }

    /* JADX INFO: renamed from: Lp */
    private void m68280Lp() throws IOException {
        m68301p(this.aRu);
        Iterator<b> it = this.aRA.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i = 0;
            if (next.aRO == null) {
                while (i < this.aRy) {
                    this.size += next.aRM[i];
                    this.aiu++;
                    i++;
                }
            } else {
                next.aRO = null;
                while (i < this.aRy) {
                    m68301p(next.m68322et(i));
                    m68301p(next.m68323eu(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Lq */
    public synchronized void m68281Lq() {
        try {
            Writer writer = this.aRz;
            if (writer != null) {
                C15320b.closeQuietly(writer);
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.aRu), C15319a.US_ASCII));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.aRw));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.aRy));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (b bVar : this.aRA.values()) {
                    if (bVar.aRO != null) {
                        bufferedWriter.write("DIRTY " + bVar.key + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + bVar.key + bVar.m68321Lv() + '\n');
                    }
                }
                C15320b.closeQuietly(bufferedWriter);
                if (this.aRt.exists()) {
                    m68291a(this.aRt, this.aRv, true);
                }
                m68291a(this.aRu, this.aRt, false);
                this.aRv.delete();
                this.aRz = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.aRt, true), C15319a.US_ASCII));
            } catch (Throwable th) {
                C15320b.closeQuietly(bufferedWriter);
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: p */
    private static void m68301p(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m68291a(File file, File file2, boolean z) throws IOException {
        if (z) {
            m68301p(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: en */
    public final synchronized c m68303en(String str) {
        InputStream inputStream;
        if (this.aRz == null) {
            return null;
        }
        m68298ep(str);
        b bVar = this.aRA.get(str);
        if (bVar == null) {
            return null;
        }
        if (!bVar.aRN) {
            return null;
        }
        int i = this.aRy;
        File[] fileArr = new File[i];
        InputStream[] inputStreamArr = new InputStream[i];
        for (int i2 = 0; i2 < this.aRy; i2++) {
            try {
                File fileM68322et = bVar.m68322et(i2);
                fileArr[i2] = fileM68322et;
                inputStreamArr[i2] = new FileInputStream(fileM68322et);
            } catch (FileNotFoundException unused) {
                for (int i3 = 0; i3 < this.aRy && (inputStream = inputStreamArr[i3]) != null; i3++) {
                    C15320b.closeQuietly(inputStream);
                }
                return null;
            }
        }
        this.aRB++;
        this.aRz.append((CharSequence) ("READ " + str + '\n'));
        if (m68282Ls()) {
            this.aRD.submit(this.aRE);
        }
        return new c(this, str, bVar.aRP, fileArr, inputStreamArr, bVar.aRM, (byte) 0);
    }

    /* JADX INFO: renamed from: eo */
    public final a m68304eo(String str) {
        return m68295e(str, -1L);
    }

    /* JADX INFO: renamed from: e */
    private synchronized a m68295e(String str, long j) {
        try {
            checkNotClosed();
            m68298ep(str);
            b bVar = this.aRA.get(str);
            byte b2 = 0;
            if (bVar == null) {
                bVar = new b(this, str, b2);
                this.aRA.put(str, bVar);
            } else if (bVar.aRO != null) {
                return null;
            }
            a aVar = new a(this, bVar, b2);
            bVar.aRO = aVar;
            this.aRz.write("DIRTY " + str + '\n');
            this.aRz.flush();
            return aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final File getDirectory() {
        return this.aRs;
    }

    public final synchronized long getMaxSize() {
        return this.maxSize;
    }

    /* JADX INFO: renamed from: Lr */
    public final synchronized int m68302Lr() {
        return this.aRx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m68289a(a aVar, boolean z) {
        b bVar = aVar.aRH;
        if (bVar.aRO != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.aRN) {
            for (int i = 0; i < this.aRy; i++) {
                if (!aVar.aRI[i]) {
                    aVar.abort();
                    throw new IllegalStateException("Newly created entry didn't create value for index " + i);
                }
                if (!bVar.m68323eu(i).exists()) {
                    aVar.abort();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.aRy; i2++) {
            File fileM68323eu = bVar.m68323eu(i2);
            if (z) {
                if (fileM68323eu.exists()) {
                    File fileM68322et = bVar.m68322et(i2);
                    fileM68323eu.renameTo(fileM68322et);
                    long j = bVar.aRM[i2];
                    long length = fileM68322et.length();
                    bVar.aRM[i2] = length;
                    this.size = (this.size - j) + length;
                    this.aiu++;
                }
            } else {
                m68301p(fileM68323eu);
            }
        }
        this.aRB++;
        bVar.aRO = null;
        if (bVar.aRN | z) {
            b.m68314a(bVar, true);
            this.aRz.write("CLEAN " + bVar.key + bVar.m68321Lv() + '\n');
            if (z) {
                long j2 = this.aRC;
                this.aRC = 1 + j2;
                bVar.aRP = j2;
            }
        } else {
            this.aRA.remove(bVar.key);
            this.aRz.write("REMOVE " + bVar.key + '\n');
        }
        this.aRz.flush();
        if (this.size > this.maxSize || this.aiu > this.aRx || m68282Ls()) {
            this.aRD.submit(this.aRE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ls */
    public boolean m68282Ls() {
        int i = this.aRB;
        return i >= 2000 && i >= this.aRA.size();
    }

    public final synchronized boolean remove(String str) {
        try {
            checkNotClosed();
            m68298ep(str);
            b bVar = this.aRA.get(str);
            if (bVar != null && bVar.aRO == null) {
                for (int i = 0; i < this.aRy; i++) {
                    File fileM68322et = bVar.m68322et(i);
                    if (fileM68322et.exists() && !fileM68322et.delete()) {
                        throw new IOException("failed to delete " + fileM68322et);
                    }
                    this.size -= bVar.aRM[i];
                    this.aiu--;
                    bVar.aRM[i] = 0;
                }
                this.aRB++;
                this.aRz.append((CharSequence) ("REMOVE " + str + '\n'));
                this.aRA.remove(str);
                if (m68282Ls()) {
                    this.aRD.submit(this.aRE);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void checkNotClosed() {
        if (this.aRz == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    public final synchronized void flush() {
        checkNotClosed();
        trimToSize();
        m68283Lt();
        this.aRz.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.aRz == null) {
                return;
            }
            for (b bVar : new ArrayList(this.aRA.values())) {
                if (bVar.aRO != null) {
                    bVar.aRO.abort();
                }
            }
            trimToSize();
            m68283Lt();
            C15320b.closeQuietly(this.aRz);
            this.aRz = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trimToSize() {
        while (this.size > this.maxSize) {
            remove(this.aRA.entrySet().iterator().next().getKey());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Lt */
    public void m68283Lt() {
        while (this.aiu > this.aRx) {
            remove(this.aRA.entrySet().iterator().next().getKey());
        }
    }

    public final void delete() {
        close();
        C15637y.deleteContents(this.aRs);
    }

    /* JADX INFO: renamed from: ep */
    private static void m68298ep(String str) {
        if (aRr.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,64}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a.a$c */
    public final class c implements Closeable {
        private final long[] aRM;
        private final long aRP;
        private File[] aRQ;
        private final InputStream[] aRR;
        private final String key;

        public /* synthetic */ c(C14998a c14998a, String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr, byte b) {
            this(str, j, fileArr, inputStreamArr, jArr);
        }

        private c(String str, long j, File[] fileArr, InputStream[] inputStreamArr, long[] jArr) {
            this.key = str;
            this.aRP = j;
            this.aRQ = fileArr;
            this.aRR = inputStreamArr;
            this.aRM = jArr;
        }

        /* JADX INFO: renamed from: ev */
        public final File m68324ev(int i) {
            return this.aRQ[0];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InputStream inputStream : this.aRR) {
                C15320b.closeQuietly(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a.a$a */
    public final class a {
        private final b aRH;
        private final boolean[] aRI;
        private boolean aRJ;
        private boolean aRK;

        public /* synthetic */ a(C14998a c14998a, b bVar, byte b) {
            this(bVar);
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ boolean m68307b(a aVar, boolean z) {
            aVar.aRJ = true;
            return true;
        }

        private a(b bVar) {
            this.aRH = bVar;
            this.aRI = bVar.aRN ? null : new boolean[C14998a.this.aRy];
        }

        /* JADX INFO: renamed from: es */
        public final OutputStream m68309es(int i) {
            FileOutputStream fileOutputStream;
            C26162a c26162a;
            synchronized (C14998a.this) {
                try {
                    if (this.aRH.aRO != this) {
                        throw new IllegalStateException();
                    }
                    byte b = 0;
                    if (!this.aRH.aRN) {
                        this.aRI[0] = true;
                    }
                    File fileM68323eu = this.aRH.m68323eu(0);
                    try {
                        fileOutputStream = new FileOutputStream(fileM68323eu);
                    } catch (FileNotFoundException unused) {
                        C14998a.this.aRs.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM68323eu);
                        } catch (FileNotFoundException unused2) {
                            return C14998a.aRF;
                        }
                    }
                    c26162a = new C26162a(this, fileOutputStream, b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c26162a;
        }

        public final void commit() {
            if (this.aRJ) {
                C14998a.this.m68289a(this, false);
                C14998a.this.remove(this.aRH.key);
            } else {
                C14998a.this.m68289a(this, true);
            }
            this.aRK = true;
        }

        public final void abort() {
            C14998a.this.m68289a(this, false);
        }

        /* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a.a$a$a, reason: collision with other inner class name */
        public class C26162a extends FilterOutputStream {
            public /* synthetic */ C26162a(a aVar, OutputStream outputStream, byte b) {
                this(outputStream);
            }

            private C26162a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    a.m68307b(a.this, true);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    a.m68307b(a.this, true);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    a.m68307b(a.this, true);
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public final void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    a.m68307b(a.this, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.diskcache.a.a$b */
    public final class b {
        private final long[] aRM;
        private boolean aRN;
        private a aRO;
        private long aRP;
        private final String key;

        public /* synthetic */ b(C14998a c14998a, String str, byte b) {
            this(str);
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ boolean m68314a(b bVar, boolean z) {
            bVar.aRN = true;
            return true;
        }

        private b(String str) {
            this.key = str;
            this.aRM = new long[C14998a.this.aRy];
        }

        /* JADX INFO: renamed from: Lv */
        public final String m68321Lv() {
            StringBuilder sb = new StringBuilder();
            for (long j : this.aRM) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m68315b(String[] strArr) throws IOException {
            if (strArr.length != C14998a.this.aRy) {
                throw m68317c(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.aRM[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m68317c(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: c */
        private static IOException m68317c(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: et */
        public final File m68322et(int i) {
            return new File(C14998a.this.aRs, this.key + i);
        }

        /* JADX INFO: renamed from: eu */
        public final File m68323eu(int i) {
            return new File(C14998a.this.aRs, this.key + i + ".tmp");
        }
    }
}
