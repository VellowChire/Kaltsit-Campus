package com.smartdigimkt.p1315e0;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.smartdigimkt.p1286a.AbstractC17458a;
import com.smartdigimkt.p1328g0.C17902a0;
import com.smartdigimkt.p1328g0.C17908d0;
import com.smartdigimkt.p1395r0.C18547g0;
import com.smartdigimkt.p1395r0.C18552j;
import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1395r0.InterfaceC18545f0;
import com.smartdigimkt.p1395r0.InterfaceC18554k;
import com.smartdigimkt.p1395r0.InterfaceC18556l;
import com.smartdigimkt.p1395r0.InterfaceC18559n;
import com.smartdigimkt.p1408t0.AbstractC18946l;
import com.smartdigimkt.p1408t0.C18941g;
import com.smartdigimkt.p1408t0.C18942h;
import com.smartdigimkt.p1408t0.C18945k;
import com.smartdigimkt.p1408t0.C18947m;
import com.smartdigimkt.p1414u0.C18986l;
import com.smartdigimkt.p1420v0.AbstractC19098r;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19094n;
import com.smartdigimkt.p1420v0.C19095o;
import com.smartdigimkt.p1420v0.C19096p;
import com.smartdigimkt.p1420v0.InterfaceC19082b;
import com.smartdigimkt.p1420v0.InterfaceC19087g;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: renamed from: com.smartdigimkt.e0.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C17772p implements Handler.Callback, InterfaceC18554k, InterfaceC18559n, InterfaceC17749d, InterfaceC17750d0 {

    /* JADX INFO: renamed from: A */
    public C17771o f65752A;

    /* JADX INFO: renamed from: B */
    public long f65753B;

    /* JADX INFO: renamed from: C */
    public int f65754C;

    /* JADX INFO: renamed from: a */
    public final AbstractC17743a[] f65755a;

    /* JADX INFO: renamed from: b */
    public final AbstractC17743a[] f65756b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18946l f65757c;

    /* JADX INFO: renamed from: d */
    public final C18947m f65758d;

    /* JADX INFO: renamed from: e */
    public final C17747c f65759e;

    /* JADX INFO: renamed from: f */
    public final C19096p f65760f;

    /* JADX INFO: renamed from: g */
    public final HandlerThread f65761g;

    /* JADX INFO: renamed from: h */
    public final Handler f65762h;

    /* JADX INFO: renamed from: i */
    public final InterfaceC17757h f65763i;

    /* JADX INFO: renamed from: j */
    public final C17768m0 f65764j;

    /* JADX INFO: renamed from: k */
    public final C17766l0 f65765k;

    /* JADX INFO: renamed from: l */
    public final C17751e f65766l;

    /* JADX INFO: renamed from: m */
    public final C17769n f65767m;

    /* JADX INFO: renamed from: n */
    public final ArrayList f65768n;

    /* JADX INFO: renamed from: o */
    public final InterfaceC19082b f65769o;

    /* JADX INFO: renamed from: p */
    public final C17780x f65770p;

    /* JADX INFO: renamed from: q */
    public C17756g0 f65771q;

    /* JADX INFO: renamed from: r */
    public C17782z f65772r;

    /* JADX INFO: renamed from: s */
    public C18552j f65773s;

    /* JADX INFO: renamed from: t */
    public AbstractC17743a[] f65774t;

    /* JADX INFO: renamed from: u */
    public boolean f65775u;

    /* JADX INFO: renamed from: v */
    public boolean f65776v;

    /* JADX INFO: renamed from: w */
    public boolean f65777w;

    /* JADX INFO: renamed from: x */
    public int f65778x;

    /* JADX INFO: renamed from: y */
    public boolean f65779y;

    /* JADX INFO: renamed from: z */
    public int f65780z;

    public C17772p(AbstractC17743a[] abstractC17743aArr, C18941g c18941g, C18947m c18947m, C17747c c17747c, boolean z, HandlerC17759i handlerC17759i, InterfaceC17757h interfaceC17757h) {
        C19095o c19095o = InterfaceC19082b.f70326a;
        this.f65755a = abstractC17743aArr;
        this.f65757c = c18941g;
        this.f65758d = c18947m;
        this.f65759e = c17747c;
        this.f65776v = z;
        this.f65778x = 0;
        this.f65779y = false;
        this.f65762h = handlerC17759i;
        this.f65763i = interfaceC17757h;
        this.f65769o = c19095o;
        this.f65770p = new C17780x();
        this.f65771q = C17756g0.f65680d;
        C18555k0 c18555k0 = C18555k0.f68495d;
        this.f65772r = new C17782z(-9223372036854775807L, c18947m);
        this.f65767m = new C17769n();
        this.f65756b = new AbstractC17743a[abstractC17743aArr.length];
        for (int i = 0; i < abstractC17743aArr.length; i++) {
            AbstractC17743a abstractC17743a = abstractC17743aArr[i];
            abstractC17743a.getClass();
            this.f65756b[i] = abstractC17743a;
        }
        this.f65766l = new C17751e(this);
        this.f65768n = new ArrayList();
        this.f65774t = new AbstractC17743a[0];
        this.f65764j = new C17768m0();
        this.f65765k = new C17766l0();
        HandlerThread handlerThread = new HandlerThread("ExoPlayerImplInternal:Handler", -16);
        this.f65761g = handlerThread;
        handlerThread.start();
        this.f65760f = c19095o.m78030a(handlerThread.getLooper(), this);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18554k
    /* JADX INFO: renamed from: a */
    public final void mo76727a(InterfaceC18556l interfaceC18556l) {
        this.f65760f.f70360a.obtainMessage(10, interfaceC18556l).sendToTarget();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18554k
    /* JADX INFO: renamed from: b */
    public final void mo76734b(InterfaceC18556l interfaceC18556l) {
        this.f65760f.f70360a.obtainMessage(9, interfaceC18556l).sendToTarget();
    }

    /* JADX INFO: renamed from: c */
    public final void m76739c(boolean z) {
        this.f65777w = false;
        this.f65776v = z;
        if (!z) {
            m76748j();
            m76749k();
            return;
        }
        int i = this.f65772r.f65849f;
        if (i == 3) {
            m76747i();
            this.f65760f.f70360a.sendEmptyMessage(2);
        } else if (i == 2) {
            this.f65760f.f70360a.sendEmptyMessage(2);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m76740d() {
        C17769n c17769n = this.f65767m;
        C17782z c17782z = this.f65772r;
        if (c17782z != c17769n.f65744a || c17769n.f65745b > 0 || c17769n.f65746c) {
            this.f65762h.obtainMessage(0, c17769n.f65745b, c17769n.f65746c ? c17769n.f65747d : -1, c17782z).sendToTarget();
            C17769n c17769n2 = this.f65767m;
            c17769n2.f65744a = this.f65772r;
            c17769n2.f65745b = 0;
            c17769n2.f65746c = false;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m76743e() {
        C17780x c17780x = this.f65770p;
        C17778v c17778v = c17780x.f65840i;
        C17778v c17778v2 = c17780x.f65839h;
        if (c17778v == null || c17778v.f65815f) {
            return;
        }
        if (c17778v2 == null || c17778v2.f65818i == c17778v) {
            for (AbstractC17743a abstractC17743a : this.f65774t) {
                if (!abstractC17743a.f65645g) {
                    return;
                }
            }
            c17778v.f65810a.mo77513e();
        }
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m76744f() {
        if (!this.f65775u && this.f65761g.isAlive()) {
            this.f65760f.f70360a.sendEmptyMessage(7);
            ((C19095o) this.f65769o).getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() + 500;
            boolean z = false;
            for (long jElapsedRealtime2 = 500; !this.f65775u && jElapsedRealtime2 > 0; jElapsedRealtime2 = jElapsedRealtime - SystemClock.elapsedRealtime()) {
                try {
                    wait(jElapsedRealtime2);
                } catch (InterruptedException unused) {
                    z = true;
                }
                ((C19095o) this.f65769o).getClass();
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m76745g() {
        m76731a(true, true, true);
        this.f65759e.m76655a(true);
        m76733b(1);
        this.f65761g.quitSafely();
        synchronized (this) {
            this.f65775u = true;
            notifyAll();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m76746h() throws C17755g {
        if (this.f65770p.m76765c()) {
            float f = this.f65766l.mo76658a().f65648a;
            C17780x c17780x = this.f65770p;
            C17778v c17778v = c17780x.f65839h;
            boolean z = true;
            for (C17778v c17778v2 = c17780x.f65838g; c17778v2 != null && c17778v2.f65815f; c17778v2 = c17778v2.f65818i) {
                if (c17778v2.m76754b()) {
                    if (z) {
                        C17780x c17780x2 = this.f65770p;
                        C17778v c17778v3 = c17780x2.f65838g;
                        boolean zM76761a = c17780x2.m76761a(c17778v3);
                        boolean[] zArr = new boolean[this.f65755a.length];
                        long jM76751a = c17778v3.m76751a(this.f65772r.f65853j, zM76761a, zArr);
                        m76728a(c17778v3.f65820k);
                        C17782z c17782z = this.f65772r;
                        if (c17782z.f65849f != 4 && jM76751a != c17782z.f65853j) {
                            C17782z c17782z2 = this.f65772r;
                            this.f65772r = c17782z2.m76767a(c17782z2.f65846c, jM76751a, c17782z2.f65848e);
                            this.f65767m.m76709a(4);
                            m76720a(jM76751a);
                        }
                        boolean[] zArr2 = new boolean[this.f65755a.length];
                        int i = 0;
                        int i2 = 0;
                        while (true) {
                            AbstractC17743a[] abstractC17743aArr = this.f65755a;
                            if (i >= abstractC17743aArr.length) {
                                break;
                            }
                            AbstractC17743a abstractC17743a = abstractC17743aArr[i];
                            boolean z2 = abstractC17743a.f65641c != 0;
                            zArr2[i] = z2;
                            InterfaceC18545f0 interfaceC18545f0 = c17778v3.f65812c[i];
                            if (interfaceC18545f0 != null) {
                                i2++;
                            }
                            if (z2) {
                                if (interfaceC18545f0 != abstractC17743a.f65642d) {
                                    m76722a(abstractC17743a);
                                } else if (zArr[i]) {
                                    long j = this.f65753B;
                                    abstractC17743a.f65646h = false;
                                    abstractC17743a.f65645g = false;
                                    abstractC17743a.mo76636a(j, false);
                                }
                            }
                            i++;
                        }
                        C17782z c17782z3 = this.f65772r;
                        C17782z c17782z4 = new C17782z(c17782z3.f65844a, c17782z3.f65845b, c17782z3.f65846c, c17782z3.f65847d, c17782z3.f65848e, c17782z3.f65849f, c17782z3.f65850g, c17778v3.f65819j, c17778v3.f65820k);
                        c17782z4.f65853j = c17782z3.f65853j;
                        c17782z4.f65854k = c17782z3.f65854k;
                        this.f65772r = c17782z4;
                        m76732a(zArr2, i2);
                    } else {
                        this.f65770p.m76761a(c17778v2);
                        if (c17778v2.f65815f) {
                            c17778v2.m76751a(Math.max(c17778v2.f65817h.f65826b, this.f65753B - c17778v2.f65814e), false, new boolean[c17778v2.f65821l.length]);
                            m76728a(c17778v2.f65820k);
                        }
                    }
                    if (this.f65772r.f65849f != 4) {
                        m76737c();
                        m76749k();
                        this.f65760f.f70360a.sendEmptyMessage(2);
                        return;
                    }
                    return;
                }
                if (c17778v2 == c17778v) {
                    z = false;
                }
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 0:
                    m76726a((C18552j) message.obj, message.arg1 != 0, message.arg2 != 0);
                    break;
                case 1:
                    m76739c(message.arg1 != 0);
                    break;
                case 2:
                    m76718a();
                    break;
                case 3:
                    m76724a((C17771o) message.obj);
                    break;
                case 4:
                    this.f65766l.mo76659a((C17744a0) message.obj);
                    break;
                case 5:
                    this.f65771q = (C17756g0) message.obj;
                    break;
                case 6:
                    m76730a(message.arg1 != 0, true);
                    break;
                case 7:
                    m76745g();
                    return true;
                case 8:
                    m76723a((C17767m) message.obj);
                    break;
                case 9:
                    m76741d((InterfaceC18556l) message.obj);
                    break;
                case 10:
                    m76738c((InterfaceC18556l) message.obj);
                    break;
                case 11:
                    m76746h();
                    break;
                case 12:
                    m76719a(message.arg1);
                    break;
                case 13:
                    m76742d(message.arg1 != 0);
                    break;
                case 14:
                    C17752e0 c17752e0 = (C17752e0) message.obj;
                    c17752e0.getClass();
                    if (c17752e0.f65671e.getLooper() != this.f65760f.f70360a.getLooper()) {
                        this.f65760f.f70360a.obtainMessage(15, c17752e0).sendToTarget();
                    } else {
                        m76714a(c17752e0);
                        int i = this.f65772r.f65849f;
                        if (i == 3 || i == 2) {
                            this.f65760f.f70360a.sendEmptyMessage(2);
                        }
                    }
                    break;
                case 15:
                    C17752e0 c17752e02 = (C17752e0) message.obj;
                    c17752e02.f65671e.post(new RunnableC17765l(this, c17752e02));
                    break;
                default:
                    return false;
            }
            m76740d();
        } catch (C17755g e) {
            Log.e("ExoPlayerImplInternal", "Playback error.", e);
            m76730a(false, false);
            this.f65762h.obtainMessage(2, e).sendToTarget();
            m76740d();
        } catch (IOException e2) {
            Log.e("ExoPlayerImplInternal", "Source error.", e2);
            m76730a(false, false);
            this.f65762h.obtainMessage(2, new C17755g(0, e2)).sendToTarget();
            m76740d();
        } catch (RuntimeException e3) {
            Log.e("ExoPlayerImplInternal", "Internal runtime error.", e3);
            m76730a(false, false);
            this.f65762h.obtainMessage(2, new C17755g(2, e3)).sendToTarget();
            m76740d();
        }
        return true;
    }

    /* JADX INFO: renamed from: i */
    public final void m76747i() {
        this.f65777w = false;
        C19094n c19094n = this.f65766l.f65663a;
        if (!c19094n.f70356b) {
            ((C19095o) c19094n.f70355a).getClass();
            c19094n.f70358d = SystemClock.elapsedRealtime();
            c19094n.f70356b = true;
        }
        for (AbstractC17743a abstractC17743a : this.f65774t) {
            if (abstractC17743a.f65641c != 1) {
                throw new IllegalStateException();
            }
            abstractC17743a.f65641c = 2;
            abstractC17743a.mo76643h();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m76748j() {
        C19094n c19094n = this.f65766l.f65663a;
        if (c19094n.f70356b) {
            c19094n.m78029a(c19094n.mo76660b());
            c19094n.f70356b = false;
        }
        for (AbstractC17743a abstractC17743a : this.f65774t) {
            int i = abstractC17743a.f65641c;
            if (i == 2) {
                if (i != 2) {
                    throw new IllegalStateException();
                }
                abstractC17743a.f65641c = 1;
                abstractC17743a.mo76644i();
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m76749k() {
        long jMo76660b;
        long jMo77511d;
        if (this.f65770p.m76765c()) {
            C17778v c17778v = this.f65770p.f65838g;
            long jMo77509c = c17778v.f65810a.mo77509c();
            if (jMo77509c != -9223372036854775807L) {
                m76720a(jMo77509c);
                if (jMo77509c != this.f65772r.f65853j) {
                    C17782z c17782z = this.f65772r;
                    this.f65772r = c17782z.m76767a(c17782z.f65846c, jMo77509c, c17782z.f65848e);
                    this.f65767m.m76709a(4);
                }
            } else {
                C17751e c17751e = this.f65766l;
                AbstractC17743a abstractC17743a = c17751e.f65665c;
                if (abstractC17743a == null || abstractC17743a.mo76639d() || (!c17751e.f65665c.mo76640e() && c17751e.f65665c.f65645g)) {
                    jMo76660b = c17751e.f65663a.mo76660b();
                } else {
                    c17751e.f65663a.m78029a(c17751e.f65666d.mo76660b());
                    C17744a0 c17744a0Mo76658a = c17751e.f65666d.mo76658a();
                    if (!c17744a0Mo76658a.equals(c17751e.f65663a.f70359e)) {
                        c17751e.f65663a.mo76659a(c17744a0Mo76658a);
                        ((C17772p) c17751e.f65664b).m76721a(c17744a0Mo76658a);
                    }
                    jMo76660b = c17751e.f65666d.mo76660b();
                }
                this.f65753B = jMo76660b;
                long j = jMo76660b - c17778v.f65814e;
                long j2 = this.f65772r.f65853j;
                if (!this.f65768n.isEmpty() && !this.f65772r.f65846c.m77545a()) {
                    C17782z c17782z2 = this.f65772r;
                    long j3 = c17782z2.f65847d;
                    int i = c17782z2.f65846c.f68499a;
                    int i2 = this.f65754C;
                    if (i2 > 0 && this.f65768n.get(i2 - 1) != null) {
                        throw new ClassCastException();
                    }
                    if (this.f65754C < this.f65768n.size() && this.f65768n.get(this.f65754C) != null) {
                        throw new ClassCastException();
                    }
                }
                this.f65772r.f65853j = j;
            }
            C17782z c17782z3 = this.f65772r;
            if (this.f65774t.length == 0) {
                jMo77511d = c17778v.f65817h.f65829e;
            } else if (c17778v.f65815f) {
                jMo77511d = c17778v.f65810a.mo77511d();
                if (jMo77511d == Long.MIN_VALUE) {
                    jMo77511d = c17778v.f65817h.f65829e;
                }
            } else {
                jMo77511d = c17778v.f65817h.f65826b;
            }
            c17782z3.f65854k = jMo77511d;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76721a(C17744a0 c17744a0) {
        this.f65762h.obtainMessage(1, c17744a0).sendToTarget();
        float f = c17744a0.f65648a;
        for (C17778v c17778vM76764b = this.f65770p.m76764b(); c17778vM76764b != null; c17778vM76764b = c17778vM76764b.f65818i) {
            C18947m c18947m = c17778vM76764b.f65820k;
            if (c18947m != null) {
                for (C18942h c18942h : (C18942h[]) c18947m.f69998c.f69994b.clone()) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76733b(int i) {
        C17782z c17782z = this.f65772r;
        if (c17782z.f65849f != i) {
            C17782z c17782z2 = new C17782z(c17782z.f65844a, c17782z.f65845b, c17782z.f65846c, c17782z.f65847d, c17782z.f65848e, i, c17782z.f65850g, c17782z.f65851h, c17782z.f65852i);
            c17782z2.f65853j = c17782z.f65853j;
            c17782z2.f65854k = c17782z.f65854k;
            this.f65772r = c17782z2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m76735b(boolean z) {
        C17782z c17782z = this.f65772r;
        if (c17782z.f65850g != z) {
            C17782z c17782z2 = new C17782z(c17782z.f65844a, c17782z.f65845b, c17782z.f65846c, c17782z.f65847d, c17782z.f65848e, c17782z.f65849f, z, c17782z.f65851h, c17782z.f65852i);
            c17782z2.f65853j = c17782z.f65853j;
            c17782z2.f65854k = c17782z.f65854k;
            this.f65772r = c17782z2;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m76738c(InterfaceC18556l interfaceC18556l) {
        InterfaceC18556l interfaceC18556l2;
        C17778v c17778v = this.f65770p.f65840i;
        if (c17778v == null || (interfaceC18556l2 = c17778v.f65810a) != interfaceC18556l) {
            return;
        }
        long j = this.f65753B;
        if (c17778v.f65815f) {
            interfaceC18556l2.mo77512d(j - c17778v.f65814e);
        }
        m76737c();
    }

    /* JADX INFO: renamed from: a */
    public final void m76726a(C18552j c18552j, boolean z, boolean z2) {
        this.f65780z++;
        m76731a(true, z, z2);
        this.f65759e.m76655a(false);
        this.f65773s = c18552j;
        m76733b(2);
        InterfaceC17757h interfaceC17757h = this.f65763i;
        InterfaceC17757h interfaceC17757h2 = c18552j.f68483c;
        if (interfaceC17757h2 != null && interfaceC17757h2 != interfaceC17757h) {
            throw new IllegalArgumentException();
        }
        c18552j.f68481a.add(this);
        if (c18552j.f68483c == null) {
            c18552j.f68483c = interfaceC17757h;
            long j = c18552j.f68493m;
            c18552j.f68493m = j;
            c18552j.f68494n = false;
            C18547g0 c18547g0 = new C18547g0(j, false, c18552j.f68492l);
            c18552j.f68484d = c18547g0;
            c18552j.f68485e = null;
            Iterator it = c18552j.f68481a.iterator();
            while (it.hasNext()) {
                ((C17772p) ((InterfaceC18559n) it.next())).f65760f.f70360a.obtainMessage(8, new C17767m(c18552j, c18547g0, null)).sendToTarget();
            }
        } else {
            AbstractC17770n0 abstractC17770n0 = c18552j.f68484d;
            if (abstractC17770n0 != null) {
                Object obj = c18552j.f68485e;
                this.f65760f.f70360a.obtainMessage(8, new C17767m(c18552j, abstractC17770n0, obj)).sendToTarget();
            }
        }
        this.f65760f.f70360a.sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76736b() {
        C17778v c17778v;
        C17778v c17778v2 = this.f65770p.f65838g;
        long j = c17778v2.f65817h.f65829e;
        return j == -9223372036854775807L || this.f65772r.f65853j < j || ((c17778v = c17778v2.f65818i) != null && (c17778v.f65815f || c17778v.f65817h.f65825a.m77545a()));
    }

    /* JADX INFO: renamed from: d */
    public final void m76742d(boolean z) throws C17755g {
        this.f65779y = z;
        C17780x c17780x = this.f65770p;
        c17780x.f65837f = z;
        if (c17780x.m76766d()) {
            return;
        }
        m76729a(true);
    }

    /* JADX INFO: renamed from: c */
    public final void m76737c() {
        int i;
        C17778v c17778v = this.f65770p.f65840i;
        long jMo77507b = !c17778v.f65815f ? 0L : c17778v.f65810a.mo77507b();
        if (jMo77507b == Long.MIN_VALUE) {
            m76735b(false);
            return;
        }
        long j = jMo77507b - (this.f65753B - c17778v.f65814e);
        C17747c c17747c = this.f65759e;
        float f = this.f65766l.mo76658a().f65648a;
        C18986l c18986l = c17747c.f65654a;
        synchronized (c18986l) {
            i = c18986l.f70096c * 65536;
        }
        boolean z = i >= c17747c.f65661h;
        long jMin = c17747c.f65655b;
        if (f > 1.0f) {
            int i2 = AbstractC19100t.f70365a;
            if (f != 1.0f) {
                jMin = Math.round(jMin * ((double) f));
            }
            jMin = Math.min(jMin, c17747c.f65656c);
        }
        if (j < jMin) {
            c17747c.f65662i = c17747c.f65660g || !z;
        } else if (j > c17747c.f65656c || z) {
            c17747c.f65662i = false;
        }
        boolean z2 = c17747c.f65662i;
        m76735b(z2);
        if (z2) {
            c17778v.f65810a.mo77510c(this.f65753B - c17778v.f65814e);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m76741d(InterfaceC18556l interfaceC18556l) throws C17755g {
        C17778v c17778v = this.f65770p.f65840i;
        if (c17778v == null || c17778v.f65810a != interfaceC18556l) {
            return;
        }
        float f = this.f65766l.mo76658a().f65648a;
        c17778v.f65815f = true;
        c17778v.f65819j = c17778v.f65810a.mo77505a();
        c17778v.m76754b();
        long jM76751a = c17778v.m76751a(c17778v.f65817h.f65826b, false, new boolean[c17778v.f65821l.length]);
        long j = c17778v.f65814e;
        C17779w c17779w = c17778v.f65817h;
        c17778v.f65814e = (c17779w.f65826b - jM76751a) + j;
        c17778v.f65817h = new C17779w(c17779w.f65825a, jM76751a, c17779w.f65827c, c17779w.f65828d, c17779w.f65829e, c17779w.f65830f, c17779w.f65831g);
        m76728a(c17778v.f65820k);
        if (!this.f65770p.m76765c()) {
            m76720a(this.f65770p.m76755a().f65817h.f65826b);
            m76725a((C17778v) null);
        }
        m76737c();
    }

    /* JADX INFO: renamed from: a */
    public final void m76719a(int i) throws C17755g {
        this.f65778x = i;
        C17780x c17780x = this.f65770p;
        c17780x.f65836e = i;
        if (c17780x.m76766d()) {
            return;
        }
        m76729a(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m76729a(boolean z) throws C17755g {
        C18558m c18558m = this.f65770p.f65838g.f65817h.f65825a;
        long jM76716a = m76716a(c18558m, this.f65772r.f65853j, true);
        if (jM76716a != this.f65772r.f65853j) {
            C17782z c17782z = this.f65772r;
            this.f65772r = c17782z.m76767a(c18558m, jM76716a, c17782z.f65848e);
            if (z) {
                this.f65767m.m76709a(4);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x03d2  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76718a() throws C17755g {
        long j;
        long j2;
        int i;
        int i2;
        C17778v c17778v;
        Object obj;
        C17779w c17779wM76757a;
        long j3;
        C17778v c17778v2;
        ((C19095o) this.f65769o).getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i3 = 0;
        if (this.f65773s != null && this.f65780z <= 0) {
            C17780x c17780x = this.f65770p;
            long j4 = this.f65753B;
            C17778v c17778v3 = c17780x.f65840i;
            if (c17778v3 != null && c17778v3.f65815f) {
                c17778v3.f65810a.mo77512d(j4 - c17778v3.f65814e);
            }
            C17780x c17780x2 = this.f65770p;
            C17778v c17778v4 = c17780x2.f65840i;
            if (c17778v4 == null || (!c17778v4.f65817h.f65831g && c17778v4.f65815f && ((!c17778v4.f65816g || c17778v4.f65810a.mo77511d() == Long.MIN_VALUE) && c17780x2.f65840i.f65817h.f65829e != -9223372036854775807L && c17780x2.f65841j < 100))) {
                C17780x c17780x3 = this.f65770p;
                long j5 = this.f65753B;
                C17782z c17782z = this.f65772r;
                C17778v c17778v5 = c17780x3.f65840i;
                if (c17778v5 == null) {
                    C18558m c18558m = c17782z.f65846c;
                    long j6 = c17782z.f65847d;
                    c17780x3.f65835d.mo76704a(c18558m.f68499a, c17780x3.f65832a, false);
                    if (c18558m.m77545a()) {
                        c17780x3.f65832a.f65733e.f68825c[c18558m.f68500b].getClass();
                        obj = null;
                        c17779wM76757a = null;
                    } else {
                        obj = null;
                        c17779wM76757a = c17780x3.m76756a(c18558m.f68499a, j6, c18558m.f68502d);
                    }
                } else {
                    obj = null;
                    c17779wM76757a = c17780x3.m76757a(c17778v5, j5);
                }
                if (c17779wM76757a == null) {
                    this.f65773s.getClass();
                } else {
                    Object obj2 = this.f65772r.f65844a.mo76704a(c17779wM76757a.f65825a.f68499a, this.f65765k, true).f65729a;
                    C17780x c17780x4 = this.f65770p;
                    AbstractC17743a[] abstractC17743aArr = this.f65756b;
                    AbstractC18946l abstractC18946l = this.f65757c;
                    C18986l c18986l = this.f65759e.f65654a;
                    C18552j c18552j = this.f65773s;
                    C17778v c17778v6 = c17780x4.f65840i;
                    if (c17778v6 == null) {
                        j3 = c17779wM76757a.f65826b;
                    } else {
                        j3 = c17778v6.f65814e + c17778v6.f65817h.f65829e;
                    }
                    C17778v c17778v7 = new C17778v(abstractC17743aArr, j3, abstractC18946l, c18986l, c18552j, obj2, c17779wM76757a);
                    if (c17780x4.f65840i != null) {
                        if (c17780x4.m76765c()) {
                            c17780x4.f65840i.f65818i = c17778v7;
                        } else {
                            throw new IllegalStateException();
                        }
                    }
                    c17780x4.f65842k = obj;
                    c17780x4.f65840i = c17778v7;
                    c17780x4.f65841j++;
                    c17778v7.f65810a.mo77506a(this, c17779wM76757a.f65826b);
                    m76735b(true);
                }
            }
            C17778v c17778v8 = this.f65770p.f65840i;
            if (c17778v8 != null && (!c17778v8.f65815f || (c17778v8.f65816g && c17778v8.f65810a.mo77511d() != Long.MIN_VALUE))) {
                if (!this.f65772r.f65850g) {
                    m76737c();
                }
            } else {
                m76735b(false);
            }
            if (this.f65770p.m76765c()) {
                C17780x c17780x5 = this.f65770p;
                C17778v c17778v9 = c17780x5.f65838g;
                C17778v c17778v10 = c17780x5.f65839h;
                boolean z = false;
                while (this.f65776v && c17778v9 != c17778v10 && this.f65753B >= c17778v9.f65818i.f65814e) {
                    if (z) {
                        m76740d();
                    }
                    int i4 = c17778v9.f65817h.f65830f ? 0 : 3;
                    C17778v c17778vM76755a = this.f65770p.m76755a();
                    m76725a(c17778v9);
                    C17782z c17782z2 = this.f65772r;
                    C17779w c17779w = c17778vM76755a.f65817h;
                    this.f65772r = c17782z2.m76767a(c17779w.f65825a, c17779w.f65826b, c17779w.f65828d);
                    this.f65767m.m76709a(i4);
                    m76749k();
                    c17778v9 = c17778vM76755a;
                    z = true;
                }
                if (c17778v10.f65817h.f65831g) {
                    int i5 = 0;
                    while (true) {
                        AbstractC17743a[] abstractC17743aArr2 = this.f65755a;
                        if (i5 >= abstractC17743aArr2.length) {
                            break;
                        }
                        AbstractC17743a abstractC17743a = abstractC17743aArr2[i5];
                        InterfaceC18545f0 interfaceC18545f0 = c17778v10.f65812c[i5];
                        if (interfaceC18545f0 != null && abstractC17743a.f65642d == interfaceC18545f0 && abstractC17743a.f65645g) {
                            abstractC17743a.f65646h = true;
                        }
                        i5++;
                    }
                } else {
                    C17778v c17778v11 = c17778v10.f65818i;
                    if (c17778v11 != null && c17778v11.f65815f) {
                        int i6 = 0;
                        while (true) {
                            AbstractC17743a[] abstractC17743aArr3 = this.f65755a;
                            if (i6 < abstractC17743aArr3.length) {
                                AbstractC17743a abstractC17743a2 = abstractC17743aArr3[i6];
                                InterfaceC18545f0 interfaceC18545f02 = c17778v10.f65812c[i6];
                                if (abstractC17743a2.f65642d != interfaceC18545f02 || (interfaceC18545f02 != null && !abstractC17743a2.f65645g)) {
                                    break;
                                } else {
                                    i6++;
                                }
                            } else {
                                C18947m c18947m = c17778v10.f65820k;
                                C17780x c17780x6 = this.f65770p;
                                C17778v c17778v12 = c17780x6.f65839h;
                                if (c17778v12 != null && (c17778v2 = c17778v12.f65818i) != null) {
                                    c17780x6.f65839h = c17778v2;
                                    C18947m c18947m2 = c17778v2.f65820k;
                                    boolean z2 = c17778v2.f65810a.mo77509c() != -9223372036854775807L;
                                    int i7 = 0;
                                    while (true) {
                                        AbstractC17743a[] abstractC17743aArr4 = this.f65755a;
                                        if (i7 >= abstractC17743aArr4.length) {
                                            break;
                                        }
                                        AbstractC17743a abstractC17743a3 = abstractC17743aArr4[i7];
                                        if (c18947m.m77876a(i7)) {
                                            if (z2) {
                                                abstractC17743a3.f65646h = true;
                                            } else if (!abstractC17743a3.f65646h) {
                                                C18942h c18942h = c18947m2.f69998c.f69994b[i7];
                                                boolean zM77876a = c18947m2.m77876a(i7);
                                                boolean z3 = this.f65756b[i7].f65639a == 5;
                                                C17754f0 c17754f0 = c18947m.f69997b[i7];
                                                C17754f0 c17754f02 = c18947m2.f69997b[i7];
                                                if (zM77876a && c17754f02.equals(c17754f0) && !z3) {
                                                    int length = c18942h != null ? c18942h.f69987b.length : 0;
                                                    C17775s[] c17775sArr = new C17775s[length];
                                                    for (int i8 = 0; i8 < length; i8++) {
                                                        c17775sArr[i8] = c18942h.f69988c[i8];
                                                    }
                                                    InterfaceC18545f0 interfaceC18545f03 = c17778v2.f65812c[i7];
                                                    long j7 = c17778v2.f65814e;
                                                    if (!abstractC17743a3.f65646h) {
                                                        abstractC17743a3.f65642d = interfaceC18545f03;
                                                        abstractC17743a3.f65645g = false;
                                                        abstractC17743a3.f65643e = c17775sArr;
                                                        abstractC17743a3.f65644f = j7;
                                                        abstractC17743a3.mo76637a(c17775sArr, j7);
                                                    } else {
                                                        throw new IllegalStateException();
                                                    }
                                                } else {
                                                    abstractC17743a3.f65646h = true;
                                                }
                                            }
                                        }
                                        i7++;
                                    }
                                } else {
                                    throw new IllegalStateException();
                                }
                            }
                        }
                    }
                }
            }
            i3 = 0;
        }
        if (!this.f65770p.m76765c()) {
            m76743e();
            this.f65760f.f70360a.removeMessages(2);
            this.f65760f.f70360a.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
            return;
        }
        C17778v c17778v13 = this.f65770p.f65838g;
        AbstractC19098r.m78034a("doSomeWork");
        m76749k();
        long jElapsedRealtime = SystemClock.elapsedRealtime() * 1000;
        c17778v13.f65810a.mo77508b(this.f65772r.f65853j);
        AbstractC17743a[] abstractC17743aArr5 = this.f65774t;
        int length2 = abstractC17743aArr5.length;
        boolean z4 = true;
        boolean z5 = true;
        for (int i9 = i3; i9 < length2; i9++) {
            AbstractC17743a abstractC17743a4 = abstractC17743aArr5[i9];
            abstractC17743a4.mo76635a(this.f65753B, jElapsedRealtime);
            z5 = z5 && abstractC17743a4.mo76639d();
            boolean z6 = abstractC17743a4.mo76640e() || abstractC17743a4.mo76639d() || ((c17778v = this.f65770p.f65839h.f65818i) != null && c17778v.f65815f && abstractC17743a4.f65645g);
            if (!z6) {
                abstractC17743a4.f65642d.mo77501b();
            }
            z4 = z4 && z6;
        }
        if (!z4) {
            m76743e();
        }
        long j8 = c17778v13.f65817h.f65829e;
        if (z5 && ((j8 == -9223372036854775807L || j8 <= this.f65772r.f65853j) && c17778v13.f65817h.f65831g)) {
            m76733b(4);
            m76748j();
        } else {
            C17782z c17782z3 = this.f65772r;
            if (c17782z3.f65849f == 2) {
                if (this.f65774t.length == 0) {
                    if (m76736b()) {
                        m76733b(3);
                        if (this.f65776v) {
                            m76747i();
                        }
                    }
                } else {
                    if (z4) {
                        if (c17782z3.f65850g) {
                            C17778v c17778v14 = this.f65770p.f65840i;
                            C17779w c17779w2 = c17778v14.f65817h;
                            boolean z7 = !c17779w2.f65831g;
                            if (!c17778v14.f65815f) {
                                j2 = c17779w2.f65826b;
                                j = Long.MIN_VALUE;
                            } else {
                                long jMo77511d = c17778v14.f65810a.mo77511d();
                                j = Long.MIN_VALUE;
                                j2 = (jMo77511d == Long.MIN_VALUE && z7) ? c17778v14.f65817h.f65829e : jMo77511d;
                            }
                            if (j2 != j) {
                                C17747c c17747c = this.f65759e;
                                long jRound = j2 - (this.f65753B - c17778v14.f65814e);
                                float f = this.f65766l.mo76658a().f65648a;
                                boolean z8 = this.f65777w;
                                c17747c.getClass();
                                int i10 = AbstractC19100t.f70365a;
                                if (f != 1.0f) {
                                    jRound = Math.round(jRound / ((double) f));
                                }
                                long j9 = z8 ? c17747c.f65658e : c17747c.f65657d;
                                if (j9 > 0 && jRound < j9) {
                                    if (!c17747c.f65660g) {
                                        C18986l c18986l2 = c17747c.f65654a;
                                        synchronized (c18986l2) {
                                            i = c18986l2.f70096c * 65536;
                                        }
                                        if (i >= c17747c.f65661h) {
                                        }
                                    }
                                }
                            }
                        }
                        m76733b(3);
                        if (this.f65776v) {
                        }
                    }
                    if (this.f65772r.f65849f == 3) {
                        this.f65777w = this.f65776v;
                        m76733b(2);
                        m76748j();
                    }
                }
            } else if (this.f65772r.f65849f == 3 && (this.f65774t.length != 0 ? !z4 : !m76736b())) {
                this.f65777w = this.f65776v;
                m76733b(2);
                m76748j();
            }
        }
        if (this.f65772r.f65849f == 2) {
            for (AbstractC17743a abstractC17743a5 : this.f65774t) {
                abstractC17743a5.f65642d.mo77501b();
            }
        }
        if ((this.f65776v && this.f65772r.f65849f == 3) || (i2 = this.f65772r.f65849f) == 2) {
            this.f65760f.f70360a.removeMessages(2);
            this.f65760f.f70360a.sendEmptyMessageAtTime(2, jUptimeMillis + 10);
        } else if (this.f65774t.length != 0 && i2 != 4) {
            this.f65760f.f70360a.removeMessages(2);
            this.f65760f.f70360a.sendEmptyMessageAtTime(2, jUptimeMillis + 1000);
        } else {
            this.f65760f.f70360a.removeMessages(2);
        }
        AbstractC19098r.m78033a();
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76724a(C17771o c17771o) {
        long jLongValue;
        boolean z;
        C18558m c18558m;
        long j;
        long j2;
        long jMo77503a;
        int i;
        boolean z2 = true;
        this.f65767m.f65745b++;
        Pair pairM76717a = m76717a(c17771o, true);
        if (pairM76717a == null) {
            AbstractC17770n0 abstractC17770n0 = this.f65772r.f65844a;
            if (abstractC17770n0.m76713c()) {
                i = 0;
            } else {
                i = abstractC17770n0.mo76705a(abstractC17770n0.m76713c() ? -1 : 0, this.f65764j, 0L).f65739c;
            }
            c18558m = new C18558m(i);
            z = true;
            jLongValue = -9223372036854775807L;
            j = -9223372036854775807L;
        } else {
            int iIntValue = ((Integer) pairM76717a.first).intValue();
            long jLongValue2 = ((Long) pairM76717a.second).longValue();
            C18558m c18558mM76759a = this.f65770p.m76759a(iIntValue, jLongValue2);
            if (c18558mM76759a.m77545a()) {
                z = true;
                jLongValue = 0;
            } else {
                jLongValue = ((Long) pairM76717a.second).longValue();
                z = c17771o.f65751c == -9223372036854775807L;
            }
            c18558m = c18558mM76759a;
            j = jLongValue2;
        }
        try {
            if (this.f65773s == null || this.f65780z > 0) {
                this.f65752A = c17771o;
            } else if (jLongValue == -9223372036854775807L) {
                m76733b(4);
                m76731a(false, true, false);
            } else {
                if (c18558m.equals(this.f65772r.f65846c)) {
                    C17778v c17778v = this.f65770p.f65838g;
                    jMo77503a = (c17778v == null || jLongValue == 0) ? jLongValue : c17778v.f65810a.mo77503a(jLongValue, this.f65771q);
                    if (AbstractC17745b.m76647b(jMo77503a) == AbstractC17745b.m76647b(this.f65772r.f65853j)) {
                        this.f65772r = this.f65772r.m76767a(c18558m, this.f65772r.f65853j, j);
                        if (z) {
                            this.f65767m.m76709a(2);
                            return;
                        }
                        return;
                    }
                } else {
                    jMo77503a = jLongValue;
                }
                C17780x c17780x = this.f65770p;
                long jM76716a = m76716a(c18558m, jMo77503a, c17780x.f65838g != c17780x.f65839h);
                if (jLongValue == jM76716a) {
                    z2 = false;
                }
                z |= z2;
                j2 = jM76716a;
                this.f65772r = this.f65772r.m76767a(c18558m, j2, j);
                if (z) {
                    return;
                }
                this.f65767m.m76709a(2);
                return;
            }
            j2 = jLongValue;
            this.f65772r = this.f65772r.m76767a(c18558m, j2, j);
            if (z) {
            }
        } catch (Throwable th) {
            this.f65772r = this.f65772r.m76767a(c18558m, jLongValue, j);
            if (z) {
                this.f65767m.m76709a(2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final long m76716a(C18558m c18558m, long j, boolean z) throws C17755g {
        m76748j();
        this.f65777w = false;
        m76733b(2);
        C17778v c17778v = this.f65770p.f65838g;
        C17778v c17778vM76755a = c17778v;
        while (c17778vM76755a != null) {
            if (c18558m.equals(c17778vM76755a.f65817h.f65825a) && c17778vM76755a.f65815f) {
                this.f65772r.f65844a.mo76704a(c17778vM76755a.f65817h.f65825a.f68499a, this.f65765k, false);
                int iM76707a = this.f65765k.m76707a(j);
                if (iM76707a == -1 || this.f65765k.f65733e.f68824b[iM76707a] == c17778vM76755a.f65817h.f65827c) {
                    this.f65770p.m76761a(c17778vM76755a);
                    break;
                }
            }
            c17778vM76755a = this.f65770p.m76755a();
        }
        if (c17778v != c17778vM76755a || z) {
            for (AbstractC17743a abstractC17743a : this.f65774t) {
                m76722a(abstractC17743a);
            }
            this.f65774t = new AbstractC17743a[0];
            c17778v = null;
        }
        if (c17778vM76755a != null) {
            m76725a(c17778v);
            if (c17778vM76755a.f65816g) {
                j = c17778vM76755a.f65810a.mo77502a(j);
                c17778vM76755a.f65810a.mo77508b(j);
            }
            m76720a(j);
            m76737c();
        } else {
            this.f65770p.m76760a(true);
            m76720a(j);
        }
        this.f65760f.f70360a.sendEmptyMessage(2);
        return j;
    }

    /* JADX INFO: renamed from: a */
    public final void m76720a(long j) {
        if (this.f65770p.m76765c()) {
            j += this.f65770p.f65838g.f65814e;
        }
        this.f65753B = j;
        this.f65766l.f65663a.m78029a(j);
        for (AbstractC17743a abstractC17743a : this.f65774t) {
            long j2 = this.f65753B;
            abstractC17743a.f65646h = false;
            abstractC17743a.f65645g = false;
            abstractC17743a.mo76636a(j2, false);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76730a(boolean z, boolean z2) {
        m76731a(true, z, z);
        this.f65767m.f65745b += this.f65780z + (z2 ? 1 : 0);
        this.f65780z = 0;
        this.f65759e.m76655a(true);
        m76733b(1);
    }

    /* JADX INFO: renamed from: a */
    public final void m76731a(boolean z, boolean z2, boolean z3) {
        C18558m c18558m;
        C18552j c18552j;
        this.f65760f.f70360a.removeMessages(2);
        this.f65777w = false;
        C19094n c19094n = this.f65766l.f65663a;
        if (c19094n.f70356b) {
            c19094n.m78029a(c19094n.mo76660b());
            c19094n.f70356b = false;
        }
        this.f65753B = 0L;
        for (AbstractC17743a abstractC17743a : this.f65774t) {
            try {
                m76722a(abstractC17743a);
            } catch (C17755g | RuntimeException e) {
                Log.e("ExoPlayerImplInternal", "Stop failed.", e);
            }
        }
        this.f65774t = new AbstractC17743a[0];
        this.f65770p.m76760a(!z2);
        m76735b(false);
        if (z2) {
            this.f65752A = null;
        }
        if (z3) {
            this.f65770p.f65835d = AbstractC17770n0.f65748a;
            Iterator it = this.f65768n.iterator();
            if (!it.hasNext()) {
                this.f65768n.clear();
                this.f65754C = 0;
            } else {
                AbstractC17458a.m76463a(it.next());
                throw null;
            }
        }
        AbstractC17770n0 abstractC17770n0 = z3 ? AbstractC17770n0.f65748a : this.f65772r.f65844a;
        Object obj = z3 ? null : this.f65772r.f65845b;
        if (z2) {
            AbstractC17770n0 abstractC17770n02 = this.f65772r.f65844a;
            if (!abstractC17770n02.m76713c()) {
                i = abstractC17770n02.mo76705a(abstractC17770n02.m76713c() ? -1 : 0, this.f65764j, 0L).f65739c;
            }
            c18558m = new C18558m(i);
        } else {
            c18558m = this.f65772r.f65846c;
        }
        long j = z2 ? -9223372036854775807L : this.f65772r.f65853j;
        long j2 = z2 ? -9223372036854775807L : this.f65772r.f65848e;
        C17782z c17782z = this.f65772r;
        this.f65772r = new C17782z(abstractC17770n0, obj, c18558m, j, j2, c17782z.f65849f, false, z3 ? C18555k0.f68495d : c17782z.f65851h, z3 ? this.f65758d : c17782z.f65852i);
        if (!z || (c18552j = this.f65773s) == null) {
            return;
        }
        c18552j.f68481a.remove(this);
        if (c18552j.f68481a.isEmpty()) {
            c18552j.f68483c = null;
            c18552j.f68484d = null;
            c18552j.f68485e = null;
        }
        this.f65773s = null;
    }

    /* JADX INFO: renamed from: a */
    public static void m76714a(C17752e0 c17752e0) {
        synchronized (c17752e0) {
        }
        try {
            c17752e0.f65667a.mo76634a(c17752e0.f65669c, c17752e0.f65670d);
        } finally {
            c17752e0.m76662a(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76722a(AbstractC17743a abstractC17743a) {
        C17751e c17751e = this.f65766l;
        if (abstractC17743a == c17751e.f65665c) {
            c17751e.f65666d = null;
            c17751e.f65665c = null;
        }
        int i = abstractC17743a.f65641c;
        if (i == 2) {
            if (i == 2) {
                abstractC17743a.f65641c = 1;
                abstractC17743a.mo76644i();
            } else {
                throw new IllegalStateException();
            }
        }
        if (abstractC17743a.f65641c == 1) {
            abstractC17743a.f65641c = 0;
            abstractC17743a.f65642d = null;
            abstractC17743a.f65643e = null;
            abstractC17743a.f65646h = false;
            abstractC17743a.mo76641f();
            return;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final void m76728a(C18947m c18947m) {
        int i;
        C17747c c17747c = this.f65759e;
        AbstractC17743a[] abstractC17743aArr = this.f65755a;
        C18945k c18945k = c18947m.f69998c;
        int i2 = c17747c.f65659f;
        if (i2 == -1) {
            int i3 = 0;
            for (int i4 = 0; i4 < abstractC17743aArr.length; i4++) {
                if (c18945k.f69994b[i4] != null) {
                    int i5 = abstractC17743aArr[i4].f65639a;
                    int i6 = AbstractC19100t.f70365a;
                    if (i5 == 0) {
                        i = 16777216;
                    } else if (i5 == 1) {
                        i = 3538944;
                    } else if (i5 == 2) {
                        i = 13107200;
                    } else {
                        if (i5 != 3 && i5 != 4) {
                            throw new IllegalStateException();
                        }
                        i = 131072;
                    }
                    i3 += i;
                }
            }
            i2 = i3;
        }
        c17747c.f65661h = i2;
        c17747c.f65654a.m77895a(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m76723a(C17767m c17767m) throws C17755g {
        long j;
        boolean zM76761a;
        long j2;
        int i;
        if (c17767m.f65734a != this.f65773s) {
            return;
        }
        C17782z c17782z = this.f65772r;
        AbstractC17770n0 abstractC17770n0 = c17782z.f65844a;
        AbstractC17770n0 abstractC17770n02 = c17767m.f65735b;
        Object obj = c17767m.f65736c;
        this.f65770p.f65835d = abstractC17770n02;
        C17782z c17782z2 = new C17782z(abstractC17770n02, obj, c17782z.f65846c, c17782z.f65847d, c17782z.f65848e, c17782z.f65849f, c17782z.f65850g, c17782z.f65851h, c17782z.f65852i);
        c17782z2.f65853j = c17782z.f65853j;
        c17782z2.f65854k = c17782z.f65854k;
        this.f65772r = c17782z2;
        int size = this.f65768n.size() - 1;
        if (size < 0) {
            Collections.sort(this.f65768n);
            int i2 = this.f65780z;
            if (i2 > 0) {
                this.f65767m.f65745b += i2;
                this.f65780z = 0;
                C17771o c17771o = this.f65752A;
                if (c17771o != null) {
                    Pair pairM76717a = m76717a(c17771o, true);
                    this.f65752A = null;
                    if (pairM76717a == null) {
                        m76733b(4);
                        m76731a(false, true, false);
                        return;
                    } else {
                        int iIntValue = ((Integer) pairM76717a.first).intValue();
                        long jLongValue = ((Long) pairM76717a.second).longValue();
                        C18558m c18558mM76759a = this.f65770p.m76759a(iIntValue, jLongValue);
                        this.f65772r = this.f65772r.m76767a(c18558mM76759a, c18558mM76759a.m77545a() ? 0L : jLongValue, jLongValue);
                        return;
                    }
                }
                if (this.f65772r.f65847d == -9223372036854775807L) {
                    if (abstractC17770n02.m76713c()) {
                        m76733b(4);
                        m76731a(false, true, false);
                        return;
                    }
                    Pair pairM76711a = abstractC17770n02.m76711a(this.f65764j, this.f65765k, abstractC17770n02.m76713c() ? -1 : 0, -9223372036854775807L, 0L);
                    int iIntValue2 = ((Integer) pairM76711a.first).intValue();
                    long jLongValue2 = ((Long) pairM76711a.second).longValue();
                    C18558m c18558mM76759a2 = this.f65770p.m76759a(iIntValue2, jLongValue2);
                    this.f65772r = this.f65772r.m76767a(c18558mM76759a2, c18558mM76759a2.m77545a() ? 0L : jLongValue2, jLongValue2);
                    return;
                }
                return;
            }
            C17782z c17782z3 = this.f65772r;
            int i3 = c17782z3.f65846c.f68499a;
            long j3 = c17782z3.f65848e;
            if (abstractC17770n0.m76713c()) {
                if (abstractC17770n02.m76713c()) {
                    return;
                }
                C18558m c18558mM76759a3 = this.f65770p.m76759a(i3, j3);
                this.f65772r = this.f65772r.m76767a(c18558mM76759a3, c18558mM76759a3.m77545a() ? 0L : j3, j3);
                return;
            }
            C17778v c17778vM76764b = this.f65770p.m76764b();
            int iMo76703a = abstractC17770n02.mo76703a(c17778vM76764b == null ? abstractC17770n0.mo76704a(i3, this.f65765k, true).f65729a : c17778vM76764b.f65811b);
            if (iMo76703a == -1) {
                int iM76715a = m76715a(i3, abstractC17770n0, abstractC17770n02);
                if (iM76715a == -1) {
                    m76733b(4);
                    m76731a(false, true, false);
                    return;
                }
                Pair pairM76711a2 = abstractC17770n02.m76711a(this.f65764j, this.f65765k, abstractC17770n02.mo76704a(iM76715a, this.f65765k, false).f65730b, -9223372036854775807L, 0L);
                int iIntValue3 = ((Integer) pairM76711a2.first).intValue();
                long jLongValue3 = ((Long) pairM76711a2.second).longValue();
                C18558m c18558mM76759a4 = this.f65770p.m76759a(iIntValue3, jLongValue3);
                abstractC17770n02.mo76704a(iIntValue3, this.f65765k, true);
                if (c17778vM76764b != null) {
                    Object obj2 = this.f65765k.f65729a;
                    C17779w c17779w = c17778vM76764b.f65817h;
                    Object obj3 = obj2;
                    j2 = jLongValue3;
                    c17778vM76764b.f65817h = new C17779w(c17779w.f65825a.m77544a(-1), c17779w.f65826b, c17779w.f65827c, c17779w.f65828d, c17779w.f65829e, c17779w.f65830f, c17779w.f65831g);
                    while (true) {
                        c17778vM76764b = c17778vM76764b.f65818i;
                        if (c17778vM76764b == null) {
                            break;
                        }
                        Object obj4 = obj3;
                        if (c17778vM76764b.f65811b.equals(obj4)) {
                            C17780x c17780x = this.f65770p;
                            C17779w c17779w2 = c17778vM76764b.f65817h;
                            c17780x.getClass();
                            c17778vM76764b.f65817h = c17780x.m76758a(c17779w2, c17779w2.f65825a.m77544a(iIntValue3));
                            i = iIntValue3;
                        } else {
                            C17779w c17779w3 = c17778vM76764b.f65817h;
                            i = iIntValue3;
                            c17778vM76764b.f65817h = new C17779w(c17779w3.f65825a.m77544a(-1), c17779w3.f65826b, c17779w3.f65827c, c17779w3.f65828d, c17779w3.f65829e, c17779w3.f65830f, c17779w3.f65831g);
                        }
                        obj3 = obj4;
                        iIntValue3 = i;
                    }
                } else {
                    j2 = jLongValue3;
                }
                long j4 = c18558mM76759a4.m77545a() ? 0L : j2;
                C17780x c17780x2 = this.f65770p;
                this.f65772r = this.f65772r.m76767a(c18558mM76759a4, m76716a(c18558mM76759a4, j4, c17780x2.f65838g != c17780x2.f65839h), j2);
                return;
            }
            if (iMo76703a != i3) {
                C17782z c17782z4 = this.f65772r;
                j = j3;
                C17782z c17782z5 = new C17782z(c17782z4.f65844a, c17782z4.f65845b, c17782z4.f65846c.m77544a(iMo76703a), c17782z4.f65847d, c17782z4.f65848e, c17782z4.f65849f, c17782z4.f65850g, c17782z4.f65851h, c17782z4.f65852i);
                c17782z5.f65853j = c17782z4.f65853j;
                c17782z5.f65854k = c17782z4.f65854k;
                this.f65772r = c17782z5;
            } else {
                j = j3;
            }
            C18558m c18558m = this.f65772r.f65846c;
            if (c18558m.m77545a()) {
                long j5 = j;
                C18558m c18558mM76759a5 = this.f65770p.m76759a(iMo76703a, j5);
                if (!c18558mM76759a5.equals(c18558m)) {
                    long j6 = c18558mM76759a5.m77545a() ? 0L : j5;
                    C17780x c17780x3 = this.f65770p;
                    this.f65772r = this.f65772r.m76767a(c18558mM76759a5, m76716a(c18558mM76759a5, j6, c17780x3.f65838g != c17780x3.f65839h), j5);
                    return;
                }
            }
            C17780x c17780x4 = this.f65770p;
            long j7 = this.f65753B;
            c17780x4.getClass();
            int i4 = c18558m.f68499a;
            C17778v c17778vM76764b2 = c17780x4.m76764b();
            int iM76710a = i4;
            C17778v c17778v = null;
            while (c17778vM76764b2 != null) {
                if (c17778v == null) {
                    C17779w c17779w4 = c17778vM76764b2.f65817h;
                    c17778vM76764b2.f65817h = c17780x4.m76758a(c17779w4, c17779w4.f65825a.m77544a(iM76710a));
                } else if (iM76710a != -1 && c17778vM76764b2.f65811b.equals(c17780x4.f65835d.mo76704a(iM76710a, c17780x4.f65832a, true).f65729a)) {
                    C17779w c17779wM76757a = c17780x4.m76757a(c17778v, j7);
                    if (c17779wM76757a == null) {
                        zM76761a = c17780x4.m76761a(c17778v);
                    } else {
                        C17779w c17779w5 = c17778vM76764b2.f65817h;
                        C17779w c17779wM76758a = c17780x4.m76758a(c17779w5, c17779w5.f65825a.m77544a(iM76710a));
                        c17778vM76764b2.f65817h = c17779wM76758a;
                        if (c17779wM76758a.f65826b != c17779wM76757a.f65826b || c17779wM76758a.f65827c != c17779wM76757a.f65827c || !c17779wM76758a.f65825a.equals(c17779wM76757a.f65825a)) {
                            zM76761a = c17780x4.m76761a(c17778v);
                        }
                    }
                    if (!zM76761a) {
                    }
                } else {
                    zM76761a = c17780x4.m76761a(c17778v);
                    if (!zM76761a) {
                        m76729a(false);
                        return;
                    }
                    return;
                }
                if (c17778vM76764b2.f65817h.f65830f) {
                    iM76710a = c17780x4.f65835d.m76710a(iM76710a, c17780x4.f65832a, c17780x4.f65833b, c17780x4.f65836e, c17780x4.f65837f);
                }
                C17778v c17778v2 = c17778vM76764b2;
                c17778vM76764b2 = c17778vM76764b2.f65818i;
                c17778v = c17778v2;
            }
            return;
        }
        AbstractC17458a.m76463a(this.f65768n.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public final int m76715a(int i, AbstractC17770n0 abstractC17770n0, AbstractC17770n0 abstractC17770n02) {
        int iMo76702a = abstractC17770n0.mo76702a();
        int iM76710a = i;
        int iMo76703a = -1;
        for (int i2 = 0; i2 < iMo76702a && iMo76703a == -1; i2++) {
            iM76710a = abstractC17770n0.m76710a(iM76710a, this.f65765k, this.f65764j, this.f65778x, this.f65779y);
            if (iM76710a == -1) {
                break;
            }
            iMo76703a = abstractC17770n02.mo76703a(abstractC17770n0.mo76704a(iM76710a, this.f65765k, true).f65729a);
        }
        return iMo76703a;
    }

    /* JADX INFO: renamed from: a */
    public final Pair m76717a(C17771o c17771o, boolean z) {
        int iM76715a;
        AbstractC17770n0 abstractC17770n0 = this.f65772r.f65844a;
        AbstractC17770n0 abstractC17770n02 = c17771o.f65749a;
        if (abstractC17770n0.m76713c()) {
            return null;
        }
        if (abstractC17770n02.m76713c()) {
            abstractC17770n02 = abstractC17770n0;
        }
        try {
            Pair pairM76711a = abstractC17770n02.m76711a(this.f65764j, this.f65765k, c17771o.f65750b, c17771o.f65751c, 0L);
            if (abstractC17770n0 == abstractC17770n02) {
                return pairM76711a;
            }
            int iMo76703a = abstractC17770n0.mo76703a(abstractC17770n02.mo76704a(((Integer) pairM76711a.first).intValue(), this.f65765k, true).f65729a);
            if (iMo76703a != -1) {
                return Pair.create(Integer.valueOf(iMo76703a), (Long) pairM76711a.second);
            }
            if (!z || (iM76715a = m76715a(((Integer) pairM76711a.first).intValue(), abstractC17770n02, abstractC17770n0)) == -1) {
                return null;
            }
            return abstractC17770n0.m76711a(this.f65764j, this.f65765k, abstractC17770n0.mo76704a(iM76715a, this.f65765k, false).f65730b, -9223372036854775807L, 0L);
        } catch (IndexOutOfBoundsException unused) {
            throw new C17777u();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76725a(C17778v c17778v) throws C17755g {
        C17778v c17778v2 = this.f65770p.f65838g;
        if (c17778v2 == null || c17778v == c17778v2) {
            return;
        }
        boolean[] zArr = new boolean[this.f65755a.length];
        int i = 0;
        int i2 = 0;
        while (true) {
            AbstractC17743a[] abstractC17743aArr = this.f65755a;
            if (i < abstractC17743aArr.length) {
                AbstractC17743a abstractC17743a = abstractC17743aArr[i];
                zArr[i] = abstractC17743a.f65641c != 0;
                if (c17778v2.f65820k.m77876a(i)) {
                    i2++;
                }
                if (zArr[i] && (!c17778v2.f65820k.m77876a(i) || (abstractC17743a.f65646h && abstractC17743a.f65642d == c17778v.f65812c[i]))) {
                    m76722a(abstractC17743a);
                }
                i++;
            } else {
                C17782z c17782z = this.f65772r;
                C17782z c17782z2 = new C17782z(c17782z.f65844a, c17782z.f65845b, c17782z.f65846c, c17782z.f65847d, c17782z.f65848e, c17782z.f65849f, c17782z.f65850g, c17778v2.f65819j, c17778v2.f65820k);
                c17782z2.f65853j = c17782z.f65853j;
                c17782z2.f65854k = c17782z.f65854k;
                this.f65772r = c17782z2;
                m76732a(zArr, i2);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76732a(boolean[] zArr, int i) throws C17755g {
        int i2;
        InterfaceC19087g interfaceC19087g;
        this.f65774t = new AbstractC17743a[i];
        C17778v c17778v = this.f65770p.f65838g;
        int i3 = 0;
        int i4 = 0;
        while (i3 < this.f65755a.length) {
            if (c17778v.f65820k.m77876a(i3)) {
                boolean z = zArr[i3];
                int i5 = i4 + 1;
                C17778v c17778v2 = this.f65770p.f65838g;
                AbstractC17743a abstractC17743a = this.f65755a[i3];
                this.f65774t[i4] = abstractC17743a;
                if (abstractC17743a.f65641c == 0) {
                    C18947m c18947m = c17778v2.f65820k;
                    C17754f0 c17754f0 = c18947m.f69997b[i3];
                    C18942h c18942h = c18947m.f69998c.f69994b[i3];
                    int length = c18942h != null ? c18942h.f69987b.length : 0;
                    C17775s[] c17775sArr = new C17775s[length];
                    for (int i6 = 0; i6 < length; i6++) {
                        c17775sArr[i6] = c18942h.f69988c[i6];
                    }
                    boolean z2 = this.f65776v && this.f65772r.f65849f == 3;
                    boolean z3 = !z && z2;
                    InterfaceC18545f0 interfaceC18545f0 = c17778v2.f65812c[i3];
                    long j = this.f65753B;
                    i2 = i3;
                    long j2 = c17778v2.f65814e;
                    if (abstractC17743a.f65641c == 0) {
                        abstractC17743a.f65640b = c17754f0;
                        abstractC17743a.f65641c = 1;
                        abstractC17743a.mo76642g();
                        if (!abstractC17743a.f65646h) {
                            abstractC17743a.f65642d = interfaceC18545f0;
                            abstractC17743a.f65645g = false;
                            abstractC17743a.f65643e = c17775sArr;
                            abstractC17743a.f65644f = j2;
                            abstractC17743a.mo76637a(c17775sArr, j2);
                            abstractC17743a.mo76636a(j, z3);
                            C17751e c17751e = this.f65766l;
                            c17751e.getClass();
                            InterfaceC19087g interfaceC19087gMo76638c = abstractC17743a.mo76638c();
                            if (interfaceC19087gMo76638c != null && interfaceC19087gMo76638c != (interfaceC19087g = c17751e.f65666d)) {
                                if (interfaceC19087g == null) {
                                    c17751e.f65666d = interfaceC19087gMo76638c;
                                    c17751e.f65665c = abstractC17743a;
                                    ((C17902a0) ((C17908d0) interfaceC19087gMo76638c).f66268T).m76872a(c17751e.f65663a.f70359e);
                                    c17751e.f65663a.m78029a(c17751e.f65666d.mo76660b());
                                    C17744a0 c17744a0Mo76658a = c17751e.f65666d.mo76658a();
                                    if (!c17744a0Mo76658a.equals(c17751e.f65663a.f70359e)) {
                                        c17751e.f65663a.mo76659a(c17744a0Mo76658a);
                                        ((C17772p) c17751e.f65664b).m76721a(c17744a0Mo76658a);
                                    }
                                } else {
                                    throw new C17755g(2, new IllegalStateException("Multiple renderer media clocks enabled."));
                                }
                            }
                            if (z2) {
                                if (abstractC17743a.f65641c == 1) {
                                    abstractC17743a.f65641c = 2;
                                    abstractC17743a.mo76643h();
                                } else {
                                    throw new IllegalStateException();
                                }
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    i2 = i3;
                }
                i4 = i5;
            } else {
                i2 = i3;
            }
            i3 = i2 + 1;
        }
    }
}
