package com.anythink.core.common.p164n.p166b.p167a.p168a;

import com.anythink.core.common.p164n.p166b.C4999aa;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p173f.InterfaceC4983a;
import com.anythink.core.common.p164n.p166b.p167a.p174g.C4986c;
import com.anythink.core.common.p164n.p179c.C5048n;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5039e;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.anythink.core.common.p164n.p179c.InterfaceC5057w;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.Flushable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.d */
/* JADX INFO: loaded from: classes2.dex */
public final class C4941d implements Closeable, Flushable {

    /* JADX INFO: renamed from: a */
    static final String f15513a = "journal";

    /* JADX INFO: renamed from: b */
    static final String f15514b = "journal.tmp";

    /* JADX INFO: renamed from: c */
    static final String f15515c = "journal.bkp";

    /* JADX INFO: renamed from: d */
    static final String f15516d = "libcore.io.DiskLruCache";

    /* JADX INFO: renamed from: e */
    static final String f15517e = "1";

    /* JADX INFO: renamed from: f */
    static final long f15518f = -1;

    /* JADX INFO: renamed from: g */
    static final Pattern f15519g = Pattern.compile("[a-z0-9_-]{1,120}");

    /* JADX INFO: renamed from: s */
    static final /* synthetic */ boolean f15520s = true;

    /* JADX INFO: renamed from: t */
    private static final String f15521t = "CLEAN";

    /* JADX INFO: renamed from: u */
    private static final String f15522u = "DIRTY";

    /* JADX INFO: renamed from: v */
    private static final String f15523v = "REMOVE";

    /* JADX INFO: renamed from: w */
    private static final String f15524w = "READ";

    /* JADX INFO: renamed from: B */
    private long f15526B;

    /* JADX INFO: renamed from: E */
    private final Executor f15529E;

    /* JADX INFO: renamed from: h */
    final InterfaceC4983a f15531h;

    /* JADX INFO: renamed from: i */
    final File f15532i;

    /* JADX INFO: renamed from: k */
    InterfaceC5038d f15534k;

    /* JADX INFO: renamed from: m */
    int f15536m;

    /* JADX INFO: renamed from: n */
    boolean f15537n;

    /* JADX INFO: renamed from: o */
    boolean f15538o;

    /* JADX INFO: renamed from: p */
    boolean f15539p;

    /* JADX INFO: renamed from: q */
    boolean f15540q;

    /* JADX INFO: renamed from: r */
    boolean f15541r;

    /* JADX INFO: renamed from: x */
    private final File f15542x;

    /* JADX INFO: renamed from: y */
    private final File f15543y;

    /* JADX INFO: renamed from: z */
    private final File f15544z;

    /* JADX INFO: renamed from: C */
    private long f15527C = 0;

    /* JADX INFO: renamed from: l */
    final LinkedHashMap<String, b> f15535l = new LinkedHashMap<>(0, 0.75f, true);

    /* JADX INFO: renamed from: D */
    private long f15528D = 0;

