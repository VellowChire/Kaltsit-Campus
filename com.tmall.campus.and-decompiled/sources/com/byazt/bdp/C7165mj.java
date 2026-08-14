package com.byazt.bdp;

import com.byazt.bdp.C7168w;
import com.byazt.nmd.C9176lg;
import com.byazt.nmd.C9179vf;
import com.byazt.nmd.EnumC9168a;
import com.byazt.p262an.InterfaceC7026t;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.C8241fo;
import com.byazt.p430ib.C8252n;
import com.byazt.p430ib.C8254p;
import com.byazt.p430ib.C8261vf;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p612qq.AbstractC9650vf;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.bdp.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1030, 120})
public final class C7165mj {

    /* JADX INFO: renamed from: dt */
    public static final /* synthetic */ boolean f29870dt = true;

    /* JADX INFO: renamed from: a */
    public final InterfaceC8245i f29871a;

    /* JADX INFO: renamed from: fo */
    public int f29872fo;

    /* JADX INFO: renamed from: g */
    public final C7168w f29873g;

    /* JADX INFO: renamed from: h */
    public boolean f29874h;

    /* JADX INFO: renamed from: i */
    public C7168w.vf f29875i;

    /* JADX INFO: renamed from: ju */
    public boolean f29876ju;

    /* JADX INFO: renamed from: l */
    public boolean f29877l;

    /* JADX INFO: renamed from: lg */
    public InterfaceC7026t f29878lg;

    /* JADX INFO: renamed from: mj */
    public final C8241fo f29879mj;

    /* JADX INFO: renamed from: t */
    public final AbstractC8256qa f29880t;

    /* JADX INFO: renamed from: vf */
    public final C8261vf f29881vf;

    /* JADX INFO: renamed from: w */
    public C8252n f29882w;

    /* JADX INFO: renamed from: y */
    public final Object f29883y;

    /* JADX INFO: renamed from: z */
    public C7166t f29884z;

