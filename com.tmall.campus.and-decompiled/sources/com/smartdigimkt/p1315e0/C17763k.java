package com.smartdigimkt.p1315e0;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1408t0.AbstractC18946l;
import com.smartdigimkt.p1408t0.C18941g;
import com.smartdigimkt.p1408t0.C18942h;
import com.smartdigimkt.p1408t0.C18947m;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.smartdigimkt.e0.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17763k implements InterfaceC17757h {

    /* JADX INFO: renamed from: a */
    public final Object f65708a = new Object();

    /* JADX INFO: renamed from: b */
    public final AbstractC18946l f65709b;

    /* JADX INFO: renamed from: c */
    public final C18947m f65710c;

    /* JADX INFO: renamed from: d */
    public final HandlerC17759i f65711d;

    /* JADX INFO: renamed from: e */
    public final C17772p f65712e;

    /* JADX INFO: renamed from: f */
    public final Handler f65713f;

    /* JADX INFO: renamed from: g */
    public final CopyOnWriteArraySet f65714g;

    /* JADX INFO: renamed from: h */
    public final C17768m0 f65715h;

    /* JADX INFO: renamed from: i */
    public final C17766l0 f65716i;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque f65717j;

    /* JADX INFO: renamed from: k */
    public boolean f65718k;

    /* JADX INFO: renamed from: l */
    public int f65719l;

    /* JADX INFO: renamed from: m */
    public boolean f65720m;

    /* JADX INFO: renamed from: n */
    public boolean f65721n;

    /* JADX INFO: renamed from: o */
    public C17744a0 f65722o;

    /* JADX INFO: renamed from: p */
    public C17782z f65723p;

    /* JADX INFO: renamed from: q */
    public int f65724q;

    /* JADX INFO: renamed from: r */
    public int f65725r;

    /* JADX INFO: renamed from: s */
    public long f65726s;

    public C17763k(AbstractC17743a[] abstractC17743aArr, C18941g c18941g, C17747c c17747c) {
        Log.i("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [ExoPlayerLib/2.8.4] [" + AbstractC19100t.f70369e + "]");
        if (abstractC17743aArr.length <= 0) {
            throw new IllegalStateException();
        }
        this.f65709b = c18941g;
        this.f65718k = false;
        this.f65714g = new CopyOnWriteArraySet();
        C18947m c18947m = new C18947m(new C17754f0[abstractC17743aArr.length], new C18942h[abstractC17743aArr.length], null);
        this.f65710c = c18947m;
        this.f65715h = new C17768m0();
        this.f65716i = new C17766l0();
        this.f65722o = C17744a0.f65647e;
        HandlerC17759i handlerC17759i = new HandlerC17759i(this, Looper.myLooper() != null ? Looper.myLooper() : Looper.getMainLooper());
        this.f65711d = handlerC17759i;
        C18555k0 c18555k0 = C18555k0.f68495d;
        this.f65723p = new C17782z(0L, c18947m);
        this.f65717j = new ArrayDeque();
        C17772p c17772p = new C17772p(abstractC17743aArr, c18941g, c18947m, c17747c, this.f65718k, handlerC17759i, this);
        this.f65712e = c17772p;
        this.f65713f = new Handler(c17772p.f65761g.getLooper());
    }

    /* JADX INFO: renamed from: a */
    public final void m76697a(long j) {
        int iMo76666c = mo76666c();
        AbstractC17770n0 abstractC17770n0 = this.f65723p.f65844a;
        if (iMo76666c < 0 || (!abstractC17770n0.m76713c() && iMo76666c >= abstractC17770n0.mo76706b())) {
            throw new C17777u();
        }
        this.f65721n = true;
        this.f65719l++;
        if (m76700i()) {
            Log.w("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            this.f65711d.obtainMessage(0, 1, -1, this.f65723p).sendToTarget();
            return;
        }
        this.f65724q = iMo76666c;
        if (abstractC17770n0.m76713c()) {
            this.f65726s = j != -9223372036854775807L ? j : 0L;
            this.f65725r = 0;
        } else {
            long jM76646a = j == -9223372036854775807L ? abstractC17770n0.mo76705a(iMo76666c, this.f65715h, 0L).f65741e : AbstractC17745b.m76646a(j);
            Pair pairM76711a = abstractC17770n0.m76711a(this.f65715h, this.f65716i, iMo76666c, jM76646a, 0L);
            this.f65726s = AbstractC17745b.m76647b(jM76646a);
            this.f65725r = ((Integer) pairM76711a.first).intValue();
        }
        this.f65712e.f65760f.f70360a.obtainMessage(3, new C17771o(abstractC17770n0, iMo76666c, AbstractC17745b.m76646a(j))).sendToTarget();
        Iterator it = this.f65714g.iterator();
        while (it.hasNext()) {
            ((InterfaceC17748c0) it.next()).mo76653e();
        }
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: b */
    public final long mo76665b() {
        if (!m76700i()) {
            return mo76669f();
        }
        C17782z c17782z = this.f65723p;
        c17782z.f65844a.mo76704a(c17782z.f65846c.f68499a, this.f65716i, false);
        return AbstractC17745b.m76647b(this.f65723p.f65848e) + AbstractC17745b.m76647b(this.f65716i.f65732d);
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: c */
    public final int mo76666c() {
        if (m76701j()) {
            return this.f65724q;
        }
        C17782z c17782z = this.f65723p;
        return c17782z.f65844a.mo76704a(c17782z.f65846c.f68499a, this.f65716i, false).f65730b;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: d */
    public final long mo76667d() {
        if (m76701j()) {
            return this.f65726s;
        }
        long jM76647b = AbstractC17745b.m76647b(this.f65723p.f65854k);
        if (this.f65723p.f65846c.m77545a()) {
            return jM76647b;
        }
        C17782z c17782z = this.f65723p;
        c17782z.f65844a.mo76704a(c17782z.f65846c.f68499a, this.f65716i, false);
        return jM76647b + AbstractC17745b.m76647b(this.f65716i.f65732d);
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: e */
    public final AbstractC17770n0 mo76668e() {
        return this.f65723p.f65844a;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: f */
    public final long mo76669f() {
        if (m76701j()) {
            return this.f65726s;
        }
        long jM76647b = AbstractC17745b.m76647b(this.f65723p.f65853j);
        if (this.f65723p.f65846c.m77545a()) {
            return jM76647b;
        }
        C17782z c17782z = this.f65723p;
        c17782z.f65844a.mo76704a(c17782z.f65846c.f68499a, this.f65716i, false);
        return jM76647b + AbstractC17745b.m76647b(this.f65716i.f65732d);
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: g */
    public final int mo76670g() {
        if (m76700i()) {
            return this.f65723p.f65846c.f68500b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: h */
    public final long m76699h() {
        AbstractC17770n0 abstractC17770n0 = this.f65723p.f65844a;
        if (abstractC17770n0.m76713c()) {
            return -9223372036854775807L;
        }
        if (!m76700i()) {
            return AbstractC17745b.m76647b(abstractC17770n0.mo76705a(mo76666c(), this.f65715h, 0L).f65742f);
        }
        C18558m c18558m = this.f65723p.f65846c;
        abstractC17770n0.mo76704a(c18558m.f68499a, this.f65716i, false);
        C17766l0 c17766l0 = this.f65716i;
        c17766l0.f65733e.f68825c[c18558m.f68500b].getClass();
        return AbstractC17745b.m76647b(-9223372036854775807L);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m76700i() {
        return !m76701j() && this.f65723p.f65846c.m77545a();
    }

    /* JADX INFO: renamed from: j */
    public final boolean m76701j() {
        return this.f65723p.f65844a.m76713c() || this.f65719l > 0;
    }

    @Override // com.smartdigimkt.p1315e0.InterfaceC17757h
    /* JADX INFO: renamed from: a */
    public final int mo76664a() {
        if (m76700i()) {
            return this.f65723p.f65846c.f68501c;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public final C17782z m76696a(boolean z, boolean z2, int i) {
        int i2;
        if (z) {
            this.f65724q = 0;
            this.f65725r = 0;
            this.f65726s = 0L;
        } else {
            this.f65724q = mo76666c();
            if (m76701j()) {
                i2 = this.f65725r;
            } else {
                i2 = this.f65723p.f65846c.f68499a;
            }
            this.f65725r = i2;
            this.f65726s = mo76669f();
        }
        AbstractC17770n0 abstractC17770n0 = z2 ? AbstractC17770n0.f65748a : this.f65723p.f65844a;
        Object obj = z2 ? null : this.f65723p.f65845b;
        C17782z c17782z = this.f65723p;
        return new C17782z(abstractC17770n0, obj, c17782z.f65846c, c17782z.f65847d, c17782z.f65848e, i, false, z2 ? C18555k0.f68495d : c17782z.f65851h, z2 ? this.f65710c : c17782z.f65852i);
    }

    /* JADX INFO: renamed from: a */
    public final void m76698a(C17782z c17782z, boolean z, int i, int i2, boolean z2, boolean z3) {
        try {
            synchronized (this.f65708a) {
                try {
                    boolean z4 = !this.f65717j.isEmpty();
                    this.f65717j.addLast(new C17761j(c17782z, this.f65723p, this.f65714g, this.f65709b, z, i, i2, z2, this.f65718k, z3));
                    this.f65723p = c17782z;
                    if (z4) {
                        return;
                    }
                    while (!this.f65717j.isEmpty()) {
                        ((C17761j) this.f65717j.peekFirst()).m76686a();
                        this.f65717j.removeFirst();
                    }
                } finally {
                }
            }
        } catch (Throwable unused) {
        }
    }
}
