package com.smartdigimkt.p1395r0;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import com.smartdigimkt.p1315e0.C17756g0;
import com.smartdigimkt.p1315e0.C17767m;
import com.smartdigimkt.p1315e0.C17772p;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1346j0.C18098i;
import com.smartdigimkt.p1346j0.InterfaceC18093d;
import com.smartdigimkt.p1346j0.InterfaceC18094e;
import com.smartdigimkt.p1346j0.InterfaceC18100k;
import com.smartdigimkt.p1408t0.C18942h;
import com.smartdigimkt.p1414u0.C18973a0;
import com.smartdigimkt.p1414u0.C18985k;
import com.smartdigimkt.p1414u0.C18986l;
import com.smartdigimkt.p1414u0.HandlerC18997w;
import com.smartdigimkt.p1414u0.InterfaceC18974b;
import com.smartdigimkt.p1414u0.InterfaceC18983i;
import com.smartdigimkt.p1414u0.InterfaceC18996v;
import com.smartdigimkt.p1414u0.InterfaceC18998x;
import com.smartdigimkt.p1420v0.AbstractC19088h;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19084d;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.r0.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C18550i implements InterfaceC18556l, InterfaceC18094e, InterfaceC18996v, InterfaceC18998x, InterfaceC18541d0 {

    /* JADX INFO: renamed from: B */
    public boolean[] f68441B;

    /* JADX INFO: renamed from: C */
    public boolean[] f68442C;

    /* JADX INFO: renamed from: D */
    public boolean[] f68443D;

    /* JADX INFO: renamed from: E */
    public boolean f68444E;

    /* JADX INFO: renamed from: G */
    public long f68446G;

    /* JADX INFO: renamed from: I */
    public boolean f68448I;

    /* JADX INFO: renamed from: J */
    public int f68449J;

    /* JADX INFO: renamed from: K */
    public boolean f68450K;

    /* JADX INFO: renamed from: L */
    public boolean f68451L;

    /* JADX INFO: renamed from: a */
    public final Uri f68452a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC18983i f68453b;

    /* JADX INFO: renamed from: c */
    public final int f68454c;

    /* JADX INFO: renamed from: d */
    public final C18569x f68455d;

    /* JADX INFO: renamed from: e */
    public final C18552j f68456e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC18974b f68457f;

    /* JADX INFO: renamed from: g */
    public final String f68458g;

    /* JADX INFO: renamed from: h */
    public final long f68459h;

    /* JADX INFO: renamed from: j */
    public final C18546g f68461j;

    /* JADX INFO: renamed from: o */
    public InterfaceC18554k f68466o;

    /* JADX INFO: renamed from: p */
    public InterfaceC18100k f68467p;

    /* JADX INFO: renamed from: s */
    public boolean f68470s;

    /* JADX INFO: renamed from: t */
    public boolean f68471t;

    /* JADX INFO: renamed from: u */
    public int f68472u;

    /* JADX INFO: renamed from: v */
    public boolean f68473v;

    /* JADX INFO: renamed from: w */
    public boolean f68474w;

    /* JADX INFO: renamed from: x */
    public boolean f68475x;

    /* JADX INFO: renamed from: y */
    public int f68476y;

    /* JADX INFO: renamed from: z */
    public C18555k0 f68477z;

    /* JADX INFO: renamed from: i */
    public final C18973a0 f68460i = new C18973a0();

    /* JADX INFO: renamed from: k */
    public final C19084d f68462k = new C19084d();

    /* JADX INFO: renamed from: l */
    public final RunnableC18540d f68463l = new RunnableC18540d(this);

    /* JADX INFO: renamed from: m */
    public final RunnableC18542e f68464m = new RunnableC18542e(this);

    /* JADX INFO: renamed from: n */
    public final Handler f68465n = new Handler();

    /* JADX INFO: renamed from: r */
    public int[] f68469r = new int[0];

    /* JADX INFO: renamed from: q */
    public C18543e0[] f68468q = new C18543e0[0];

    /* JADX INFO: renamed from: H */
    public long f68447H = -9223372036854775807L;

    /* JADX INFO: renamed from: F */
    public long f68445F = -1;

    /* JADX INFO: renamed from: A */
    public long f68440A = -9223372036854775807L;

    public C18550i(Uri uri, InterfaceC18983i interfaceC18983i, InterfaceC18093d[] interfaceC18093dArr, int i, C18569x c18569x, C18552j c18552j, C18986l c18986l, String str, int i2) {
        this.f68452a = uri;
        this.f68453b = interfaceC18983i;
        this.f68454c = i;
        this.f68455d = c18569x;
        this.f68456e = c18552j;
        this.f68457f = c18986l;
        this.f68458g = str;
        this.f68459h = i2;
        this.f68461j = new C18546g(interfaceC18093dArr, this);
        this.f68472u = i == -1 ? 3 : i;
        if (c18569x.f68522b == null) {
            throw new IllegalStateException();
        }
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18560o(c18569x, c18568w.f68520b));
        }
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final void mo77506a(InterfaceC18554k interfaceC18554k, long j) {
        this.f68466o = interfaceC18554k;
        C19084d c19084d = this.f68462k;
        synchronized (c19084d) {
            if (!c19084d.f70330a) {
                c19084d.f70330a = true;
                c19084d.notifyAll();
            }
        }
        m77541g();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: b */
    public final void mo77508b(long j) {
        long jM77515a;
        int i;
        int length = this.f68468q.length;
        for (int i2 = 0; i2 < length; i2++) {
            C18543e0 c18543e0 = this.f68468q[i2];
            boolean z = this.f68441B[i2];
            C18537b0 c18537b0 = c18543e0.f68411c;
            synchronized (c18537b0) {
                try {
                    int i3 = c18537b0.f68393i;
                    jM77515a = -1;
                    if (i3 != 0) {
                        long[] jArr = c18537b0.f68390f;
                        int i4 = c18537b0.f68395k;
                        if (j >= jArr[i4]) {
                            int iM77514a = c18537b0.m77514a(i4, (!z || (i = c18537b0.f68396l) == i3) ? i3 : i + 1, j, false);
                            if (iM77514a != -1) {
                                jM77515a = c18537b0.m77515a(iM77514a);
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c18543e0.m77526a(jM77515a);
        }
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: c */
    public final boolean mo77510c(long j) {
        boolean z = false;
        if (this.f68450K || this.f68448I || (this.f68471t && this.f68476y == 0)) {
            return false;
        }
        C19084d c19084d = this.f68462k;
        synchronized (c19084d) {
            if (!c19084d.f70330a) {
                c19084d.f70330a = true;
                c19084d.notifyAll();
                z = true;
            }
        }
        if (this.f68460i.f70068b != null) {
            return z;
        }
        m77541g();
        return true;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: d */
    public final void mo77512d(long j) {
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: e */
    public final void mo77513e() throws IOException {
        C18973a0 c18973a0 = this.f68460i;
        int i = this.f68472u;
        IOException iOException = c18973a0.f70069c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC18997w handlerC18997w = c18973a0.f70068b;
        if (handlerC18997w != null) {
            if (i == Integer.MIN_VALUE) {
                i = handlerC18997w.f70135a;
            }
            IOException iOException2 = handlerC18997w.f70139e;
            if (iOException2 != null && handlerC18997w.f70140f > i) {
                throw iOException2;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m77540f() {
        int i = 0;
        for (C18543e0 c18543e0 : this.f68468q) {
            C18537b0 c18537b0 = c18543e0.f68411c;
            i += c18537b0.f68394j + c18537b0.f68393i;
        }
        return i;
    }

    /* JADX INFO: renamed from: g */
    public final void m77541g() {
        C18544f c18544f = new C18544f(this, this.f68452a, this.f68453b, this.f68461j, this.f68462k);
        if (this.f68471t) {
            long j = this.f68447H;
            if (j == -9223372036854775807L) {
                throw new IllegalStateException();
            }
            long j2 = this.f68440A;
            if (j2 != -9223372036854775807L && j >= j2) {
                this.f68450K = true;
                this.f68447H = -9223372036854775807L;
                return;
            }
            long j3 = this.f68467p.mo77180a(j).f67124a.f67130b;
            long j4 = this.f68447H;
            c18544f.f68424e.f67123a = j3;
            c18544f.f68427h = j4;
            c18544f.f68426g = true;
            this.f68447H = -9223372036854775807L;
        }
        this.f68449J = m77540f();
        C18973a0 c18973a0 = this.f68460i;
        int i = this.f68472u;
        c18973a0.getClass();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException();
        }
        c18973a0.f70069c = null;
        HandlerC18997w handlerC18997w = new HandlerC18997w(c18973a0, looperMyLooper, c18544f, this, i, SystemClock.elapsedRealtime());
        if (c18973a0.f70068b != null) {
            throw new IllegalStateException();
        }
        c18973a0.f70068b = handlerC18997w;
        handlerC18997w.f70139e = null;
        c18973a0.f70067a.execute(handlerC18997w);
        C18569x c18569x = this.f68455d;
        long j5 = c18544f.f68427h;
        long j6 = this.f68440A;
        C18570y c18570y = new C18570y();
        c18569x.m77547a(j5);
        c18569x.m77547a(j6);
        C18571z c18571z = new C18571z();
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18562q(c18569x, c18568w.f68520b, c18570y, c18571z));
        }
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: d */
    public final long mo77511d() {
        long jMin;
        if (this.f68450K) {
            return Long.MIN_VALUE;
        }
        long j = this.f68447H;
        if (j != -9223372036854775807L) {
            return j;
        }
        int i = 0;
        if (this.f68444E) {
            int length = this.f68468q.length;
            jMin = LongCompanionObject.MAX_VALUE;
            while (i < length) {
                if (this.f68442C[i]) {
                    jMin = Math.min(jMin, this.f68468q[i].m77530b());
                }
                i++;
            }
        } else {
            C18543e0[] c18543e0Arr = this.f68468q;
            int length2 = c18543e0Arr.length;
            long jMax = Long.MIN_VALUE;
            while (i < length2) {
                jMax = Math.max(jMax, c18543e0Arr[i].m77530b());
                i++;
            }
            jMin = jMax;
        }
        return jMin == Long.MIN_VALUE ? this.f68446G : jMin;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final C18555k0 mo77505a() {
        return this.f68477z;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77504a(C18942h[] c18942hArr, boolean[] zArr, InterfaceC18545f0[] interfaceC18545f0Arr, boolean[] zArr2, long j) {
        C18942h c18942h;
        if (this.f68471t) {
            int i = this.f68476y;
            int i2 = 0;
            for (int i3 = 0; i3 < c18942hArr.length; i3++) {
                InterfaceC18545f0 interfaceC18545f0 = interfaceC18545f0Arr[i3];
                if (interfaceC18545f0 != null && (c18942hArr[i3] == null || !zArr[i3])) {
                    int i4 = ((C18548h) interfaceC18545f0).f68438a;
                    boolean[] zArr3 = this.f68441B;
                    if (zArr3[i4]) {
                        this.f68476y--;
                        zArr3[i4] = false;
                        interfaceC18545f0Arr[i3] = null;
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            boolean z = !this.f68473v ? j == 0 : i != 0;
            for (int i5 = 0; i5 < c18942hArr.length; i5++) {
                if (interfaceC18545f0Arr[i5] == null && (c18942h = c18942hArr[i5]) != null) {
                    int[] iArr = c18942h.f69987b;
                    if (iArr.length == 1) {
                        if (iArr[0] == 0) {
                            C18555k0 c18555k0 = this.f68477z;
                            C18551i0 c18551i0 = c18942h.f69986a;
                            int i6 = 0;
                            while (true) {
                                if (i6 >= c18555k0.f68496a) {
                                    i6 = -1;
                                    break;
                                }
                                if (c18555k0.f68497b[i6] == c18551i0) {
                                    break;
                                }
                                i6++;
                            }
                            boolean[] zArr4 = this.f68441B;
                            if (!zArr4[i6]) {
                                this.f68476y++;
                                zArr4[i6] = true;
                                interfaceC18545f0Arr[i5] = new C18548h(this, i6);
                                zArr2[i5] = true;
                                if (z) {
                                    continue;
                                } else {
                                    C18543e0 c18543e0 = this.f68468q[i6];
                                    C18537b0 c18537b0 = c18543e0.f68411c;
                                    synchronized (c18537b0) {
                                        c18537b0.f68396l = 0;
                                    }
                                    c18543e0.f68415g = c18543e0.f68414f;
                                    if (c18543e0.m77522a(j, true) == -1) {
                                        C18537b0 c18537b02 = c18543e0.f68411c;
                                        z = c18537b02.f68394j + c18537b02.f68396l != 0;
                                    }
                                }
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        throw new IllegalStateException();
                    }
                }
            }
            if (this.f68476y == 0) {
                this.f68448I = false;
                this.f68474w = false;
                if (this.f68460i.f70068b != null) {
                    for (C18543e0 c18543e02 : this.f68468q) {
                        c18543e02.m77524a();
                    }
                    this.f68460i.f70068b.m77903a(false);
                } else {
                    C18543e0[] c18543e0Arr = this.f68468q;
                    int length = c18543e0Arr.length;
                    while (i2 < length) {
                        c18543e0Arr[i2].m77532d();
                        i2++;
                    }
                }
            } else if (z) {
                j = mo77502a(j);
                while (i2 < interfaceC18545f0Arr.length) {
                    if (interfaceC18545f0Arr[i2] != null) {
                        zArr2[i2] = true;
                    }
                    i2++;
                }
            }
            this.f68473v = true;
            return j;
        }
        throw new IllegalStateException();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: c */
    public final long mo77509c() {
        if (!this.f68475x) {
            C18569x c18569x = this.f68455d;
            if (c18569x.f68522b != null) {
                for (C18568w c18568w : c18569x.f68523c) {
                    C18569x.m77546a(c18568w.f68519a, new RunnableC18566u(c18569x, c18568w.f68520b));
                }
                this.f68475x = true;
            } else {
                throw new IllegalStateException();
            }
        }
        if (!this.f68474w) {
            return -9223372036854775807L;
        }
        if (!this.f68450K && m77540f() <= this.f68449J) {
            return -9223372036854775807L;
        }
        this.f68474w = false;
        return this.f68446G;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: b */
    public final long mo77507b() {
        if (this.f68476y == 0) {
            return Long.MIN_VALUE;
        }
        return mo77511d();
    }

    /* JADX INFO: renamed from: b */
    public final void m77538b(int i) {
        if (this.f68448I && this.f68442C[i] && !this.f68468q[i].f68411c.m77518a()) {
            this.f68447H = 0L;
            this.f68448I = false;
            this.f68474w = true;
            this.f68446G = 0L;
            this.f68449J = 0;
            for (C18543e0 c18543e0 : this.f68468q) {
                c18543e0.m77532d();
            }
            this.f68466o.mo76727a(this);
        }
    }

    /* JADX INFO: renamed from: c */
    public final C18543e0 m77539c(int i) {
        int length = this.f68468q.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f68469r[i2] == i) {
                return this.f68468q[i2];
            }
        }
        C18543e0 c18543e0 = new C18543e0(this.f68457f);
        c18543e0.f68419k = this;
        int i3 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.f68469r, i3);
        this.f68469r = iArrCopyOf;
        iArrCopyOf[length] = i;
        C18543e0[] c18543e0Arr = (C18543e0[]) Arrays.copyOf(this.f68468q, i3);
        this.f68468q = c18543e0Arr;
        c18543e0Arr[length] = c18543e0;
        return c18543e0;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final long mo77502a(long j) {
        if (!this.f68467p.mo77181a()) {
            j = 0;
        }
        this.f68446G = j;
        this.f68474w = false;
        if (this.f68447H == -9223372036854775807L) {
            int length = this.f68468q.length;
            for (int i = 0; i < length; i++) {
                C18543e0 c18543e0 = this.f68468q[i];
                C18537b0 c18537b0 = c18543e0.f68411c;
                synchronized (c18537b0) {
                    c18537b0.f68396l = 0;
                }
                c18543e0.f68415g = c18543e0.f68414f;
                if (c18543e0.m77522a(j, false) != -1 || (!this.f68442C[i] && this.f68444E)) {
                }
            }
            return j;
        }
        this.f68448I = false;
        this.f68447H = j;
        this.f68450K = false;
        HandlerC18997w handlerC18997w = this.f68460i.f70068b;
        if (handlerC18997w != null) {
            handlerC18997w.m77903a(false);
        } else {
            for (C18543e0 c18543e02 : this.f68468q) {
                c18543e02.m77532d();
            }
        }
        return j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0072, code lost:
    
        if (java.lang.Math.abs(r7 - r18) <= java.lang.Math.abs(r9 - r18)) goto L31;
     */
    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77503a(long j, C17756g0 c17756g0) {
        if (!this.f68467p.mo77181a()) {
            return 0L;
        }
        C18098i c18098iMo77180a = this.f68467p.mo77180a(j);
        long j2 = c18098iMo77180a.f67124a.f67129a;
        long j3 = c18098iMo77180a.f67125b.f67129a;
        int i = AbstractC19100t.f70365a;
        if (C17756g0.f65679c.equals(c17756g0)) {
            return j;
        }
        long j4 = c17756g0.f65681a;
        long j5 = j - j4;
        if (((j4 ^ j) & (j ^ j5)) < 0) {
            j5 = Long.MIN_VALUE;
        }
        long j6 = c17756g0.f65682b;
        long j7 = j + j6;
        if (((j6 ^ j7) & (j ^ j7)) < 0) {
            j7 = LongCompanionObject.MAX_VALUE;
        }
        boolean z = false;
        boolean z2 = j5 <= j2 && j2 <= j7;
        if (j5 <= j3 && j3 <= j7) {
            z = true;
        }
        if (!z2 || !z) {
            if (!z2) {
                if (!z) {
                    return j5;
                }
                return j3;
            }
            return j2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77535a(int i) {
        if (this.f68443D[i]) {
            return;
        }
        C17775s c17775s = this.f68477z.f68497b[i].f68479b[0];
        C18569x c18569x = this.f68455d;
        String str = c17775s.f65788f;
        ArrayList arrayList = AbstractC19088h.f70338a;
        if (!TextUtils.isEmpty(str) && !"audio".equals(AbstractC19088h.m78004b(str)) && !"video".equals(AbstractC19088h.m78004b(str)) && !"text".equals(AbstractC19088h.m78004b(str)) && !"application/cea-608".equals(str) && !"application/cea-708".equals(str) && !"application/x-mp4-cea-608".equals(str) && !"application/x-subrip".equals(str) && !"application/ttml+xml".equals(str) && !"application/x-quicktime-tx3g".equals(str) && !"application/x-mp4-vtt".equals(str) && !"application/x-rawcc".equals(str) && !"application/vobsub".equals(str) && !"application/pgs".equals(str) && !"application/dvbsubs".equals(str) && !"application/id3".equals(str) && !"application/x-emsg".equals(str) && !"application/x-scte35".equals(str) && !"application/x-camera-motion".equals(str)) {
            ArrayList arrayList2 = AbstractC19088h.f70338a;
            if (arrayList2.size() > 0) {
                arrayList2.get(0).getClass();
                throw new ClassCastException();
            }
        }
        c18569x.m77547a(this.f68446G);
        C18571z c18571z = new C18571z();
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18567v(c18569x, c18568w.f68520b, c18571z));
        }
        this.f68443D[i] = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m77536a(C18544f c18544f, long j, long j2) {
        if (this.f68440A == -9223372036854775807L) {
            long jMax = Long.MIN_VALUE;
            for (C18543e0 c18543e0 : this.f68468q) {
                jMax = Math.max(jMax, c18543e0.m77530b());
            }
            long j3 = jMax == Long.MIN_VALUE ? 0L : 10000 + jMax;
            this.f68440A = j3;
            C18552j c18552j = this.f68456e;
            boolean zMo77181a = this.f68467p.mo77181a();
            if (j3 == -9223372036854775807L) {
                j3 = c18552j.f68493m;
            }
            if (c18552j.f68493m != j3 || c18552j.f68494n != zMo77181a) {
                c18552j.f68493m = j3;
                c18552j.f68494n = zMo77181a;
                C18547g0 c18547g0 = new C18547g0(j3, zMo77181a, c18552j.f68492l);
                c18552j.f68484d = c18547g0;
                c18552j.f68485e = null;
                Iterator it = c18552j.f68481a.iterator();
                while (it.hasNext()) {
                    ((C17772p) ((InterfaceC18559n) it.next())).f65760f.f70360a.obtainMessage(8, new C17767m(c18552j, c18547g0, null)).sendToTarget();
                }
            }
        }
        C18569x c18569x = this.f68455d;
        C18985k c18985k = c18544f.f68428i;
        long j4 = c18544f.f68427h;
        long j5 = this.f68440A;
        C18570y c18570y = new C18570y();
        c18569x.m77547a(j4);
        c18569x.m77547a(j5);
        C18571z c18571z = new C18571z();
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18563r(c18569x, c18568w.f68520b, c18570y, c18571z));
        }
        if (this.f68445F == -1) {
            this.f68445F = c18544f.f68429j;
        }
        this.f68450K = true;
        this.f68466o.mo76727a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m77537a(C18544f c18544f, long j, long j2, boolean z) {
        C18569x c18569x = this.f68455d;
        C18985k c18985k = c18544f.f68428i;
        long j3 = c18544f.f68427h;
        long j4 = this.f68440A;
        C18570y c18570y = new C18570y();
        c18569x.m77547a(j3);
        c18569x.m77547a(j4);
        C18571z c18571z = new C18571z();
        for (C18568w c18568w : c18569x.f68523c) {
            C18569x.m77546a(c18568w.f68519a, new RunnableC18564s(c18569x, c18568w.f68520b, c18570y, c18571z));
        }
        if (z) {
            return;
        }
        if (this.f68445F == -1) {
            this.f68445F = c18544f.f68429j;
        }
        for (C18543e0 c18543e0 : this.f68468q) {
            c18543e0.m77532d();
        }
        if (this.f68476y > 0) {
            this.f68466o.mo76727a(this);
        }
    }
}
