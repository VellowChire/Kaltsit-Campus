package com.byazt.p519mf;

import com.byazt.p323dg.C7503a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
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
import java.util.concurrent.ExecutorService;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.mf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 580, 16})
public final class C8926vf implements Closeable {

    /* JADX INFO: renamed from: a */
    public final ExecutorService f39578a;

    /* JADX INFO: renamed from: dt */
    public final File f39580dt;

    /* JADX INFO: renamed from: fo */
    public final int f39581fo;

    /* JADX INFO: renamed from: g */
    public long f39582g;

    /* JADX INFO: renamed from: h */
    public int f39583h;

    /* JADX INFO: renamed from: i */
    public final File f39584i;

    /* JADX INFO: renamed from: l */
    public Writer f39586l;

    /* JADX INFO: renamed from: mj */
    public final File f39588mj;

    /* JADX INFO: renamed from: w */
    public final File f39590w;

    /* JADX INFO: renamed from: y */
    public final int f39591y;

    /* JADX INFO: renamed from: vf */
    public static final Pattern f39577vf = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: t */
    public static final OutputStream f39576t = new OutputStream() { // from class: com.byazt.mf.vf.2
        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
        }
    };

    /* JADX INFO: renamed from: z */
    public long f39592z = 0;

    /* JADX INFO: renamed from: ju */
    public final LinkedHashMap<String, a> f39585ju = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: lg */
    public long f39587lg = -1;

    /* JADX INFO: renamed from: qa */
    public long f39589qa = 0;

    /* JADX INFO: renamed from: cz */
    public final Callable<Void> f39579cz = new Callable<Void>() { // from class: com.byazt.mf.vf.1
        @Override // java.util.concurrent.Callable
        public Void call() throws Exception {
            synchronized (C8926vf.this) {
                try {
                    if (C8926vf.this.f39586l == null) {
                        return null;
                    }
                    C8926vf.this.m41698mj();
                    if (C8926vf.this.m41697i()) {
                        C8926vf.this.m41692dt();
                        C8926vf.this.f39583h = 0;
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    private C8926vf(File file, int i, int i2, long j, ExecutorService executorService) {
        this.f39580dt = file;
        this.f39591y = i;
        this.f39584i = new File(file, "journal");
        this.f39590w = new File(file, "journal.tmp");
        this.f39588mj = new File(file, "journal.bkp");
        this.f39581fo = i2;
        this.f39582g = j;
        this.f39578a = executorService;
    }

    /* JADX INFO: renamed from: vf */
    public static C8926vf m41703vf(File file, int i, int i2, long j, ExecutorService executorService) throws IOException {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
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
                m41708vf(file2, file3, false);
            }
        }
        C8926vf c8926vf = new C8926vf(file, i, i2, j, executorService);
        if (c8926vf.f39584i.exists()) {
            try {
                c8926vf.m41690a();
                c8926vf.m41699t();
                return c8926vf;
            } catch (IOException e) {
                C8826qa.m41121a("DiskLruCache ", file + " is corrupt: " + e.getMessage() + ", removing");
                c8926vf.delete();
            }
        }
        file.mkdirs();
        C8926vf c8926vf2 = new C8926vf(file, i, i2, j, executorService);
        c8926vf2.m41692dt();
        return c8926vf2;
    }

    /* JADX INFO: renamed from: a */
    private void m41690a() throws IOException {
        C8925t c8925t = new C8925t(new FileInputStream(this.f39584i), C8924dt.f39569vf);
        try {
            String strM41689vf = c8925t.m41689vf();
            String strM41689vf2 = c8925t.m41689vf();
            String strM41689vf3 = c8925t.m41689vf();
            String strM41689vf4 = c8925t.m41689vf();
            String strM41689vf5 = c8925t.m41689vf();
            if (!"libcore.io.DiskLruCache".equals(strM41689vf) || !"1".equals(strM41689vf2) || !Integer.toString(this.f39591y).equals(strM41689vf3) || !Integer.toString(this.f39581fo).equals(strM41689vf4) || !"".equals(strM41689vf5)) {
                throw new IOException("unexpected journal header: [" + strM41689vf + ", " + strM41689vf2 + ", " + strM41689vf4 + ", " + strM41689vf5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m41694dt(c8925t.m41689vf());
                    i++;
                } catch (EOFException unused) {
                    this.f39583h = i - this.f39585ju.size();
                    if (c8925t.m41688a()) {
                        m41692dt();
                    } else {
                        this.f39586l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39584i, true), C8924dt.f39569vf));
                    }
                    C7503a.m32099vf(c8925t);
                    return;
                }
            }
        } catch (Throwable th) {
            C7503a.m32099vf(c8925t);
            throw th;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m41694dt(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith("REMOVE")) {
                this.f39585ju.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        a aVar = this.f39585ju.get(strSubstring);
        if (aVar == null) {
            aVar = new a(strSubstring);
            this.f39585ju.put(strSubstring, aVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
            aVar.f39595dt = true;
            aVar.f39596i = null;
            aVar.m41725vf(strArrSplit);
            return;
        }
        if (iIndexOf2 != -1 || iIndexOf != 5 || !str.startsWith("DIRTY")) {
            if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
                throw new IOException("unexpected journal line: ".concat(str));
            }
            return;
        }
        aVar.f39596i = new vf(aVar);
    }

    /* JADX INFO: renamed from: t */
    private void m41699t() throws IOException {
        m41707vf(this.f39590w);
        Iterator<a> it = this.f39585ju.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            int i = 0;
            if (next.f39596i == null) {
                while (i < this.f39581fo) {
                    this.f39592z += next.f39597t[i];
                    i++;
                }
            } else {
                next.f39596i = null;
                while (i < this.f39581fo) {
                    m41707vf(next.m41728vf(i));
                    m41707vf(next.m41727a(i));
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public synchronized void m41692dt() throws IOException {
        try {
            Writer writer = this.f39586l;
            if (writer != null) {
                writer.close();
            }
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39590w), C8924dt.f39569vf));
            try {
                bufferedWriter.write("libcore.io.DiskLruCache");
                bufferedWriter.write("\n");
                bufferedWriter.write("1");
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f39591y));
                bufferedWriter.write("\n");
                bufferedWriter.write(Integer.toString(this.f39581fo));
                bufferedWriter.write("\n");
                bufferedWriter.write("\n");
                for (a aVar : this.f39585ju.values()) {
                    if (aVar.f39596i != null) {
                        bufferedWriter.write("DIRTY " + aVar.f39594a + '\n');
                    } else {
                        bufferedWriter.write("CLEAN " + aVar.f39594a + aVar.m41729vf() + '\n');
                    }
                }
                bufferedWriter.close();
                if (this.f39584i.exists()) {
                    m41708vf(this.f39584i, this.f39588mj, true);
                }
                m41708vf(this.f39590w, this.f39584i, false);
                this.f39588mj.delete();
                this.f39586l = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f39584i, true), C8924dt.f39569vf));
            } catch (Throwable th) {
                bufferedWriter.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m41707vf(File file) throws IOException {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m41708vf(File file, File file2, boolean z) throws IOException {
        if (z) {
            m41707vf(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized t m41713vf(String str) throws IOException {
        InputStream inputStream;
        m41710w();
        m41696i(str);
        a aVar = this.f39585ju.get(str);
        if (aVar == null) {
            return null;
        }
        if (!aVar.f39595dt) {
            return null;
        }
        InputStream[] inputStreamArr = new InputStream[this.f39581fo];
        for (int i = 0; i < this.f39581fo; i++) {
            try {
                inputStreamArr[i] = new FileInputStream(aVar.m41728vf(i));
            } catch (FileNotFoundException unused) {
                for (int i2 = 0; i2 < this.f39581fo && (inputStream = inputStreamArr[i2]) != null; i2++) {
                    C7503a.m32099vf(inputStream);
                }
                return null;
            }
        }
        this.f39583h++;
        this.f39586l.append((CharSequence) ("READ " + str + '\n'));
        if (m41697i()) {
            this.f39578a.submit(this.f39579cz);
        }
        return new t(str, aVar.f39599w, inputStreamArr, aVar.f39597t);
    }

    /* JADX INFO: renamed from: a */
    public vf m41711a(String str) throws IOException {
        return m41702vf(str, -1L);
    }

    /* JADX INFO: renamed from: vf */
    private synchronized vf m41702vf(String str, long j) throws IOException {
        m41710w();
        m41696i(str);
        a aVar = this.f39585ju.get(str);
        if (j != -1 && (aVar == null || aVar.f39599w != j)) {
            return null;
        }
        if (aVar == null) {
            aVar = new a(str);
            this.f39585ju.put(str, aVar);
        } else if (aVar.f39596i != null) {
            return null;
        }
        vf vfVar = new vf(aVar);
        aVar.f39596i = vfVar;
        this.f39586l.write("DIRTY " + str + '\n');
        this.f39586l.flush();
        return vfVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public synchronized void m41705vf(vf vfVar, boolean z) throws IOException {
        a aVar = vfVar.f39605a;
        if (aVar.f39596i != vfVar) {
            throw new IllegalStateException();
        }
        if (z && !aVar.f39595dt) {
            for (int i = 0; i < this.f39581fo; i++) {
                if (!vfVar.f39608t[i]) {
                    vfVar.m41734a();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!aVar.m41727a(i).exists()) {
                    vfVar.m41734a();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f39581fo; i2++) {
            File fileM41727a = aVar.m41727a(i2);
            if (z) {
                if (fileM41727a.exists()) {
                    File fileM41728vf = aVar.m41728vf(i2);
                    fileM41727a.renameTo(fileM41728vf);
                    long j = aVar.f39597t[i2];
                    long length = fileM41728vf.length();
                    aVar.f39597t[i2] = length;
                    this.f39592z = (this.f39592z - j) + length;
                }
            } else {
                m41707vf(fileM41727a);
            }
        }
        this.f39583h++;
        aVar.f39596i = null;
        if (aVar.f39595dt | z) {
            aVar.f39595dt = true;
            this.f39586l.write("CLEAN " + aVar.f39594a + aVar.m41729vf() + '\n');
            if (z) {
                long j2 = this.f39589qa;
                this.f39589qa = 1 + j2;
                aVar.f39599w = j2;
            }
        } else {
            this.f39585ju.remove(aVar.f39594a);
            this.f39586l.write("REMOVE " + aVar.f39594a + '\n');
        }
        this.f39586l.flush();
        if (this.f39592z > this.f39582g || m41697i()) {
            this.f39578a.submit(this.f39579cz);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public boolean m41697i() {
        int i = this.f39583h;
        return i >= 2000 && i >= this.f39585ju.size();
    }

    /* JADX INFO: renamed from: t */
    public synchronized boolean m41712t(String str) throws IOException {
        try {
            m41710w();
            m41696i(str);
            a aVar = this.f39585ju.get(str);
            if (aVar != null && aVar.f39596i == null) {
                for (int i = 0; i < this.f39581fo; i++) {
                    File fileM41728vf = aVar.m41728vf(i);
                    if (fileM41728vf.exists() && !fileM41728vf.delete()) {
                        throw new IOException("failed to delete ".concat(String.valueOf(fileM41728vf)));
                    }
                    this.f39592z -= aVar.f39597t[i];
                    aVar.f39597t[i] = 0;
                }
                this.f39583h++;
                this.f39586l.append((CharSequence) ("REMOVE " + str + '\n'));
                this.f39585ju.remove(str);
                if (m41697i()) {
                    this.f39578a.submit(this.f39579cz);
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m41710w() {
        if (this.f39586l == null) {
            throw new IllegalStateException("cache is closed");
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m41714vf() throws IOException {
        m41710w();
        m41698mj();
        this.f39586l.flush();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f39586l == null) {
                return;
            }
            for (a aVar : new ArrayList(this.f39585ju.values())) {
                if (aVar.f39596i != null) {
                    aVar.f39596i.m41734a();
                }
            }
            m41698mj();
            this.f39586l.close();
            this.f39586l = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public void m41698mj() throws IOException {
        long j = this.f39582g;
        long j2 = this.f39587lg;
        if (j2 >= 0) {
            j = j2;
        }
        while (this.f39592z > j) {
            m41712t(this.f39585ju.entrySet().iterator().next().getKey());
        }
        this.f39587lg = -1L;
    }

    /* JADX INFO: renamed from: vf */
    public void m41715vf(long j) {
        this.f39587lg = j;
        this.f39578a.submit(this.f39579cz);
    }

    public void delete() throws IOException {
        close();
        C8924dt.m41685vf(this.f39580dt);
    }

    /* JADX INFO: renamed from: i */
    private void m41696i(String str) {
        if (f39577vf.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: com.byazt.mf.vf$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 580, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE})
    public final class t implements Closeable {

        /* JADX INFO: renamed from: a */
        public final String f39600a;

        /* JADX INFO: renamed from: dt */
        public final InputStream[] f39601dt;

        /* JADX INFO: renamed from: i */
        public final long[] f39602i;

        /* JADX INFO: renamed from: t */
        public final long f39603t;

        private t(String str, long j, InputStream[] inputStreamArr, long[] jArr) {
            this.f39600a = str;
            this.f39603t = j;
            this.f39601dt = inputStreamArr;
            this.f39602i = jArr;
        }

        /* JADX INFO: renamed from: vf */
        public InputStream m41730vf(int i) {
            return this.f39601dt[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InputStream inputStream : this.f39601dt) {
                C7503a.m32099vf(inputStream);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.mf.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 580, 303})
    public final class vf {

        /* JADX INFO: renamed from: a */
        public final a f39605a;

        /* JADX INFO: renamed from: dt */
        public boolean f39606dt;

        /* JADX INFO: renamed from: i */
        public boolean f39607i;

        /* JADX INFO: renamed from: t */
        public final boolean[] f39608t;

        private vf(a aVar) {
            this.f39605a = aVar;
            this.f39608t = aVar.f39595dt ? null : new boolean[C8926vf.this.f39581fo];
        }

        /* JADX INFO: renamed from: vf */
        public OutputStream m41735vf(int i) throws IOException {
            FileOutputStream fileOutputStream;
            C26010vf c26010vf;
            if (i < 0 || i >= C8926vf.this.f39581fo) {
                throw new IllegalArgumentException("Expected index " + i + " to be greater than 0 and less than the maximum value count of " + C8926vf.this.f39581fo);
            }
            synchronized (C8926vf.this) {
                try {
                    if (this.f39605a.f39596i != this) {
                        throw new IllegalStateException();
                    }
                    if (!this.f39605a.f39595dt) {
                        this.f39608t[i] = true;
                    }
                    File fileM41727a = this.f39605a.m41727a(i);
                    try {
                        fileOutputStream = new FileOutputStream(fileM41727a);
                    } catch (FileNotFoundException unused) {
                        C8926vf.this.f39580dt.mkdirs();
                        try {
                            fileOutputStream = new FileOutputStream(fileM41727a);
                        } catch (FileNotFoundException unused2) {
                            return C8926vf.f39576t;
                        }
                    }
                    c26010vf = new C26010vf(fileOutputStream);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c26010vf;
        }

        /* JADX INFO: renamed from: vf */
        public void m41736vf() throws IOException {
            if (this.f39606dt) {
                C8926vf.this.m41705vf(this, false);
                C8926vf.this.m41712t(this.f39605a.f39594a);
            } else {
                C8926vf.this.m41705vf(this, true);
            }
            this.f39607i = true;
        }

        /* JADX INFO: renamed from: a */
        public void m41734a() throws IOException {
            C8926vf.this.m41705vf(this, false);
        }

        /* JADX INFO: renamed from: com.byazt.mf.vf$vf$vf, reason: collision with other inner class name */
        @InterfaceC10114vf(m49241vf = {0, 1, 580, 608})
        public final class C26010vf extends FilterOutputStream {
            private C26010vf(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i) {
                try {
                    ((FilterOutputStream) this).out.write(i);
                } catch (IOException unused) {
                    vf.this.f39606dt = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i, int i2) {
                try {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                } catch (IOException unused) {
                    vf.this.f39606dt = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                try {
                    ((FilterOutputStream) this).out.close();
                } catch (IOException unused) {
                    vf.this.f39606dt = true;
                }
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
            public void flush() {
                try {
                    ((FilterOutputStream) this).out.flush();
                } catch (IOException unused) {
                    vf.this.f39606dt = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.mf.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 580, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public final class a {

        /* JADX INFO: renamed from: a */
        public final String f39594a;

        /* JADX INFO: renamed from: dt */
        public boolean f39595dt;

        /* JADX INFO: renamed from: i */
        public vf f39596i;

        /* JADX INFO: renamed from: t */
        public final long[] f39597t;

        /* JADX INFO: renamed from: w */
        public long f39599w;

        private a(String str) {
            this.f39594a = str;
            this.f39597t = new long[C8926vf.this.f39581fo];
        }

        /* JADX INFO: renamed from: vf */
        public String m41729vf() throws IOException {
            StringBuilder sb = new StringBuilder();
            for (long j : this.f39597t) {
                sb.append(' ');
                sb.append(j);
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m41725vf(String[] strArr) throws IOException {
            if (strArr.length != C8926vf.this.f39581fo) {
                throw m41716a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f39597t[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m41716a(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private IOException m41716a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: vf */
        public File m41728vf(int i) {
            return new File(C8926vf.this.f39580dt, this.f39594a + "." + i);
        }

        /* JADX INFO: renamed from: a */
        public File m41727a(int i) {
            return new File(C8926vf.this.f39580dt, this.f39594a + "." + i + ".tmp");
        }
    }
}
