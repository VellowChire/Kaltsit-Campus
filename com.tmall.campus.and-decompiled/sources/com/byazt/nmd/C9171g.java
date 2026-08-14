package com.byazt.nmd;

import com.byazt.p492kw.C8732c;
import com.byazt.p492kw.C8746t;
import com.byazt.p492kw.C8748vf;
import com.byazt.p492kw.InterfaceC8738i;
import com.byazt.p492kw.InterfaceC8739jq;
import com.byazt.p492kw.InterfaceC8747tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nmd.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public final class C9171g {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ boolean f40701g = true;

    /* JADX INFO: renamed from: a */
    public long f40702a;

    /* JADX INFO: renamed from: dt */
    public final C9177mj f40703dt;

    /* JADX INFO: renamed from: fo */
    public final List<C9178t> f40704fo;

    /* JADX INFO: renamed from: i */
    public final vf f40705i;

    /* JADX INFO: renamed from: ju */
    public final a f40706ju;

    /* JADX INFO: renamed from: l */
    public boolean f40707l;

    /* JADX INFO: renamed from: t */
    public final int f40709t;

    /* JADX INFO: renamed from: z */
    public List<C9178t> f40713z;

    /* JADX INFO: renamed from: vf */
    public long f40710vf = 0;

    /* JADX INFO: renamed from: w */
    public final t f40711w = new t();

    /* JADX INFO: renamed from: mj */
    public final t f40708mj = new t();

    /* JADX INFO: renamed from: y */
    public EnumC9168a f40712y = null;

    public C9171g(int i, C9177mj c9177mj, boolean z, boolean z2, List<C9178t> list) {
        if (c9177mj == null) {
            throw new NullPointerException("connection == null");
        }
        if (list == null) {
            throw new NullPointerException("requestHeaders == null");
        }
        this.f40709t = i;
        this.f40703dt = c9177mj;
        this.f40702a = c9177mj.f40750ju.m43165dt();
        a aVar = new a(c9177mj.f40751l.m43165dt());
        this.f40706ju = aVar;
        vf vfVar = new vf();
        this.f40705i = vfVar;
        aVar.f40715a = z2;
        vfVar.f40723a = z;
        this.f40704fo = list;
    }

    /* JADX INFO: renamed from: vf */
    public int m43150vf() {
        return this.f40709t;
    }

    /* JADX INFO: renamed from: a */
    public synchronized boolean m43141a() {
        try {
            if (this.f40712y != null) {
                return false;
            }
            a aVar = this.f40706ju;
            if (aVar.f40715a || aVar.f40719vf) {
                vf vfVar = this.f40705i;
                if (vfVar.f40723a || vfVar.f40726vf) {
                    if (this.f40707l) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    public boolean m43149t() {
        return this.f40703dt.f40740a == ((this.f40709t & 1) == 1);
    }

    /* JADX INFO: renamed from: dt */
    public synchronized List<C9178t> m43142dt() throws IOException {
        List<C9178t> list;
        if (!m43149t()) {
            throw new IllegalStateException("servers cannot read response headers");
        }
        this.f40711w.m40642vf();
        while (this.f40713z == null && this.f40712y == null) {
            try {
                m43146l();
            } catch (Throwable th) {
                this.f40711w.m43161y();
                throw th;
            }
        }
        this.f40711w.m43161y();
        list = this.f40713z;
        if (list != null) {
            this.f40713z = null;
        } else {
            throw new C9176lg(this.f40712y);
        }
        return list;
    }

    /* JADX INFO: renamed from: i */
    public C8732c m43145i() {
        return this.f40711w;
    }

    /* JADX INFO: renamed from: w */
    public C8732c m43155w() {
        return this.f40708mj;
    }

    /* JADX INFO: renamed from: mj */
    public InterfaceC8747tn m43147mj() {
        return this.f40706ju;
    }

    /* JADX INFO: renamed from: y */
    public InterfaceC8739jq m43156y() {
        synchronized (this) {
            try {
                if (!this.f40707l && !m43149t()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f40705i;
    }

    /* JADX INFO: renamed from: vf */
    public void m43153vf(EnumC9168a enumC9168a) throws IOException {
        if (m43139dt(enumC9168a)) {
            this.f40703dt.m43186a(this.f40709t, enumC9168a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m43140a(EnumC9168a enumC9168a) {
        if (m43139dt(enumC9168a)) {
            this.f40703dt.m43198vf(this.f40709t, enumC9168a);
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m43139dt(EnumC9168a enumC9168a) {
        if (!f40701g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                if (this.f40712y != null) {
                    return false;
                }
                if (this.f40706ju.f40715a && this.f40705i.f40723a) {
                    return false;
                }
                this.f40712y = enumC9168a;
                notifyAll();
                this.f40703dt.m43184a(this.f40709t);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43154vf(List<C9178t> list) {
        boolean zM43141a;
        if (!f40701g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            zM43141a = true;
            try {
                this.f40707l = true;
                if (this.f40713z == null) {
                    this.f40713z = list;
                    zM43141a = m43141a();
                    notifyAll();
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(this.f40713z);
                    arrayList.add(null);
                    arrayList.addAll(list);
                    this.f40713z = arrayList;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zM43141a) {
            return;
        }
        this.f40703dt.m43184a(this.f40709t);
    }

    /* JADX INFO: renamed from: vf */
    public void m43152vf(InterfaceC8738i interfaceC8738i, int i) throws IOException {
        if (!f40701g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        this.f40706ju.m43160vf(interfaceC8738i, i);
    }

    /* JADX INFO: renamed from: g */
    public void m43144g() {
        boolean zM43141a;
        if (!f40701g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.f40706ju.f40715a = true;
            zM43141a = m43141a();
            notifyAll();
        }
        if (zM43141a) {
            return;
        }
        this.f40703dt.m43184a(this.f40709t);
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m43148t(EnumC9168a enumC9168a) {
        if (this.f40712y == null) {
            this.f40712y = enumC9168a;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.g$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 985})
    public final class a implements InterfaceC8747tn {

        /* JADX INFO: renamed from: t */
        public static final /* synthetic */ boolean f40714t = true;

        /* JADX INFO: renamed from: a */
        public boolean f40715a;

        /* JADX INFO: renamed from: mj */
        public final long f40718mj;

        /* JADX INFO: renamed from: vf */
        public boolean f40719vf;

        /* JADX INFO: renamed from: i */
        public final C8746t f40717i = new C8746t();

        /* JADX INFO: renamed from: w */
        public final C8746t f40720w = new C8746t();

        public a(long j) {
            this.f40718mj = j;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public long mo35050vf(C8746t c8746t, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            synchronized (C9171g.this) {
                try {
                    m43158a();
                    m43159t();
                    if (this.f40720w.m40604a() == 0) {
                        return -1L;
                    }
                    C8746t c8746t2 = this.f40720w;
                    long jMo35050vf = c8746t2.mo35050vf(c8746t, Math.min(j, c8746t2.m40604a()));
                    C9171g c9171g = C9171g.this;
                    long j2 = c9171g.f40710vf + jMo35050vf;
                    c9171g.f40710vf = j2;
                    if (j2 >= c9171g.f40703dt.f40751l.m43165dt() / 2) {
                        C9171g c9171g2 = C9171g.this;
                        c9171g2.f40703dt.m43196vf(c9171g2.f40709t, c9171g2.f40710vf);
                        C9171g.this.f40710vf = 0L;
                    }
                    synchronized (C9171g.this.f40703dt) {
                        try {
                            C9177mj c9177mj = C9171g.this.f40703dt;
                            long j3 = c9177mj.f40745fo + jMo35050vf;
                            c9177mj.f40745fo = j3;
                            if (j3 >= c9177mj.f40751l.m43165dt() / 2) {
                                C9177mj c9177mj2 = C9171g.this.f40703dt;
                                c9177mj2.m43196vf(0, c9177mj2.f40745fo);
                                C9171g.this.f40703dt.f40745fo = 0L;
                            }
                        } finally {
                        }
                    }
                    return jMo35050vf;
                } finally {
                }
            }
        }

        /* JADX INFO: renamed from: a */
        private void m43158a() throws IOException {
            C9171g.this.f40711w.m40642vf();
            while (this.f40720w.m40604a() == 0 && !this.f40715a && !this.f40719vf) {
                try {
                    C9171g c9171g = C9171g.this;
                    if (c9171g.f40712y != null) {
                        break;
                    } else {
                        c9171g.m43146l();
                    }
                } finally {
                    C9171g.this.f40711w.m43161y();
                }
            }
        }

        /* JADX INFO: renamed from: vf */
        public void m43160vf(InterfaceC8738i interfaceC8738i, long j) throws IOException {
            boolean z;
            boolean z2;
            if (!f40714t && Thread.holdsLock(C9171g.this)) {
                throw new AssertionError();
            }
            while (j > 0) {
                synchronized (C9171g.this) {
                    z = this.f40715a;
                    z2 = this.f40720w.m40604a() + j > this.f40718mj;
                }
                if (z2) {
                    interfaceC8738i.mo40570y(j);
                    C9171g.this.m43140a(EnumC9168a.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z) {
                    interfaceC8738i.mo40570y(j);
                    return;
                }
                long jMo35050vf = interfaceC8738i.mo35050vf(this.f40717i, j);
                if (jMo35050vf == -1) {
                    throw new EOFException();
                }
                j -= jMo35050vf;
                synchronized (C9171g.this) {
                    try {
                        boolean z3 = this.f40720w.m40604a() == 0;
                        this.f40720w.m40623vf(this.f40717i);
                        if (z3) {
                            C9171g.this.notifyAll();
                        }
                    } finally {
                    }
                }
            }
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn
        /* JADX INFO: renamed from: vf */
        public C8732c mo35051vf() {
            return C9171g.this.f40711w;
        }

        @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            synchronized (C9171g.this) {
                this.f40719vf = true;
                this.f40720w.m40616jq();
                C9171g.this.notifyAll();
            }
            C9171g.this.m43143fo();
        }

        /* JADX INFO: renamed from: t */
        private void m43159t() throws IOException {
            if (this.f40719vf) {
                throw new IOException("stream closed");
            }
            if (C9171g.this.f40712y != null) {
                throw new C9176lg(C9171g.this.f40712y);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    /* JADX INFO: renamed from: fo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void m43143fo() throws IOException {
        boolean z;
        boolean zM43141a;
        if (!f40701g && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            try {
                a aVar = this.f40706ju;
                if (aVar.f40715a || !aVar.f40719vf) {
                    z = false;
                } else {
                    vf vfVar = this.f40705i;
                    if (vfVar.f40723a || vfVar.f40726vf) {
                        z = true;
                    }
                }
                zM43141a = m43141a();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            m43153vf(EnumC9168a.CANCEL);
        } else {
            if (zM43141a) {
                return;
            }
            this.f40703dt.m43184a(this.f40709t);
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 147})
    public final class vf implements InterfaceC8739jq {

        /* JADX INFO: renamed from: t */
        public static final /* synthetic */ boolean f40722t = true;

        /* JADX INFO: renamed from: a */
        public boolean f40723a;

        /* JADX INFO: renamed from: i */
        public final C8746t f40725i = new C8746t();

        /* JADX INFO: renamed from: vf */
        public boolean f40726vf;

        public vf() {
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: a_ */
        public void mo26979a_(C8746t c8746t, long j) throws IOException {
            if (!f40722t && Thread.holdsLock(C9171g.this)) {
                throw new AssertionError();
            }
            this.f40725i.mo26979a_(c8746t, j);
            while (this.f40725i.m40604a() >= 16384) {
                m43162vf(false);
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m43162vf(boolean z) throws IOException {
            C9171g c9171g;
            long jMin;
            C9171g c9171g2;
            synchronized (C9171g.this) {
                C9171g.this.f40708mj.m40642vf();
                while (true) {
                    try {
                        c9171g = C9171g.this;
                        if (c9171g.f40702a > 0 || this.f40723a || this.f40726vf || c9171g.f40712y != null) {
                            break;
                        } else {
                            c9171g.m43146l();
                        }
                    } finally {
                        C9171g.this.f40708mj.m43161y();
                    }
                }
                c9171g.f40708mj.m43161y();
                C9171g.this.m43157z();
                jMin = Math.min(C9171g.this.f40702a, this.f40725i.m40604a());
                c9171g2 = C9171g.this;
                c9171g2.f40702a -= jMin;
            }
            c9171g2.f40708mj.m40642vf();
            try {
                C9171g c9171g3 = C9171g.this;
                c9171g3.f40703dt.m43201vf(c9171g3.f40709t, z && jMin == this.f40725i.m40604a(), this.f40725i, jMin);
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
        public void flush() throws IOException {
            if (!f40722t && Thread.holdsLock(C9171g.this)) {
                throw new AssertionError();
            }
            synchronized (C9171g.this) {
                C9171g.this.m43157z();
            }
            while (this.f40725i.m40604a() > 0) {
                m43162vf(false);
                C9171g.this.f40703dt.m43185a();
            }
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq
        /* JADX INFO: renamed from: vf */
        public C8732c mo40572vf() {
            return C9171g.this.f40708mj;
        }

        @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!f40722t && Thread.holdsLock(C9171g.this)) {
                throw new AssertionError();
            }
            synchronized (C9171g.this) {
                try {
                    if (this.f40726vf) {
                        return;
                    }
                    if (!C9171g.this.f40705i.f40723a) {
                        if (this.f40725i.m40604a() > 0) {
                            while (this.f40725i.m40604a() > 0) {
                                m43162vf(true);
                            }
                        } else {
                            C9171g c9171g = C9171g.this;
                            c9171g.f40703dt.m43201vf(c9171g.f40709t, true, (C8746t) null, 0L);
                        }
                    }
                    synchronized (C9171g.this) {
                        this.f40726vf = true;
                    }
                    C9171g.this.f40703dt.m43185a();
                    C9171g.this.m43143fo();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m43151vf(long j) {
        this.f40702a += j;
        if (j > 0) {
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: z */
    public void m43157z() throws IOException {
        vf vfVar = this.f40705i;
        if (vfVar.f40726vf) {
            throw new IOException("stream closed");
        }
        if (vfVar.f40723a) {
            throw new IOException("stream finished");
        }
        if (this.f40712y != null) {
            throw new C9176lg(this.f40712y);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m43146l() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* JADX INFO: renamed from: com.byazt.nmd.g$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 981})
    public class t extends C8748vf {
        public t() {
        }

        @Override // com.byazt.p492kw.C8748vf
        /* JADX INFO: renamed from: m_ */
        public void mo40588m_() {
            C9171g.this.m43140a(EnumC9168a.CANCEL);
        }

        @Override // com.byazt.p492kw.C8748vf
        /* JADX INFO: renamed from: a */
        public IOException mo40587a(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        /* JADX INFO: renamed from: y */
        public void m43161y() throws IOException {
            if (m40638a()) {
                throw mo40587a((IOException) null);
            }
        }
    }
}
