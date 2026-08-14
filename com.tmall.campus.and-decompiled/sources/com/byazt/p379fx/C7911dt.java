package com.byazt.p379fx;

import com.byazt.p492kw.C8741l;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p705ur.InterfaceC10263vf;
import com.byazt.p771xl.C10744i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.byazt.fx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 525, 71})
public final class C7911dt implements Closeable, Flushable {

    /* JADX INFO: renamed from: ju */
    public static final /* synthetic */ boolean f33879ju = true;

    /* JADX INFO: renamed from: vf */
    public static final Pattern f33880vf = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: a */
    public final InterfaceC10263vf f33881a;

    /* JADX INFO: renamed from: c */
    public long f33882c;

    /* JADX INFO: renamed from: cp */
    public final Runnable f33883cp;

    /* JADX INFO: renamed from: cz */
    public final int f33884cz;

    /* JADX INFO: renamed from: dt */
    public final int f33885dt;

    /* JADX INFO: renamed from: fo */
    public boolean f33886fo;

    /* JADX INFO: renamed from: g */
    public boolean f33887g;

    /* JADX INFO: renamed from: h */
    public final File f33888h;

    /* JADX INFO: renamed from: i */
    public InterfaceC8734dt f33889i;

    /* JADX INFO: renamed from: jq */
    public long f33890jq;

    /* JADX INFO: renamed from: l */
    public boolean f33891l;

    /* JADX INFO: renamed from: lg */
    public final File f33892lg;

    /* JADX INFO: renamed from: mj */
    public int f33893mj;

    /* JADX INFO: renamed from: ot */
    public final Executor f33894ot;

    /* JADX INFO: renamed from: qa */
    public final File f33895qa;

    /* JADX INFO: renamed from: t */
    public final File f33896t;

    /* JADX INFO: renamed from: tn */
    public long f33897tn;

    /* JADX INFO: renamed from: w */
    public final LinkedHashMap<String, a> f33898w;

    /* JADX INFO: renamed from: y */
    public boolean f33899y;

    /* JADX INFO: renamed from: z */
    public boolean f33900z;