    /* JADX INFO: renamed from: F */
    private final Runnable f15530F = new Runnable() { // from class: com.anythink.core.common.n.b.a.a.d.1
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C4941d.this) {
                C4941d c4941d = C4941d.this;
                if ((!c4941d.f15538o) || c4941d.f15539p) {
                    return;
                }
                try {
                    c4941d.m11934h();
                } catch (IOException unused) {
                    C4941d.this.f15540q = true;
                }
                try {
                    if (C4941d.this.m11932f()) {
                        C4941d.this.m11927b();
                        C4941d.this.f15536m = 0;
                    }
                } catch (IOException unused2) {
                    C4941d c4941d2 = C4941d.this;
                    c4941d2.f15541r = true;
                    c4941d2.f15534k = C5048n.m13227a(C5048n.m13229a());
                }
            }
        }
    };

    /* JADX INFO: renamed from: A */
    private final int f15525A = 201105;

    /* JADX INFO: renamed from: j */
    final int f15533j = 2;

    private C4941d(InterfaceC4983a interfaceC4983a, File file, long j, Executor executor) {
        this.f15531h = interfaceC4983a;
        this.f15532i = file;
        this.f15542x = new File(file, f15513a);
        this.f15543y = new File(file, f15514b);
        this.f15544z = new File(file, f15515c);
        this.f15526B = j;
        this.f15529E = executor;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11923a() {
        try {
            if (!f15520s && !Thread.holdsLock(this)) {
                throw new AssertionError();
            }
            if (this.f15538o) {
                return;
            }
            if (this.f15531h.mo12385e(this.f15544z)) {
                if (this.f15531h.mo12385e(this.f15542x)) {
                    this.f15531h.mo12384d(this.f15544z);
                } else {
                    this.f15531h.mo12381a(this.f15544z, this.f15542x);
                }
            }
            if (this.f15531h.mo12385e(this.f15542x)) {
                try {
                    m11917l();
                    m11919n();
                    this.f15538o = true;
                    return;
                } catch (IOException e) {
                    C4986c.m12420e().mo12403a(5, "DiskLruCache " + this.f15532i + " is corrupt: " + e.getMessage() + ", removing", e);
                    try {
                        m11935i();
                        this.f15539p = false;
                        m11927b();
                        this.f15538o = true;
                    } catch (Throwable th) {
                        this.f15539p = false;
                        throw th;
                    }
                }
            }
            m11927b();
            this.f15538o = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4941d m11913a(InterfaceC4983a interfaceC4983a, File file, long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        return new C4941d(interfaceC4983a, file, j, new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C4955c.m12081a(C4999aa.f16108a + " DiskLruCache", true)));
    }

    /* JADX INFO: renamed from: l */
    private void m11917l() {
        String strMo13143w;
        String strSubstring;
        InterfaceC5039e interfaceC5039eM13228a = C5048n.m13228a(this.f15531h.mo12380a(this.f15542x));
        try {
            String strMo13143w2 = interfaceC5039eM13228a.mo13143w();
            String strMo13143w3 = interfaceC5039eM13228a.mo13143w();
            String strMo13143w4 = interfaceC5039eM13228a.mo13143w();
            String strMo13143w5 = interfaceC5039eM13228a.mo13143w();
            String strMo13143w6 = interfaceC5039eM13228a.mo13143w();
            if (!f15516d.equals(strMo13143w2) || !"1".equals(strMo13143w3) || !Integer.toString(this.f15525A).equals(strMo13143w4) || !Integer.toString(this.f15533j).equals(strMo13143w5) || !"".equals(strMo13143w6)) {
                throw new IOException("unexpected journal header: [" + strMo13143w2 + ", " + strMo13143w3 + ", " + strMo13143w5 + ", " + strMo13143w6 + "]");
            }
            int i = 0;
            while (true) {
                try {
                    strMo13143w = interfaceC5039eM13228a.mo13143w();
                    int iIndexOf = strMo13143w.indexOf(32);
                    if (iIndexOf == -1) {
                        throw new IOException("unexpected journal line: ".concat(strMo13143w));
                    }
                    int i2 = iIndexOf + 1;
                    int iIndexOf2 = strMo13143w.indexOf(32, i2);
                    if (iIndexOf2 == -1) {
                        strSubstring = strMo13143w.substring(i2);
                        if (iIndexOf == 6 && strMo13143w.startsWith(f15523v)) {
                            this.f15535l.remove(strSubstring);
                        }
                        i++;
                    } else {
                        strSubstring = strMo13143w.substring(i2, iIndexOf2);
                    }
                    b bVar = this.f15535l.get(strSubstring);
                    if (bVar == null) {
                        bVar = new b(strSubstring);
                        this.f15535l.put(strSubstring, bVar);
                    }
                    if (iIndexOf2 != -1 && iIndexOf == 5 && strMo13143w.startsWith(f15521t)) {
                        String[] strArrSplit = strMo13143w.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
                        bVar.f15561e = true;
                        bVar.f15562f = null;
                        bVar.m11949a(strArrSplit);
                    } else if (iIndexOf2 == -1 && iIndexOf == 5 && strMo13143w.startsWith(f15522u)) {
                        bVar.f15562f = new a(bVar);
                    } else if (iIndexOf2 != -1 || iIndexOf != 4 || !strMo13143w.startsWith(f15524w)) {
                        break;
                    }
                    i++;
                } catch (EOFException unused) {
                    this.f15536m = i - this.f15535l.size();
                    if (!interfaceC5039eM13228a.mo13111g()) {
                        m11927b();
                    } else {
                        this.f15534k = m11918m();
                    }
                    interfaceC5039eM13228a.close();
                    return;
                }
            }
            throw new IOException("unexpected journal line: ".concat(strMo13143w));
        } catch (Throwable th) {
            try {
                interfaceC5039eM13228a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private InterfaceC5038d m11918m() {
        return C5048n.m13227a(new C4942e(this.f15531h.mo12383c(this.f15542x)) { // from class: com.anythink.core.common.n.b.a.a.d.2

            /* JADX INFO: renamed from: a */
            static final /* synthetic */ boolean f15546a = true;

            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.C4942e
            /* JADX INFO: renamed from: b */
            public final void mo11938b() {
                if (!f15546a && !Thread.holdsLock(C4941d.this)) {
                    throw new AssertionError();
                }
                C4941d.this.f15537n = true;
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m11915d(String str) throws IOException {
        String strSubstring;
        int iIndexOf = str.indexOf(32);
        if (iIndexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = str.indexOf(32, i);
        if (iIndexOf2 == -1) {
            strSubstring = str.substring(i);
            if (iIndexOf == 6 && str.startsWith(f15523v)) {
                this.f15535l.remove(strSubstring);
                return;
            }
        } else {
            strSubstring = str.substring(i, iIndexOf2);
        }
        b bVar = this.f15535l.get(strSubstring);
        if (bVar == null) {
            bVar = new b(strSubstring);
            this.f15535l.put(strSubstring, bVar);
        }
        if (iIndexOf2 != -1 && iIndexOf == 5 && str.startsWith(f15521t)) {
            String[] strArrSplit = str.substring(iIndexOf2 + 1).split(TextNode.PADDING_TEXT);
            bVar.f15561e = true;
            bVar.f15562f = null;
            bVar.m11949a(strArrSplit);
            return;
        }
        if (iIndexOf2 == -1 && iIndexOf == 5 && str.startsWith(f15522u)) {
            bVar.f15562f = new a(bVar);
        } else if (iIndexOf2 != -1 || iIndexOf != 4 || !str.startsWith(f15524w)) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: n */
    private void m11919n() {
        this.f15531h.mo12384d(this.f15543y);
        Iterator<b> it = this.f15535l.values().iterator();
        while (it.hasNext()) {
            b next = it.next();
            int i = 0;
            if (next.f15562f == null) {
                while (i < this.f15533j) {
                    this.f15527C += next.f15558b[i];
                    i++;
                }
            } else {
                next.f15562f = null;
                while (i < this.f15533j) {
                    this.f15531h.mo12384d(next.f15559c[i]);
                    this.f15531h.mo12384d(next.f15560d[i]);
                    i++;
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m11927b() {
        try {
            InterfaceC5038d interfaceC5038d = this.f15534k;
            if (interfaceC5038d != null) {
                interfaceC5038d.close();
            }
            InterfaceC5038d interfaceC5038dM13227a = C5048n.m13227a(this.f15531h.mo12382b(this.f15543y));
            try {
                interfaceC5038dM13227a.mo13085b(f15516d).mo13125l(10);
                interfaceC5038dM13227a.mo13085b("1").mo13125l(10);
                interfaceC5038dM13227a.mo13132o(this.f15525A).mo13125l(10);
                interfaceC5038dM13227a.mo13132o(this.f15533j).mo13125l(10);
                interfaceC5038dM13227a.mo13125l(10);
                for (b bVar : this.f15535l.values()) {
                    if (bVar.f15562f != null) {
                        interfaceC5038dM13227a.mo13085b(f15522u).mo13125l(32);
                        interfaceC5038dM13227a.mo13085b(bVar.f15557a);
                        interfaceC5038dM13227a.mo13125l(10);
                    } else {
                        interfaceC5038dM13227a.mo13085b(f15521t).mo13125l(32);
                        interfaceC5038dM13227a.mo13085b(bVar.f15557a);
                        bVar.m11948a(interfaceC5038dM13227a);
                        interfaceC5038dM13227a.mo13125l(10);
                    }
                }
                interfaceC5038dM13227a.close();
                if (this.f15531h.mo12385e(this.f15542x)) {
                    this.f15531h.mo12381a(this.f15542x, this.f15544z);
                }
                this.f15531h.mo12381a(this.f15543y, this.f15542x);
                this.f15531h.mo12384d(this.f15544z);
                this.f15534k = m11918m();
                this.f15537n = false;
                this.f15541r = false;
            } finally {
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized c m11922a(String str) {
        m11923a();
        m11920o();
        m11916e(str);
        b bVar = this.f15535l.get(str);
        if (bVar != null && bVar.f15561e) {
            c cVarM11947a = bVar.m11947a();
            if (cVarM11947a == null) {
                return null;
            }
            this.f15536m++;
            this.f15534k.mo13085b(f15524w).mo13125l(32).mo13085b(str).mo13125l(10);
            if (m11932f()) {
                this.f15529E.execute(this.f15530F);
            }
            return cVarM11947a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final a m11926b(String str) {
        return m11921a(str, -1L);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized a m11921a(String str, long j) {
        m11923a();
        m11920o();
        m11916e(str);
        b bVar = this.f15535l.get(str);
        if (j != -1 && (bVar == null || bVar.f15563g != j)) {
            return null;
        }
        if (bVar != null && bVar.f15562f != null) {
            return null;
        }
        if (!this.f15540q && !this.f15541r) {
            this.f15534k.mo13085b(f15522u).mo13125l(32).mo13085b(str).mo13125l(10);
            this.f15534k.flush();
            if (this.f15537n) {
                return null;
            }
            if (bVar == null) {
                bVar = new b(str);
                this.f15535l.put(str, bVar);
            }
            a aVar = new a(bVar);
            bVar.f15562f = aVar;
            return aVar;
        }
        this.f15529E.execute(this.f15530F);
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final File m11928c() {
        return this.f15532i;
    }

    /* JADX INFO: renamed from: d */
    public final synchronized long m11930d() {
        return this.f15526B;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m11914a(long j) {
        this.f15526B = j;
        if (this.f15538o) {
            this.f15529E.execute(this.f15530F);
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized long m11931e() {
        m11923a();
        return this.f15527C;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m11924a(a aVar, boolean z) {
        b bVar = aVar.f15552a;
        if (bVar.f15562f != aVar) {
            throw new IllegalStateException();
        }
        if (z && !bVar.f15561e) {
            for (int i = 0; i < this.f15533j; i++) {
                if (!aVar.f15553b[i]) {
                    aVar.m11945c();
                    throw new IllegalStateException("Newly created entry didn't create value for index ".concat(String.valueOf(i)));
                }
                if (!this.f15531h.mo12385e(bVar.f15560d[i])) {
                    aVar.m11945c();
                    return;
                }
            }
        }
        for (int i2 = 0; i2 < this.f15533j; i2++) {
            File file = bVar.f15560d[i2];
            if (z) {
                if (this.f15531h.mo12385e(file)) {
                    File file2 = bVar.f15559c[i2];
                    this.f15531h.mo12381a(file, file2);
                    long j = bVar.f15558b[i2];
                    long jMo12386f = this.f15531h.mo12386f(file2);
                    bVar.f15558b[i2] = jMo12386f;
                    this.f15527C = (this.f15527C - j) + jMo12386f;
                }
            } else {
                this.f15531h.mo12384d(file);
            }
        }
        this.f15536m++;
        bVar.f15562f = null;
        if (bVar.f15561e | z) {
            bVar.f15561e = true;
            this.f15534k.mo13085b(f15521t).mo13125l(32);
            this.f15534k.mo13085b(bVar.f15557a);
            bVar.m11948a(this.f15534k);
            this.f15534k.mo13125l(10);
            if (z) {
                long j2 = this.f15528D;
                this.f15528D = 1 + j2;
                bVar.f15563g = j2;
            }
        } else {
            this.f15535l.remove(bVar.f15557a);
            this.f15534k.mo13085b(f15523v).mo13125l(32);
            this.f15534k.mo13085b(bVar.f15557a);
            this.f15534k.mo13125l(10);
        }
        this.f15534k.flush();
        if (this.f15527C > this.f15526B || m11932f()) {
            this.f15529E.execute(this.f15530F);
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m11932f() {
        int i = this.f15536m;
        return i >= 2000 && i >= this.f15535l.size();
    }

    /* JADX INFO: renamed from: c */
    public final synchronized boolean m11929c(String str) {
        m11923a();
        m11920o();
        m11916e(str);
        b bVar = this.f15535l.get(str);
        if (bVar == null) {
            return false;
        }
        m11925a(bVar);
        if (this.f15527C <= this.f15526B) {
            this.f15540q = false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11925a(b bVar) {
        a aVar = bVar.f15562f;
        if (aVar != null) {
            aVar.m11943a();
        }
        for (int i = 0; i < this.f15533j; i++) {
            this.f15531h.mo12384d(bVar.f15559c[i]);
            long j = this.f15527C;
            long[] jArr = bVar.f15558b;
            this.f15527C = j - jArr[i];
            jArr[i] = 0;
        }
        this.f15536m++;
        this.f15534k.mo13085b(f15523v).mo13125l(32).mo13085b(bVar.f15557a).mo13125l(10);
        this.f15535l.remove(bVar.f15557a);
        if (m11932f()) {
            this.f15529E.execute(this.f15530F);
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m11933g() {
        return this.f15539p;
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m11920o() {
        if (m11933g()) {
            throw new IllegalStateException("cache is closed");
        }
    }

    @Override // java.io.Flushable
    public final synchronized void flush() {
        if (this.f15538o) {
            m11920o();
            m11934h();
            this.f15534k.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f15538o && !this.f15539p) {
                for (b bVar : (b[]) this.f15535l.values().toArray(new b[this.f15535l.size()])) {
                    a aVar = bVar.f15562f;
                    if (aVar != null) {
                        aVar.m11945c();
                    }
                }
                m11934h();
                this.f15534k.close();
                this.f15534k = null;
                this.f15539p = true;
                return;
            }
            this.f15539p = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m11934h() {
        while (this.f15527C > this.f15526B) {
            m11925a(this.f15535l.values().iterator().next());
        }
        this.f15540q = false;
    }

    /* JADX INFO: renamed from: i */
    public final void m11935i() {
        close();
        this.f15531h.mo12387g(this.f15532i);
    }

    /* JADX INFO: renamed from: j */
    public final synchronized void m11936j() {
        try {
            m11923a();
            for (b bVar : (b[]) this.f15535l.values().toArray(new b[this.f15535l.size()])) {
                m11925a(bVar);
            }
            this.f15540q = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m11916e(String str) {
        if (f15519g.matcher(str).matches()) {
            return;
        }
        throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
    }

    /* JADX INFO: renamed from: k */
    public final synchronized Iterator<c> m11937k() {
        m11923a();
        return new Iterator<c>() { // from class: com.anythink.core.common.n.b.a.a.d.3

            /* JADX INFO: renamed from: a */
            final Iterator<b> f15548a;

            /* JADX INFO: renamed from: b */
            c f15549b;

            /* JADX INFO: renamed from: c */
            c f15550c;

            {
                this.f15548a = new ArrayList(C4941d.this.f15535l.values()).iterator();
            }

            @Override // java.util.Iterator
            public final boolean hasNext() {
                c cVarM11947a;
                if (this.f15549b != null) {
                    return true;
                }
                synchronized (C4941d.this) {
                    try {
                        if (C4941d.this.f15539p) {
                            return false;
                        }
                        while (this.f15548a.hasNext()) {
                            b next = this.f15548a.next();
                            if (next.f15561e && (cVarM11947a = next.m11947a()) != null) {
                                this.f15549b = cVarM11947a;
                                return true;
                            }
                        }
                        return false;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            /* JADX INFO: renamed from: a */
            private c m11939a() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                c cVar = this.f15549b;
                this.f15550c = cVar;
                this.f15549b = null;
                return cVar;
            }

            @Override // java.util.Iterator
            public final void remove() {
                c cVar = this.f15550c;
                if (cVar == null) {
                    throw new IllegalStateException("remove() before next()");
                }
                try {
                    C4941d.this.m11929c(cVar.f15566b);
                } catch (IOException unused) {
                } finally {
                    this.f15550c = null;
                }
            }

            @Override // java.util.Iterator
            public final /* synthetic */ c next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                c cVar = this.f15549b;
                this.f15550c = cVar;
                this.f15549b = null;
                return cVar;
            }
        };
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.d$c */
    public final class c implements Closeable {

        /* JADX INFO: renamed from: b */
        private final String f15566b;

        /* JADX INFO: renamed from: c */
        private final long f15567c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC5057w[] f15568d;

        /* JADX INFO: renamed from: e */
        private final long[] f15569e;

        public c(String str, long j, InterfaceC5057w[] interfaceC5057wArr, long[] jArr) {
            this.f15566b = str;
            this.f15567c = j;
            this.f15568d = interfaceC5057wArr;
            this.f15569e = jArr;
        }

        /* JADX INFO: renamed from: b */
        private String m11952b() {
            return this.f15566b;
        }

        /* JADX INFO: renamed from: a */
        public final a m11953a() {
            return C4941d.this.m11921a(this.f15566b, this.f15567c);
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC5057w m11954a(int i) {
            return this.f15568d[i];
        }

        /* JADX INFO: renamed from: b */
        private long m11951b(int i) {
            return this.f15569e[i];
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            for (InterfaceC5057w interfaceC5057w : this.f15568d) {
                C4955c.m12084a(interfaceC5057w);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.d$a */
    public final class a {

        /* JADX INFO: renamed from: a */
        final b f15552a;

        /* JADX INFO: renamed from: b */
        final boolean[] f15553b;

        /* JADX INFO: renamed from: d */
        private boolean f15555d;

        public a(b bVar) {
            this.f15552a = bVar;
            this.f15553b = bVar.f15561e ? null : new boolean[C4941d.this.f15533j];
        }

        /* JADX INFO: renamed from: a */
        public final void m11943a() {
            if (this.f15552a.f15562f != this) {
                return;
            }
            int i = 0;
            while (true) {
                C4941d c4941d = C4941d.this;
                if (i < c4941d.f15533j) {
                    try {
                        c4941d.f15531h.mo12384d(this.f15552a.f15560d[i]);
                    } catch (IOException unused) {
                    }
                    i++;
                } else {
                    this.f15552a.f15562f = null;
                    return;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        private InterfaceC5057w m11940b(int i) {
            synchronized (C4941d.this) {
                if (this.f15555d) {
                    throw new IllegalStateException();
                }
                b bVar = this.f15552a;
                if (!bVar.f15561e || bVar.f15562f != this) {
                    return null;
                }
                try {
                    return C4941d.this.f15531h.mo12380a(bVar.f15559c[i]);
                } catch (FileNotFoundException unused) {
                    return null;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC5056v m11942a(int i) {
            synchronized (C4941d.this) {
                try {
                    if (this.f15555d) {
                        throw new IllegalStateException();
                    }
                    b bVar = this.f15552a;
                    if (bVar.f15562f != this) {
                        return C5048n.m13229a();
                    }
                    if (!bVar.f15561e) {
                        this.f15553b[i] = true;
                    }
                    try {
                        return new C4942e(C4941d.this.f15531h.mo12382b(bVar.f15560d[i])) { // from class: com.anythink.core.common.n.b.a.a.d.a.1
                            @Override // com.anythink.core.common.p164n.p166b.p167a.p168a.C4942e
                            /* JADX INFO: renamed from: b */
                            public final void mo11938b() {
                                synchronized (C4941d.this) {
                                    a.this.m11943a();
                                }
                            }
                        };
                    } catch (FileNotFoundException unused) {
                        return C5048n.m13229a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m11944b() {
            synchronized (C4941d.this) {
                try {
                    if (this.f15555d) {
                        throw new IllegalStateException();
                    }
                    if (this.f15552a.f15562f == this) {
                        C4941d.this.m11924a(this, true);
                    }
                    this.f15555d = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m11945c() {
            synchronized (C4941d.this) {
                try {
                    if (this.f15555d) {
                        throw new IllegalStateException();
                    }
                    if (this.f15552a.f15562f == this) {
                        C4941d.this.m11924a(this, false);
                    }
                    this.f15555d = true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        private void m11941d() {
            synchronized (C4941d.this) {
                if (!this.f15555d && this.f15552a.f15562f == this) {
                    try {
                        C4941d.this.m11924a(this, false);
                    } catch (IOException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.a.d$b */
    public final class b {

        /* JADX INFO: renamed from: a */
        final String f15557a;

        /* JADX INFO: renamed from: b */
        final long[] f15558b;

        /* JADX INFO: renamed from: c */
        final File[] f15559c;

        /* JADX INFO: renamed from: d */
        final File[] f15560d;

        /* JADX INFO: renamed from: e */
        boolean f15561e;

        /* JADX INFO: renamed from: f */
        a f15562f;

        /* JADX INFO: renamed from: g */
        long f15563g;

        public b(String str) {
            this.f15557a = str;
            int i = C4941d.this.f15533j;
            this.f15558b = new long[i];
            this.f15559c = new File[i];
            this.f15560d = new File[i];
            StringBuilder sb = new StringBuilder(str);
            sb.append('.');
            int length = sb.length();
            for (int i2 = 0; i2 < C4941d.this.f15533j; i2++) {
                sb.append(i2);
                this.f15559c[i2] = new File(C4941d.this.f15532i, sb.toString());
                sb.append(".tmp");
                this.f15560d[i2] = new File(C4941d.this.f15532i, sb.toString());
                sb.setLength(length);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m11949a(String[] strArr) throws IOException {
            if (strArr.length != C4941d.this.f15533j) {
                throw m11946b(strArr);
            }
            for (int i = 0; i < strArr.length; i++) {
                try {
                    this.f15558b[i] = Long.parseLong(strArr[i]);
                } catch (NumberFormatException unused) {
                    throw m11946b(strArr);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m11948a(InterfaceC5038d interfaceC5038d) {
            for (long j : this.f15558b) {
                interfaceC5038d.mo13125l(32).mo13132o(j);
            }
        }

        /* JADX INFO: renamed from: b */
        private static IOException m11946b(String[] strArr) throws IOException {
            throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
        }

        /* JADX INFO: renamed from: a */
        public final c m11947a() {
            InterfaceC5057w interfaceC5057w;
            if (!Thread.holdsLock(C4941d.this)) {
                throw new AssertionError();
            }
            InterfaceC5057w[] interfaceC5057wArr = new InterfaceC5057w[C4941d.this.f15533j];
            long[] jArr = (long[]) this.f15558b.clone();
            int i = 0;
            int i2 = 0;
            while (true) {
                try {
                    C4941d c4941d = C4941d.this;
                    if (i2 < c4941d.f15533j) {
                        interfaceC5057wArr[i2] = c4941d.f15531h.mo12380a(this.f15559c[i2]);
                        i2++;
                    } else {
                        return c4941d.new c(this.f15557a, this.f15563g, interfaceC5057wArr, jArr);
                    }
                } catch (FileNotFoundException unused) {
                    while (true) {
                        C4941d c4941d2 = C4941d.this;
                        if (i < c4941d2.f15533j && (interfaceC5057w = interfaceC5057wArr[i]) != null) {
                            C4955c.m12084a(interfaceC5057w);
                            i++;
                        } else {
                            try {
                                c4941d2.m11925a(this);
                                return null;
                            } catch (IOException unused2) {
                                return null;
                            }
                        }
                    }
                }
            }
        }
    }
}
