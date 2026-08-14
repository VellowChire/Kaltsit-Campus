package com.byazt.nmd;

import android.os.SystemClock;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.nmd.C9181y;
import com.byazt.p403ha.C8097dt;
import com.byazt.p403ha.C8099t;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8749w;
import com.byazt.p492kw.InterfaceC8734dt;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p612qq.AbstractRunnableC9647a;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p771xl.C10744i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.nmd.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 120})
public final class C9177mj implements Closeable {

    /* JADX INFO: renamed from: tn */
    public static final /* synthetic */ boolean f40738tn = true;

    /* JADX INFO: renamed from: vf */
    public static final ExecutorService f40739vf = new C8097dt(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), C9649t.m46155vf("OkHttp Http2Connection", true));

    /* JADX INFO: renamed from: a */
    public final boolean f40740a;

    /* JADX INFO: renamed from: c */
    public final ExecutorService f40741c;

    /* JADX INFO: renamed from: cp */
    public int f40742cp;

    /* JADX INFO: renamed from: cz */
    public final t f40743cz;

    /* JADX INFO: renamed from: g */
    public final InterfaceC9174ju f40746g;

    /* JADX INFO: renamed from: h */
    public boolean f40747h;

    /* JADX INFO: renamed from: i */
    public final String f40748i;

    /* JADX INFO: renamed from: jq */
    public final Set<Integer> f40749jq;

    /* JADX INFO: renamed from: ju */
    public final C9172h f40750ju;

    /* JADX INFO: renamed from: lg */
    public final Socket f40752lg;

    /* JADX INFO: renamed from: mj */
    public int f40753mj;

    /* JADX INFO: renamed from: ot */
    public Map<Integer, C9175l> f40754ot;

    /* JADX INFO: renamed from: qa */
    public final C9170fo f40755qa;

    /* JADX INFO: renamed from: t */
    public final a f40756t;

    /* JADX INFO: renamed from: w */
    public int f40757w;

    /* JADX INFO: renamed from: y */
    public boolean f40758y;

    /* JADX INFO: renamed from: z */
    public long f40759z;

    /* JADX INFO: renamed from: dt */
    public final Map<Integer, C9171g> f40744dt = new LinkedHashMap();

    /* JADX INFO: renamed from: fo */
    public long f40745fo = 0;

    /* JADX INFO: renamed from: l */
    public C9172h f40751l = new C9172h();

    /* JADX INFO: renamed from: com.byazt.nmd.mj$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 1158})
    public static abstract class a {

        /* JADX INFO: renamed from: w */
        public static final a f40786w = new a() { // from class: com.byazt.nmd.mj.a.1
            @Override // com.byazt.nmd.C9177mj.a
            /* JADX INFO: renamed from: vf */
            public void mo29338vf(C9171g c9171g) throws IOException {
                c9171g.m43153vf(EnumC9168a.REFUSED_STREAM);
            }
        };

        /* JADX INFO: renamed from: vf */
        public abstract void mo29338vf(C9171g c9171g) throws IOException;

        /* JADX INFO: renamed from: vf */
        public void mo29339vf(C9177mj c9177mj) {
        }
    }

    /* JADX INFO: renamed from: dt */
    public boolean m43189dt(int i) {
        return i != 0 && (i & 1) == 0;
    }

    public C9177mj(vf vfVar) {
        C9172h c9172h = new C9172h();
        this.f40750ju = c9172h;
        this.f40747h = false;
        this.f40749jq = new LinkedHashSet();
        this.f40746g = vfVar.f40800w;
        boolean z = vfVar.f40797mj;
        this.f40740a = z;
        this.f40756t = vfVar.f40796i;
        int i = z ? 1 : 2;
        this.f40753mj = i;
        if (z) {
            this.f40753mj = i + 2;
        }
        this.f40742cp = z ? 1 : 2;
        if (z) {
            this.f40751l.m43169vf(7, 16777216);
        }
        String str = vfVar.f40794a;
        this.f40748i = str;
        this.f40741c = new C8097dt(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), C9649t.m46155vf(C9649t.m46150vf("OkHttp %s Push Observer", str), true));
        c9172h.m43169vf(7, 65535);
        c9172h.m43169vf(5, 16384);
        this.f40759z = c9172h.m43165dt();
        this.f40752lg = vfVar.f40799vf;
        this.f40755qa = new C9170fo(vfVar.f40795dt, z);
        this.f40743cz = new t(new C9181y(vfVar.f40798t, z));
    }

    /* JADX INFO: renamed from: vf */
    public synchronized C9171g m43194vf(int i) {
        return this.f40744dt.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public synchronized C9171g m43184a(int i) {
        C9171g c9171gRemove;
        c9171gRemove = this.f40744dt.remove(Integer.valueOf(i));
        notifyAll();
        return c9171gRemove;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized int m43193vf() {
        return this.f40750ju.m43168t(Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: vf */
    public C9171g m43195vf(List<C9178t> list, boolean z) throws IOException {
        return m43183a(0, list, z);
    }

    /* JADX INFO: renamed from: a */
    private C9171g m43183a(int i, List<C9178t> list, boolean z) throws IOException {
        int i2;
        C9171g c9171g;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.f40755qa) {
            try {
                synchronized (this) {
                    try {
                        if (this.f40758y) {
                            throw new C9179vf();
                        }
                        i2 = this.f40753mj;
                        this.f40753mj = i2 + 2;
                        c9171g = new C9171g(i2, this, z3, false, list);
                        z2 = !z || this.f40759z == 0 || c9171g.f40702a == 0;
                        if (c9171g.m43141a()) {
                            this.f40744dt.put(Integer.valueOf(i2), c9171g);
                        }
                    } finally {
                    }
                }
                if (i == 0) {
                    this.f40755qa.m43136vf(z3, i2, i, list);
                } else {
                    if (this.f40740a) {
                        throw new IllegalArgumentException("client streams shouldn't have associated stream IDs");
                    }
                    this.f40755qa.m43130vf(i, i2, list);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            this.f40755qa.m43124a();
        }
        return c9171g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.f40755qa.m43126t());
        r6 = r2;
        r8.f40759z -= r6;
     */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m43201vf(int i, boolean z, C8746t c8746t, long j) throws IOException {
        int iMin;
        long j2;
        if (j == 0) {
            this.f40755qa.m43137vf(z, i, c8746t, 0);
            return;
        }
        while (j > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            long j3 = this.f40759z;
                            if (j3 > 0) {
                                break;
                            } else {
                                if (!this.f40744dt.containsKey(Integer.valueOf(i))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            j -= j2;
            this.f40755qa.m43137vf(z && j == 0, i, c8746t, iMin);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43202vf(long j) {
        this.f40759z += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43198vf(final int i, final EnumC9168a enumC9168a) {
        try {
            f40739vf.execute(new AbstractRunnableC9647a("OkHttp %s stream %d", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.1
                @Override // com.byazt.p612qq.AbstractRunnableC9647a
                /* JADX INFO: renamed from: t */
                public void mo37576t() {
                    try {
                        C9177mj.this.m43186a(i, enumC9168a);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43186a(int i, EnumC9168a enumC9168a) throws IOException {
        this.f40755qa.m43132vf(i, enumC9168a);
    }

    /* JADX INFO: renamed from: vf */
    public void m43196vf(final int i, final long j) {
        try {
            f40739vf.execute(new AbstractRunnableC9647a("OkHttp Window Update %s stream %d", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.2
                @Override // com.byazt.p612qq.AbstractRunnableC9647a
                /* JADX INFO: renamed from: t */
                public void mo37576t() {
                    try {
                        C9177mj.this.f40755qa.m43131vf(i, j);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43206vf(final boolean z, final int i, final int i2, final C9175l c9175l) {
        try {
            f40739vf.execute(new AbstractRunnableC9647a("OkHttp %s ping %08x%08x", new Object[]{this.f40748i, Integer.valueOf(i), Integer.valueOf(i2)}) { // from class: com.byazt.nmd.mj.3
                @Override // com.byazt.p612qq.AbstractRunnableC9647a
                /* JADX INFO: renamed from: t */
                public void mo37576t() {
                    try {
                        C9177mj.this.m43187a(z, i, i2, c9175l);
                    } catch (IOException unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43187a(boolean z, int i, int i2, C9175l c9175l) throws IOException {
        synchronized (this.f40755qa) {
            if (c9175l != null) {
                try {
                    c9175l.m43182vf();
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f40755qa.m43135vf(z, i, i2);
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized C9175l m43190t(int i) {
        Map<Integer, C9175l> map = this.f40754ot;
        if (map == null) {
            return null;
        }
        return map.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    public void m43185a() throws IOException {
        this.f40755qa.m43124a();
    }

    /* JADX INFO: renamed from: vf */
    public void m43203vf(EnumC9168a enumC9168a) throws IOException {
        synchronized (this.f40755qa) {
            synchronized (this) {
                if (this.f40758y) {
                    return;
                }
                this.f40758y = true;
                this.f40755qa.m43133vf(this.f40757w, enumC9168a, C9649t.f43302vf);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        m43204vf(EnumC9168a.NO_ERROR, EnumC9168a.CANCEL);
    }

    /* JADX INFO: renamed from: vf */
    public void m43204vf(EnumC9168a enumC9168a, EnumC9168a enumC9168a2) throws IOException {
        C9171g[] c9171gArr;
        if (!f40738tn && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        C9175l[] c9175lArr = null;
        try {
            m43203vf(enumC9168a);
            e = null;
        } catch (IOException e) {
            e = e;
        }
        synchronized (this) {
            try {
                if (this.f40744dt.isEmpty()) {
                    c9171gArr = null;
                } else {
                    c9171gArr = (C9171g[]) this.f40744dt.values().toArray(new C9171g[this.f40744dt.size()]);
                    this.f40744dt.clear();
                }
                Map<Integer, C9175l> map = this.f40754ot;
                if (map != null) {
                    C9175l[] c9175lArr2 = (C9175l[]) map.values().toArray(new C9175l[this.f40754ot.size()]);
                    this.f40754ot = null;
                    c9175lArr = c9175lArr2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (c9171gArr != null) {
            for (C9171g c9171g : c9171gArr) {
                try {
                    c9171g.m43153vf(enumC9168a2);
                } catch (IOException e2) {
                    if (e != null) {
                        e = e2;
                    }
                }
            }
        }
        if (c9175lArr != null) {
            for (C9175l c9175l : c9175lArr) {
                c9175l.m43181t();
            }
        }
        try {
            this.f40755qa.close();
        } catch (IOException e3) {
            if (e == null) {
                e = e3;
            }
        }
        try {
            this.f40752lg.close();
        } catch (IOException e4) {
            e = e4;
        }
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: renamed from: t */
    public void m43191t() throws IOException {
        m43205vf(true);
    }

    /* JADX INFO: renamed from: vf */
    public void m43205vf(boolean z) throws IOException {
        if (z) {
            this.f40755qa.m43127vf();
            this.f40755qa.m43125a(this.f40751l);
            if (this.f40751l.m43165dt() != 65535) {
                this.f40755qa.m43131vf(0, r5 - 65535);
            }
        }
        C8099t c8099t = new C8099t(this.f40743cz, "Http2Connection");
        c8099t.setName("csj_http2_connection" + SystemClock.uptimeMillis());
        c8099t.start();
    }

    /* JADX INFO: renamed from: dt */
    public synchronized boolean m43188dt() {
        return this.f40758y;
    }

    /* JADX INFO: renamed from: com.byazt.nmd.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f40794a;

        /* JADX INFO: renamed from: dt */
        public InterfaceC8734dt f40795dt;

        /* JADX INFO: renamed from: mj */
        public boolean f40797mj;

        /* JADX INFO: renamed from: t */
        public InterfaceC8738i f40798t;

        /* JADX INFO: renamed from: vf */
        public Socket f40799vf;

        /* JADX INFO: renamed from: i */
        public a f40796i = a.f40786w;

        /* JADX INFO: renamed from: w */
        public InterfaceC9174ju f40800w = InterfaceC9174ju.f40733vf;

        public vf(boolean z) {
            this.f40797mj = z;
        }

        /* JADX INFO: renamed from: vf */
        public vf m43217vf(Socket socket, String str, InterfaceC8738i interfaceC8738i, InterfaceC8734dt interfaceC8734dt) {
            this.f40799vf = socket;
            this.f40794a = str;
            this.f40798t = interfaceC8738i;
            this.f40795dt = interfaceC8734dt;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m43216vf(a aVar) {
            this.f40796i = aVar;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C9177mj m43218vf() {
            return new C9177mj(this);
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.mj$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, SecExceptionCode.SEC_ERROR_SECURITYBODY_ENCRYPTION_ERROR})
    public class t extends AbstractRunnableC9647a implements C9181y.a {

        /* JADX INFO: renamed from: vf */
        public final C9181y f40788vf;

        public t(C9181y c9181y) {
            super("OkHttp %s", C9177mj.this.f40748i);
            this.f40788vf = c9181y;
        }

        @Override // com.byazt.p612qq.AbstractRunnableC9647a
        /* JADX INFO: renamed from: t */
        public void mo37576t() throws Throwable {
            EnumC9168a enumC9168a;
            C9177mj c9177mj;
            EnumC9168a enumC9168a2 = EnumC9168a.INTERNAL_ERROR;
            try {
            } catch (Throwable th) {
                th = th;
            }
            try {
                try {
                    this.f40788vf.m43235vf(this);
                    while (this.f40788vf.m43236vf(false, (C9181y.a) this)) {
                    }
                    try {
                        C9177mj.this.m43204vf(EnumC9168a.NO_ERROR, EnumC9168a.CANCEL);
                    } catch (IOException unused) {
                        enumC9168a = EnumC9168a.PROTOCOL_ERROR;
                        c9177mj = C9177mj.this;
                        c9177mj.m43204vf(enumC9168a, enumC9168a);
                    } catch (NullPointerException unused2) {
                        enumC9168a = EnumC9168a.PROTOCOL_ERROR;
                        c9177mj = C9177mj.this;
                        c9177mj.m43204vf(enumC9168a, enumC9168a);
                    }
                } catch (Exception unused3) {
                }
            } catch (IOException unused4) {
            } catch (NullPointerException unused5) {
            } catch (Throwable th2) {
                th = th2;
                try {
                    C9177mj.this.m43204vf(enumC9168a2, enumC9168a2);
                } catch (Exception unused6) {
                }
                C9649t.m46157vf(this.f40788vf);
                throw th;
            }
            C9649t.m46157vf(this.f40788vf);
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43214vf(boolean z, int i, InterfaceC8738i interfaceC8738i, int i2) throws IOException {
            if (C9177mj.this.m43189dt(i)) {
                C9177mj.this.m43197vf(i, interfaceC8738i, i2, z);
                return;
            }
            C9171g c9171gM43194vf = C9177mj.this.m43194vf(i);
            if (c9171gM43194vf == null) {
                C9177mj.this.m43198vf(i, EnumC9168a.PROTOCOL_ERROR);
                interfaceC8738i.mo40570y(i2);
            } else {
                c9171gM43194vf.m43152vf(interfaceC8738i, i2);
                if (z) {
                    c9171gM43194vf.m43144g();
                }
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43213vf(boolean z, int i, int i2, List<C9178t> list) {
            if (C9177mj.this.m43189dt(i)) {
                C9177mj.this.m43200vf(i, list, z);
                return;
            }
            synchronized (C9177mj.this) {
                try {
                    C9171g c9171gM43194vf = C9177mj.this.m43194vf(i);
                    if (c9171gM43194vf == null) {
                        C9177mj c9177mj = C9177mj.this;
                        if (c9177mj.f40758y) {
                            return;
                        }
                        if (i <= c9177mj.f40757w) {
                            return;
                        }
                        if (i % 2 == c9177mj.f40753mj % 2) {
                            return;
                        }
                        final C9171g c9171g = new C9171g(i, C9177mj.this, false, z, list);
                        C9177mj c9177mj2 = C9177mj.this;
                        c9177mj2.f40757w = i;
                        c9177mj2.f40744dt.put(Integer.valueOf(i), c9171g);
                        try {
                            C9177mj.f40739vf.execute(new AbstractRunnableC9647a("OkHttp %s stream %d", new Object[]{C9177mj.this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.t.1
                                @Override // com.byazt.p612qq.AbstractRunnableC9647a
                                /* JADX INFO: renamed from: t */
                                public void mo37576t() {
                                    try {
                                        C9177mj.this.f40756t.mo29338vf(c9171g);
                                    } catch (IOException e) {
                                        C10744i.m52748a().mo52758vf(4, "Http2Connection.Listener failure for " + C9177mj.this.f40748i, e);
                                        try {
                                            c9171g.m43153vf(EnumC9168a.PROTOCOL_ERROR);
                                        } catch (IOException unused) {
                                        }
                                    }
                                }
                            });
                        } catch (Throwable unused) {
                        }
                        return;
                    }
                    c9171gM43194vf.m43154vf(list);
                    if (z) {
                        c9171gM43194vf.m43144g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43210vf(int i, EnumC9168a enumC9168a) {
            if (C9177mj.this.m43189dt(i)) {
                C9177mj.this.m43192t(i, enumC9168a);
                return;
            }
            C9171g c9171gM43184a = C9177mj.this.m43184a(i);
            if (c9171gM43184a != null) {
                c9171gM43184a.m43148t(enumC9168a);
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43215vf(boolean z, C9172h c9172h) {
            C9171g[] c9171gArr;
            long j;
            int i;
            synchronized (C9177mj.this) {
                try {
                    int iM43165dt = C9177mj.this.f40750ju.m43165dt();
                    if (z) {
                        C9177mj.this.f40750ju.m43170vf();
                    }
                    C9177mj.this.f40750ju.m43171vf(c9172h);
                    m43207vf(c9172h);
                    int iM43165dt2 = C9177mj.this.f40750ju.m43165dt();
                    c9171gArr = null;
                    if (iM43165dt2 == -1 || iM43165dt2 == iM43165dt) {
                        j = 0;
                    } else {
                        j = iM43165dt2 - iM43165dt;
                        C9177mj c9177mj = C9177mj.this;
                        if (!c9177mj.f40747h) {
                            c9177mj.m43202vf(j);
                            C9177mj.this.f40747h = true;
                        }
                        if (!C9177mj.this.f40744dt.isEmpty()) {
                            c9171gArr = (C9171g[]) C9177mj.this.f40744dt.values().toArray(new C9171g[C9177mj.this.f40744dt.size()]);
                        }
                    }
                    try {
                        C9177mj.f40739vf.execute(new AbstractRunnableC9647a("OkHttp %s settings", C9177mj.this.f40748i) { // from class: com.byazt.nmd.mj.t.2
                            @Override // com.byazt.p612qq.AbstractRunnableC9647a
                            /* JADX INFO: renamed from: t */
                            public void mo37576t() {
                                C9177mj c9177mj2 = C9177mj.this;
                                c9177mj2.f40756t.mo29339vf(c9177mj2);
                            }
                        });
                    } catch (Throwable unused) {
                    }
                } finally {
                }
            }
            if (c9171gArr == null || j == 0) {
                return;
            }
            for (C9171g c9171g : c9171gArr) {
                synchronized (c9171g) {
                    c9171g.m43151vf(j);
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m43207vf(final C9172h c9172h) {
            try {
                C9177mj.f40739vf.execute(new AbstractRunnableC9647a("OkHttp %s ACK Settings", new Object[]{C9177mj.this.f40748i}) { // from class: com.byazt.nmd.mj.t.3
                    @Override // com.byazt.p612qq.AbstractRunnableC9647a
                    /* JADX INFO: renamed from: t */
                    public void mo37576t() {
                        try {
                            C9177mj.this.f40755qa.m43134vf(c9172h);
                        } catch (IOException unused) {
                        }
                    }
                });
            } catch (Throwable unused) {
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43212vf(boolean z, int i, int i2) {
            if (z) {
                C9175l c9175lM43190t = C9177mj.this.m43190t(i);
                if (c9175lM43190t != null) {
                    c9175lM43190t.m43180a();
                    return;
                }
                return;
            }
            C9177mj.this.m43206vf(true, i, i2, (C9175l) null);
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43211vf(int i, EnumC9168a enumC9168a, C8749w c8749w) {
            C9171g[] c9171gArr;
            synchronized (C9177mj.this) {
                c9171gArr = (C9171g[]) C9177mj.this.f40744dt.values().toArray(new C9171g[C9177mj.this.f40744dt.size()]);
                C9177mj.this.f40758y = true;
            }
            for (C9171g c9171g : c9171gArr) {
                if (c9171g.m43150vf() > i && c9171g.m43149t()) {
                    c9171g.m43148t(EnumC9168a.REFUSED_STREAM);
                    C9177mj.this.m43184a(c9171g.m43150vf());
                }
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43209vf(int i, long j) {
            if (i == 0) {
                synchronized (C9177mj.this) {
                    C9177mj c9177mj = C9177mj.this;
                    c9177mj.f40759z += j;
                    c9177mj.notifyAll();
                }
                return;
            }
            C9171g c9171gM43194vf = C9177mj.this.m43194vf(i);
            if (c9171gM43194vf != null) {
                synchronized (c9171gM43194vf) {
                    c9171gM43194vf.m43151vf(j);
                }
            }
        }

        @Override // com.byazt.nmd.C9181y.a
        /* JADX INFO: renamed from: vf */
        public void mo43208vf(int i, int i2, List<C9178t> list) {
            C9177mj.this.m43199vf(i2, list);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43199vf(final int i, final List<C9178t> list) {
        synchronized (this) {
            try {
                if (this.f40749jq.contains(Integer.valueOf(i))) {
                    m43198vf(i, EnumC9168a.PROTOCOL_ERROR);
                } else {
                    this.f40749jq.add(Integer.valueOf(i));
                    this.f40741c.execute(new AbstractRunnableC9647a("OkHttp %s Push Request[%s]", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.4
                        @Override // com.byazt.p612qq.AbstractRunnableC9647a
                        /* JADX INFO: renamed from: t */
                        public void mo37576t() {
                            if (C9177mj.this.f40746g.mo43178vf(i, list)) {
                                try {
                                    C9177mj.this.f40755qa.m43132vf(i, EnumC9168a.CANCEL);
                                    synchronized (C9177mj.this) {
                                        C9177mj.this.f40749jq.remove(Integer.valueOf(i));
                                    }
                                } catch (IOException unused) {
                                }
                            }
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43200vf(final int i, final List<C9178t> list, final boolean z) {
        this.f40741c.execute(new AbstractRunnableC9647a("OkHttp %s Push Headers[%s]", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.5
            @Override // com.byazt.p612qq.AbstractRunnableC9647a
            /* JADX INFO: renamed from: t */
            public void mo37576t() {
                boolean zMo43179vf = C9177mj.this.f40746g.mo43179vf(i, list, z);
                if (zMo43179vf) {
                    try {
                        C9177mj.this.f40755qa.m43132vf(i, EnumC9168a.CANCEL);
                    } catch (IOException unused) {
                        return;
                    }
                }
                if (!zMo43179vf && !z) {
                    return;
                }
                synchronized (C9177mj.this) {
                    C9177mj.this.f40749jq.remove(Integer.valueOf(i));
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m43197vf(final int i, InterfaceC8738i interfaceC8738i, final int i2, final boolean z) throws IOException {
        final C8746t c8746t = new C8746t();
        long j = i2;
        interfaceC8738i.mo40564vf(j);
        interfaceC8738i.mo35050vf(c8746t, j);
        if (c8746t.m40604a() != j) {
            throw new IOException(c8746t.m40604a() + " != " + i2);
        }
        this.f40741c.execute(new AbstractRunnableC9647a("OkHttp %s Push Data[%s]", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.6
            @Override // com.byazt.p612qq.AbstractRunnableC9647a
            /* JADX INFO: renamed from: t */
            public void mo37576t() {
                try {
                    boolean zMo43177vf = C9177mj.this.f40746g.mo43177vf(i, c8746t, i2, z);
                    if (zMo43177vf) {
                        C9177mj.this.f40755qa.m43132vf(i, EnumC9168a.CANCEL);
                    }
                    if (!zMo43177vf && !z) {
                        return;
                    }
                    synchronized (C9177mj.this) {
                        C9177mj.this.f40749jq.remove(Integer.valueOf(i));
                    }
                } catch (IOException unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m43192t(final int i, final EnumC9168a enumC9168a) {
        this.f40741c.execute(new AbstractRunnableC9647a("OkHttp %s Push Reset[%s]", new Object[]{this.f40748i, Integer.valueOf(i)}) { // from class: com.byazt.nmd.mj.7
            @Override // com.byazt.p612qq.AbstractRunnableC9647a
            /* JADX INFO: renamed from: t */
            public void mo37576t() {
                synchronized (C9177mj.this) {
                    C9177mj.this.f40749jq.remove(Integer.valueOf(i));
                }
            }
        });
    }
}