    public C7165mj(C8241fo c8241fo, C8261vf c8261vf, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa, Object obj) throws IOException {
        this.f29879mj = c8241fo;
        this.f29881vf = c8261vf;
        this.f29871a = interfaceC8245i;
        this.f29880t = abstractC8256qa;
        this.f29873g = new C7168w(c8261vf, m29313y(), interfaceC8245i, abstractC8256qa);
        this.f29883y = obj;
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC7026t m29319vf(C8254p c8254p, InterfaceC8236c.vf vfVar, boolean z) {
        try {
            InterfaceC7026t interfaceC7026tM29335vf = m29311vf(vfVar.mo27005a(), vfVar.mo27009t(), vfVar.mo27006dt(), c8254p.m37540jq(), z).m29335vf(c8254p, vfVar, this);
            synchronized (this.f29879mj) {
                this.f29878lg = interfaceC7026tM29335vf;
            }
            return interfaceC7026tM29335vf;
        } catch (IOException e) {
            throw new C7164i(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private C7166t m29311vf(int i, int i2, int i3, boolean z, boolean z2) throws IOException {
        while (true) {
            C7166t c7166tM29310vf = m29310vf(i, i2, i3, z);
            synchronized (this.f29879mj) {
                try {
                    if (c7166tM29310vf.f29886a == 0) {
                        return c7166tM29310vf;
                    }
                    if (c7166tM29310vf.m29342vf(z2)) {
                        return c7166tM29310vf;
                    }
                    m29315dt();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private C7166t m29310vf(int i, int i2, int i3, boolean z) throws IOException {
        Socket socketM29309mj;
        C7166t c7166t;
        Socket socketMo37559vf;
        C8252n c8252nM29351a;
        boolean z2;
        boolean z3;
        C7168w.vf vfVar;
        synchronized (this.f29879mj) {
            try {
                if (this.f29876ju) {
                    throw new IllegalStateException("released");
                }
                if (this.f29878lg != null) {
                    throw new IllegalStateException("codec != null");
                }
                if (this.f29874h) {
                    throw new IOException("Canceled");
                }
                socketM29309mj = m29309mj();
                c7166t = this.f29884z;
                socketMo37559vf = null;
                if (c7166t == null) {
                    c7166t = null;
                }
                if (c7166t == null) {
                    AbstractC9650vf.f43308vf.mo37558vf(this.f29879mj, this.f29881vf, this, null);
                    C7166t c7166t2 = this.f29884z;
                    if (c7166t2 != null) {
                        z2 = true;
                        c7166t = c7166t2;
                        c8252nM29351a = null;
                    } else {
                        c8252nM29351a = this.f29882w;
                    }
                } else {
                    c8252nM29351a = null;
                }
                z2 = false;
            } finally {
            }
        }
        C9649t.m46158vf(socketM29309mj);
        if (c7166t != null) {
            return c7166t;
        }
        if (c8252nM29351a != null || ((vfVar = this.f29875i) != null && vfVar.m29353vf())) {
            z3 = false;
        } else {
            this.f29875i = this.f29873g.m29348a();
            z3 = true;
        }
        synchronized (this.f29879mj) {
            try {
                if (this.f29874h) {
                    throw new IOException("Canceled");
                }
                if (z3) {
                    List<C8252n> listM29352t = this.f29875i.m29352t();
                    int size = listM29352t.size();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        C8252n c8252n = listM29352t.get(i4);
                        AbstractC9650vf.f43308vf.mo37558vf(this.f29879mj, this.f29881vf, this, c8252n);
                        C7166t c7166t3 = this.f29884z;
                        if (c7166t3 != null) {
                            this.f29882w = c8252n;
                            z2 = true;
                            c7166t = c7166t3;
                            break;
                        }
                        i4++;
                    }
                }
                if (!z2) {
                    if (c8252nM29351a == null) {
                        c8252nM29351a = this.f29875i.m29351a();
                    }
                    this.f29882w = c8252nM29351a;
                    this.f29872fo = 0;
                    c7166t = new C7166t(this.f29879mj, c8252nM29351a);
                    m29321vf(c7166t, false);
                }
            } finally {
            }
        }
        if (z2) {
            return c7166t;
        }
        c7166t.m29337vf(i, i2, i3, z, this.f29871a, this.f29880t);
        m29313y().m29302a(c7166t.mo29336vf());
        synchronized (this.f29879mj) {
            try {
                this.f29877l = true;
                AbstractC9650vf.f43308vf.mo37555a(this.f29879mj, c7166t);
                if (c7166t.m29333i()) {
                    socketMo37559vf = AbstractC9650vf.f43308vf.mo37559vf(this.f29879mj, this.f29881vf, this);
                    c7166t = this.f29884z;
                }
            } finally {
            }
        }
        C9649t.m46158vf(socketMo37559vf);
        return c7166t;
    }

    /* JADX INFO: renamed from: mj */
    private Socket m29309mj() {
        if (!f29870dt && !Thread.holdsLock(this.f29879mj)) {
            throw new AssertionError();
        }
        C7166t c7166t = this.f29884z;
        if (c7166t == null || !c7166t.f29897vf) {
            return null;
        }
        return m29312vf(false, false, true);
    }

    /* JADX INFO: renamed from: vf */
    public void m29323vf(boolean z, InterfaceC7026t interfaceC7026t, long j, IOException iOException) {
        Socket socketM29312vf;
        synchronized (this.f29879mj) {
            if (interfaceC7026t != null) {
                try {
                    if (interfaceC7026t == this.f29878lg) {
                        if (!z) {
                            this.f29884z.f29886a++;
                        }
                        socketM29312vf = m29312vf(z, false, true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.f29878lg + " but was " + interfaceC7026t);
        }
        C9649t.m46158vf(socketM29312vf);
        if (iOException != null) {
            this.f29880t.mo37579vf(this.f29871a, iOException);
        }
    }

    /* JADX INFO: renamed from: vf */
    public InterfaceC7026t m29318vf() {
        InterfaceC7026t interfaceC7026t;
        synchronized (this.f29879mj) {
            interfaceC7026t = this.f29878lg;
        }
        return interfaceC7026t;
    }

    /* JADX INFO: renamed from: y */
    private C7163dt m29313y() {
        return AbstractC9650vf.f43308vf.mo37557vf(this.f29879mj);
    }

    /* JADX INFO: renamed from: a */
    public synchronized C7166t m29314a() {
        return this.f29884z;
    }

    /* JADX INFO: renamed from: t */
    public void m29317t() {
        Socket socketM29312vf;
        synchronized (this.f29879mj) {
            socketM29312vf = m29312vf(false, true, false);
        }
        C9649t.m46158vf(socketM29312vf);
    }

    /* JADX INFO: renamed from: dt */
    public void m29315dt() {
        Socket socketM29312vf;
        synchronized (this.f29879mj) {
            socketM29312vf = m29312vf(true, false, false);
        }
        C9649t.m46158vf(socketM29312vf);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Socket m29312vf(boolean z, boolean z2, boolean z3) {
        Socket socketM29334t;
        if (!f29870dt && !Thread.holdsLock(this.f29879mj)) {
            throw new AssertionError();
        }
        if (z3) {
            this.f29878lg = null;
        }
        if (z2) {
            this.f29876ju = true;
        }
        C7166t c7166t = this.f29884z;
        if (c7166t == null) {
            return null;
        }
        if (z) {
            c7166t.f29897vf = true;
        }
        if (this.f29878lg != null) {
            return null;
        }
        if (!this.f29876ju && !c7166t.f29897vf) {
            return null;
        }
        m29308a(c7166t);
        if (this.f29884z.f29887dt.isEmpty()) {
            this.f29884z.f29891i = System.nanoTime();
            socketM29334t = AbstractC9650vf.f43308vf.mo37563vf(this.f29879mj, this.f29884z) ? this.f29884z.m29334t() : null;
        }
        this.f29884z = null;
        return socketM29334t;
    }

    /* JADX INFO: renamed from: i */
    public void m29316i() {
        InterfaceC7026t interfaceC7026t;
        C7166t c7166t;
        synchronized (this.f29879mj) {
            this.f29874h = true;
            interfaceC7026t = this.f29878lg;
            c7166t = this.f29884z;
        }
        if (interfaceC7026t != null) {
            interfaceC7026t.mo27016t();
        } else if (c7166t != null) {
            c7166t.m29331a();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m29322vf(IOException iOException) {
        boolean z;
        Socket socketM29312vf;
        synchronized (this.f29879mj) {
            try {
                if (iOException instanceof C9176lg) {
                    EnumC9168a enumC9168a = ((C9176lg) iOException).f40737vf;
                    EnumC9168a enumC9168a2 = EnumC9168a.REFUSED_STREAM;
                    if (enumC9168a == enumC9168a2) {
                        this.f29872fo++;
                    }
                    if (enumC9168a != enumC9168a2 || this.f29872fo > 1) {
                        this.f29882w = null;
                        z = true;
                    }
                    z = false;
                } else {
                    C7166t c7166t = this.f29884z;
                    if (c7166t != null && (!c7166t.m29333i() || (iOException instanceof C9179vf))) {
                        if (this.f29884z.f29886a == 0) {
                            C8252n c8252n = this.f29882w;
                            if (c8252n != null && iOException != null) {
                                this.f29873g.m29349vf(c8252n, iOException);
                            }
                            this.f29882w = null;
                        }
                        z = true;
                    }
                    z = false;
                }
                socketM29312vf = m29312vf(z, false, true);
            } catch (Throwable th) {
                throw th;
            }
        }
        C9649t.m46158vf(socketM29312vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m29321vf(C7166t c7166t, boolean z) {
        if (!f29870dt && !Thread.holdsLock(this.f29879mj)) {
            throw new AssertionError();
        }
        if (this.f29884z != null) {
            throw new IllegalStateException();
        }
        this.f29884z = c7166t;
        this.f29877l = z;
        c7166t.f29887dt.add(new vf(this, this.f29883y));
    }

    /* JADX INFO: renamed from: a */
    private void m29308a(C7166t c7166t) {
        int size = c7166t.f29887dt.size();
        for (int i = 0; i < size; i++) {
            if (c7166t.f29887dt.get(i).get() == this) {
                c7166t.f29887dt.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: vf */
    public Socket m29320vf(C7166t c7166t) {
        if (!f29870dt && !Thread.holdsLock(this.f29879mj)) {
            throw new AssertionError();
        }
        if (this.f29878lg != null || this.f29884z.f29887dt.size() != 1) {
            throw new IllegalStateException();
        }
        Reference<C7165mj> reference = this.f29884z.f29887dt.get(0);
        Socket socketM29312vf = m29312vf(true, false, false);
        this.f29884z = c7166t;
        c7166t.f29887dt.add(reference);
        return socketM29312vf;
    }

    /* JADX INFO: renamed from: w */
    public boolean m29324w() {
        if (this.f29882w != null) {
            return true;
        }
        C7168w.vf vfVar = this.f29875i;
        return (vfVar != null && vfVar.m29353vf()) || this.f29873g.m29350vf();
    }

    public String toString() {
        C7166t c7166tM29314a = m29314a();
        return c7166tM29314a != null ? c7166tM29314a.toString() : this.f29881vf.toString();
    }

    /* JADX INFO: renamed from: com.byazt.bdp.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1030, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static final class vf extends WeakReference<C7165mj> {

        /* JADX INFO: renamed from: vf */
        public final Object f29885vf;

        public vf(C7165mj c7165mj, Object obj) {
            super(c7165mj);
            this.f29885vf = obj;
        }
    }
}