    /* JADX INFO: renamed from: vf */
    public synchronized void m35027vf() throws IOException {
        try {
            if (!f33879ju && !Thread.holdsLock(this)) {
                throw new AssertionError();
            }
            if (this.f33887g) {
                return;
            }
            if (this.f33881a.mo50251dt(this.f33895qa)) {
                if (this.f33881a.mo50251dt(this.f33888h)) {
                    this.f33881a.delete(this.f33895qa);
                } else {
                    this.f33881a.mo50255vf(this.f33895qa, this.f33888h);
                }
            }
            if (this.f33881a.mo50251dt(this.f33888h)) {
                try {
                    m35020w();
                    m35021y();
                    this.f33887g = true;
                    return;
                } catch (IOException e) {
                    C10744i.m52748a().mo52758vf(5, "DiskLruCache " + this.f33896t + " is corrupt: " + e.getMessage() + ", removing", e);
                    try {
                        delete();
                        this.f33886fo = false;
                        m35022a();
                        this.f33887g = true;
                    } catch (Throwable th) {
                        this.f33886fo = false;
                        throw th;
                    }
                }
            }
            m35022a();
            this.f33887g = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: w */
    private void m35020w() throws IOException {
        InterfaceC8738i interfaceC8738iM40578vf = C8741l.m40578vf(this.f33881a.mo50254vf(this.f33888h));
        try {
            String strMo40558qa = interfaceC8738iM40578vf.mo40558qa();
            String strMo40558qa2 = interfaceC8738iM40578vf.mo40558qa();
            String strMo40558qa3 = interfaceC8738iM40578vf.mo40558qa();
            String strMo40558qa4 = interfaceC8738iM40578vf.mo40558qa();
            String strMo40558qa5 = interfaceC8738iM40578vf.mo40558qa();
            if (!"libcore.io.DiskLruCache".equals(strMo40558qa) || !"1".equals(strMo40558qa2) || !Integer.toString(this.f33884cz).equals(strMo40558qa3) || !Integer.toString(this.f33885dt).equals(strMo40558qa4) || !"".equals(strMo40558qa5)) {
                throw new IOException("unexpected journal header: [" + strMo40558qa + ", " + strMo40558qa2 + ", " + strMo40558qa4 + ", " + strMo40558qa5 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    m35019vf(interfaceC8738iM40578vf.mo40558qa());
                    i++;
                } catch (EOFException unused) {
                    this.f33893mj = i - this.f33898w.size();
                    if (!interfaceC8738iM40578vf.mo40554i()) {
                        m35022a();
                    } else {
                        this.f33889i = m35018mj();
                    }
                    C9649t.m46157vf(interfaceC8738iM40578vf);
                    return;
                }
            }
        } catch (Throwable th) {
            C9649t.m46157vf(interfaceC8738iM40578vf);
            throw th;
        }
    }

    /* JADX INFO: renamed from: mj */
    private InterfaceC8734dt m35018mj() throws FileNotFoundException {
        return C8741l.m40577vf(new C7912i(this.f33881a.mo50253t(this.f33888h)) { // from class: com.byazt.fx.dt.1

            /* JADX INFO: renamed from: vf */
            public static final /* synthetic */ boolean f33901vf = true;

            @Override // com.byazt.p379fx.C7912i
            /* JADX INFO: renamed from: vf */
            public void mo35030vf(IOException iOException) {
                if (!f33901vf && !Thread.holdsLock(C7911dt.this)) {
                    throw new AssertionError();
                }
                C7911dt.this.f33899y = true;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private void m35019vf(String str) throws IOException {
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
                this.f33898w.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        a aVar = this.f33898w.get(strSubstring);
        if (aVar == null) {
            aVar = new a(strSubstring);
            this.f33898w.put(strSubstring, aVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith("CLEAN")) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
            aVar.f33905i = true;
            aVar.f33909w = null;
            aVar.m35033vf(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith("DIRTY")) {
            aVar.f33909w = new vf(aVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith("READ")) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: y */
    private void m35021y() throws IOException {
        this.f33881a.delete(this.f33892lg);
        Iterator<a> it = this.f33898w.values().iterator();
        while (it.hasNext()) {
            a next = it.next();
            int i = 0;
            if (next.f33909w == null) {
                while (i < this.f33885dt) {
                    this.f33897tn += next.f33903a[i];
                    i++;
                }
            } else {
                next.f33909w = null;
                while (i < this.f33885dt) {
                    this.f33881a.delete(next.f33907t[i]);
                    this.f33881a.delete(next.f33904dt[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m35022a() throws IOException {
        try {
            InterfaceC8734dt interfaceC8734dt = this.f33889i;
            if (interfaceC8734dt != null) {
                interfaceC8734dt.close();
            }
            InterfaceC8734dt interfaceC8734dtM40577vf = C8741l.m40577vf(this.f33881a.mo50250a(this.f33892lg));
            try {
                interfaceC8734dtM40577vf.mo40533a("libcore.io.DiskLruCache").mo40534g(10);
                interfaceC8734dtM40577vf.mo40533a("1").mo40534g(10);
                interfaceC8734dtM40577vf.mo40535l(this.f33884cz).mo40534g(10);
                interfaceC8734dtM40577vf.mo40535l(this.f33885dt).mo40534g(10);
                interfaceC8734dtM40577vf.mo40534g(10);
                for (a aVar : this.f33898w.values()) {
                    if (aVar.f33909w != null) {
                        interfaceC8734dtM40577vf.mo40533a("DIRTY").mo40534g(32);
                        interfaceC8734dtM40577vf.mo40533a(aVar.f33908vf);
                        interfaceC8734dtM40577vf.mo40534g(10);
                    } else {
                        interfaceC8734dtM40577vf.mo40533a("CLEAN").mo40534g(32);
                        interfaceC8734dtM40577vf.mo40533a(aVar.f33908vf);
                        aVar.m35032vf(interfaceC8734dtM40577vf);
                        interfaceC8734dtM40577vf.mo40534g(10);
                    }
                }
                interfaceC8734dtM40577vf.close();
                if (this.f33881a.mo50251dt(this.f33888h)) {
                    this.f33881a.mo50255vf(this.f33888h, this.f33895qa);
                }
                this.f33881a.mo50255vf(this.f33892lg, this.f33888h);
                this.f33881a.delete(this.f33895qa);
                this.f33889i = m35018mj();
                this.f33899y = false;
                this.f33891l = false;
            } catch (Throwable th) {
                interfaceC8734dtM40577vf.close();
                throw th;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public synchronized vf m35026vf(String str, long j) throws IOException {
        m35027vf();
        m35017g();
        m35016a(str);
        a aVar = this.f33898w.get(str);
        if (j != -1 && (aVar == null || aVar.f33906mj != j)) {
            return null;
        }
        if (aVar != null && aVar.f33909w != null) {
            return null;
        }
        if (!this.f33900z && !this.f33891l) {
            this.f33889i.mo40533a("DIRTY").mo40534g(32).mo40533a(str).mo40534g(10);
            this.f33889i.flush();
            if (this.f33899y) {
                return null;
            }
            if (aVar == null) {
                aVar = new a(str);
                this.f33898w.put(str, aVar);
            }
            vf vfVar = new vf(aVar);
            aVar.f33909w = vfVar;
            return vfVar;
        }
        this.f33894ot.execute(this.f33883cp);
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m35028vf(vf vfVar, boolean z) throws IOException {
        a aVar = vfVar.f33918vf;
        if (aVar.f33909w != vfVar) {
            throw new IllegalStateException();
        }
        if (z && !aVar.f33905i) {
            for (int i = 0; i < this.f33885dt; i++) {
                if (!vfVar.f33915a[i]) {
                    vfVar.m35036t();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!this.f33881a.mo50251dt(aVar.f33904dt[i])) {
                    vfVar.m35036t();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f33885dt; i2++) {
            File file = aVar.f33904dt[i2];
            if (z) {
                if (this.f33881a.mo50251dt(file)) {
                    File file2 = aVar.f33907t[i2];
                    this.f33881a.mo50255vf(file, file2);
                    long j = aVar.f33903a[i2];
                    long jMo50252i = this.f33881a.mo50252i(file2);
                    aVar.f33903a[i2] = jMo50252i;
                    this.f33897tn = (this.f33897tn - j) + jMo50252i;
                }
            } else {
                this.f33881a.delete(file);
            }
        }
        this.f33893mj++;
        aVar.f33909w = null;
        if (aVar.f33905i | z) {
            aVar.f33905i = true;
            this.f33889i.mo40533a("CLEAN").mo40534g(32);
            this.f33889i.mo40533a(aVar.f33908vf);
            aVar.m35032vf(this.f33889i);
            this.f33889i.mo40534g(10);
            if (z) {
                long j2 = this.f33882c;
                this.f33882c = 1 + j2;
                aVar.f33906mj = j2;
            }
        } else {
            this.f33898w.remove(aVar.f33908vf);
            this.f33889i.mo40533a("REMOVE").mo40534g(32);
            this.f33889i.mo40533a(aVar.f33908vf);
            this.f33889i.mo40534g(10);
        }
        this.f33889i.flush();
        if (this.f33897tn > this.f33890jq || m35025t()) {
            this.f33894ot.execute(this.f33883cp);
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m35025t() {
        int i = this.f33893mj;
        return i >= 2000 && i >= this.f33898w.size();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m35029vf(a aVar) throws IOException {
        vf vfVar = aVar.f33909w;
        if (vfVar != null) {
            vfVar.m35038vf();
        }
        for (int i = 0; i < this.f33885dt; i++) {
            this.f33881a.delete(aVar.f33907t[i]);
            long j = this.f33897tn;
            long[] jArr = aVar.f33903a;
            this.f33897tn = j - jArr[i];
            jArr[i] = 0;
        }
        this.f33893mj++;
        this.f33889i.mo40533a("REMOVE").mo40534g(32).mo40533a(aVar.f33908vf).mo40534g(10);
        this.f33898w.remove(aVar.f33908vf);
        if (m35025t()) {
            this.f33894ot.execute(this.f33883cp);
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    public synchronized boolean m35023dt() {
        return this.f33886fo;
    }

    /* JADX INFO: renamed from: g */
    private synchronized void m35017g() {
        if (m35023dt()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public synchronized void flush() throws IOException {
        if (this.f33887g) {
            m35017g();
            m35024i();
            this.f33889i.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        try {
            if (this.f33887g && !this.f33886fo) {
                for (a aVar : (a[]) this.f33898w.values().toArray(new a[this.f33898w.size()])) {
                    vf vfVar = aVar.f33909w;
                    if (vfVar != null) {
                        vfVar.m35036t();
                    }
                }
                m35024i();
                this.f33889i.close();
                this.f33889i = null;
                this.f33886fo = true;
                return;
            }
            this.f33886fo = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public void m35024i() throws IOException {
        while (this.f33897tn > this.f33890jq) {
            m35029vf(this.f33898w.values().iterator().next());
        }
        this.f33900z = false;
    }

    public void delete() throws IOException {
        close();
        this.f33881a.mo50256w(this.f33896t);
    }

    /* JADX INFO: renamed from: a */
    private void m35016a(String str) {
        if (f33880vf.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: com.byazt.fx.dt$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 525, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_OUTFPS_LIST})
    public final class t implements Closeable {

        /* JADX INFO: renamed from: a */
        public final String f33911a;

        /* JADX INFO: renamed from: dt */
        public final InterfaceC8747tn[] f33912dt;

        /* JADX INFO: renamed from: t */
        public final long f33913t;

        /* JADX INFO: renamed from: vf */
        public final /* synthetic */ C7911dt f33914vf;

        /* JADX INFO: renamed from: vf */
        public vf m35034vf() throws IOException {
            return this.f33914vf.m35026vf(this.f33911a, this.f33913t);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            for (InterfaceC8747tn interfaceC8747tn : this.f33912dt) {
                C9649t.m46157vf(interfaceC8747tn);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.fx.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 525, 111})
    public final class vf {

        /* JADX INFO: renamed from: a */
        public final boolean[] f33915a;

        /* JADX INFO: renamed from: dt */
        public boolean f33916dt;

        /* JADX INFO: renamed from: vf */
        public final a f33918vf;

        public vf(a aVar) {
            this.f33918vf = aVar;
            this.f33915a = aVar.f33905i ? null : new boolean[C7911dt.this.f33885dt];
        }

        /* JADX INFO: renamed from: vf */
        public void m35038vf() {
            if (this.f33918vf.f33909w != this) {
                return;
            }
            int i = 0;
            while (true) {
                C7911dt c7911dt = C7911dt.this;
                if (i < c7911dt.f33885dt) {
                    try {
                        c7911dt.f33881a.delete(this.f33918vf.f33904dt[i]);
                    } catch (IOException unused) {
                    }
                    i++;
                } else {
                    this.f33918vf.f33909w = null;
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public InterfaceC8739jq m35037vf(int i) {
            synchronized (C7911dt.this) {
                try {
                    if (this.f33916dt) {
                        throw new IllegalStateException();
                    }
                    a aVar = this.f33918vf;
                    if (aVar.f33909w != this) {
                        return C8741l.m40579vf();
                    }
                    if (!aVar.f33905i) {
                        this.f33915a[i] = true;
                    }
                    try {
                        return new C7912i(C7911dt.this.f33881a.mo50250a(aVar.f33904dt[i])) { // from class: com.byazt.fx.dt.vf.1
                            @Override // com.byazt.p379fx.C7912i
                            /* JADX INFO: renamed from: vf */
                            public void mo35030vf(IOException iOException) {
                                synchronized (C7911dt.this) {
                                    vf.this.m35038vf();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return C8741l.m40579vf();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m35035a() throws IOException {
            synchronized (C7911dt.this) {
                try {
                    if (this.f33916dt) {
                        throw new IllegalStateException();
                    }
                    if (this.f33918vf.f33909w == this) {
                        C7911dt.this.m35028vf(this, true);
                    }
                    this.f33916dt = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: t */
        public void m35036t() throws IOException {
            synchronized (C7911dt.this) {
                try {
                    if (this.f33916dt) {
                        throw new IllegalStateException();
                    }
                    if (this.f33918vf.f33909w == this) {
                        C7911dt.this.m35028vf(this, false);
                    }
                    this.f33916dt = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.fx.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 525, 494})
    public final class a {

        /* JADX INFO: renamed from: a */
        public final long[] f33903a;

        /* JADX INFO: renamed from: dt */
        public final File[] f33904dt;

        /* JADX INFO: renamed from: i */
        public boolean f33905i;

        /* JADX INFO: renamed from: mj */
        public long f33906mj;

        /* JADX INFO: renamed from: t */
        public final File[] f33907t;

        /* JADX INFO: renamed from: vf */
        public final String f33908vf;

        /* JADX INFO: renamed from: w */
        public vf f33909w;

        public a(String str) {
            this.f33908vf = str;
            int i = C7911dt.this.f33885dt;
            this.f33903a = new long[i];
            this.f33907t = new File[i];
            this.f33904dt = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < C7911dt.this.f33885dt; i2++) {
                sb.append(i2);
                this.f33907t[i2] = new File(C7911dt.this.f33896t, sb.toString());
                sb.append(".tmp");
                this.f33904dt[i2] = new File(C7911dt.this.f33896t, sb.toString());
                sb.setLength(length);
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m35033vf(String[] strArr) throws IOException {
            if (strArr.length != C7911dt.this.f33885dt) {
                throw m35031a(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f33903a[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m35031a(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m35032vf(InterfaceC8734dt interfaceC8734dt) throws IOException {
            for (long j : this.f33903a) {
                interfaceC8734dt.mo40534g(32).mo40535l(j);
            }
        }

        /* JADX INFO: renamed from: a */
        private IOException m35031a(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }
    }
}
