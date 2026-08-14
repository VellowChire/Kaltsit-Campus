package com.smartdigimkt.p1315e0;

import android.util.Log;
import com.smartdigimkt.p1395r0.C18536b;
import com.smartdigimkt.p1395r0.C18538c;
import com.smartdigimkt.p1395r0.C18550i;
import com.smartdigimkt.p1395r0.C18552j;
import com.smartdigimkt.p1395r0.C18555k0;
import com.smartdigimkt.p1395r0.C18558m;
import com.smartdigimkt.p1395r0.C18569x;
import com.smartdigimkt.p1395r0.InterfaceC18545f0;
import com.smartdigimkt.p1395r0.InterfaceC18556l;
import com.smartdigimkt.p1408t0.AbstractC18946l;
import com.smartdigimkt.p1408t0.C18942h;
import com.smartdigimkt.p1408t0.C18945k;
import com.smartdigimkt.p1408t0.C18947m;
import com.smartdigimkt.p1414u0.C18986l;

/* JADX INFO: renamed from: com.smartdigimkt.e0.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17778v {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18556l f65810a;

    /* JADX INFO: renamed from: b */
    public final Object f65811b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC18545f0[] f65812c;

    /* JADX INFO: renamed from: d */
    public final boolean[] f65813d;

    /* JADX INFO: renamed from: e */
    public long f65814e;

    /* JADX INFO: renamed from: f */
    public boolean f65815f;

    /* JADX INFO: renamed from: g */
    public boolean f65816g;

    /* JADX INFO: renamed from: h */
    public C17779w f65817h;

    /* JADX INFO: renamed from: i */
    public C17778v f65818i;

    /* JADX INFO: renamed from: j */
    public C18555k0 f65819j;

    /* JADX INFO: renamed from: k */
    public C18947m f65820k;

    /* JADX INFO: renamed from: l */
    public final AbstractC17743a[] f65821l;

    /* JADX INFO: renamed from: m */
    public final AbstractC18946l f65822m;

    /* JADX INFO: renamed from: n */
    public final C18552j f65823n;

    /* JADX INFO: renamed from: o */
    public C18947m f65824o;

    public C17778v(AbstractC17743a[] abstractC17743aArr, long j, AbstractC18946l abstractC18946l, C18986l c18986l, C18552j c18552j, Object obj, C17779w c17779w) {
        this.f65821l = abstractC17743aArr;
        this.f65814e = j - c17779w.f65826b;
        this.f65822m = abstractC18946l;
        this.f65823n = c18552j;
        obj.getClass();
        this.f65811b = obj;
        this.f65817h = c17779w;
        this.f65812c = new InterfaceC18545f0[abstractC17743aArr.length];
        this.f65813d = new boolean[abstractC17743aArr.length];
        C18558m c18558m = c17779w.f65825a;
        c18552j.getClass();
        if (c18558m.f68499a != 0) {
            throw new IllegalArgumentException();
        }
        C18550i c18550i = new C18550i(c18552j.f68486f, c18552j.f68487g.mo77893a(), c18552j.f68488h.mo77187a(), c18552j.f68489i, new C18569x(c18552j.f68482b.f68523c, c18558m), c18552j, c18986l, c18552j.f68490j, c18552j.f68491k);
        long j2 = c17779w.f65827c;
        this.f65810a = j2 != Long.MIN_VALUE ? new C18536b(c18550i, j2) : c18550i;
    }

    /* JADX INFO: renamed from: a */
    public final long m76751a(long j, boolean z, boolean[] zArr) {
        int i = 0;
        int i2 = 0;
        while (true) {
            C18947m c18947m = this.f65820k;
            boolean z2 = true;
            if (i2 >= c18947m.f69996a) {
                break;
            }
            boolean[] zArr2 = this.f65813d;
            if (z || !c18947m.m77877a(this.f65824o, i2)) {
                z2 = false;
            }
            zArr2[i2] = z2;
            i2++;
        }
        InterfaceC18545f0[] interfaceC18545f0Arr = this.f65812c;
        int i3 = 0;
        while (true) {
            AbstractC17743a[] abstractC17743aArr = this.f65821l;
            if (i3 >= abstractC17743aArr.length) {
                break;
            }
            if (abstractC17743aArr[i3].f65639a == 5) {
                interfaceC18545f0Arr[i3] = null;
            }
            i3++;
        }
        m76753a(this.f65820k);
        C18945k c18945k = this.f65820k.f69998c;
        long jMo77504a = this.f65810a.mo77504a((C18942h[]) c18945k.f69994b.clone(), this.f65813d, this.f65812c, zArr, j);
        InterfaceC18545f0[] interfaceC18545f0Arr2 = this.f65812c;
        int i4 = 0;
        while (true) {
            AbstractC17743a[] abstractC17743aArr2 = this.f65821l;
            if (i4 >= abstractC17743aArr2.length) {
                break;
            }
            if (abstractC17743aArr2[i4].f65639a == 5 && this.f65820k.m77876a(i4)) {
                interfaceC18545f0Arr2[i4] = new C18538c();
            }
            i4++;
        }
        this.f65816g = false;
        while (true) {
            InterfaceC18545f0[] interfaceC18545f0Arr3 = this.f65812c;
            if (i >= interfaceC18545f0Arr3.length) {
                return jMo77504a;
            }
            if (interfaceC18545f0Arr3[i] != null) {
                if (!this.f65820k.m77876a(i)) {
                    throw new IllegalStateException();
                }
                if (this.f65821l[i].f65639a != 5) {
                    this.f65816g = true;
                }
            } else if (c18945k.f69994b[i] != null) {
                throw new IllegalStateException();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76754b() {
        C18947m c18947mMo77875a = this.f65822m.mo77875a(this.f65821l, this.f65819j);
        C18947m c18947m = this.f65824o;
        if (c18947m != null && c18947m.f69998c.f69993a == c18947mMo77875a.f69998c.f69993a) {
            for (int i = 0; i < c18947mMo77875a.f69998c.f69993a; i++) {
                if (c18947mMo77875a.m77877a(c18947m, i)) {
                }
            }
            return false;
        }
        this.f65820k = c18947mMo77875a;
        for (C18942h c18942h : (C18942h[]) c18947mMo77875a.f69998c.f69994b.clone()) {
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m76752a() {
        m76753a(null);
        try {
            if (this.f65817h.f65827c != Long.MIN_VALUE) {
                this.f65823n.m77543a(((C18536b) this.f65810a).f68380a);
            } else {
                this.f65823n.m77543a(this.f65810a);
            }
        } catch (RuntimeException e) {
            Log.e("MediaPeriodHolder", "Period release failed.", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m76753a(C18947m c18947m) {
        C18947m c18947m2 = this.f65824o;
        if (c18947m2 != null) {
            for (int i = 0; i < c18947m2.f69996a; i++) {
                c18947m2.m77876a(i);
                C18942h c18942h = c18947m2.f69998c.f69994b[i];
            }
        }
        this.f65824o = c18947m;
        if (c18947m != null) {
            for (int i2 = 0; i2 < c18947m.f69996a; i2++) {
                c18947m.m77876a(i2);
                C18942h c18942h2 = c18947m.f69998c.f69994b[i2];
            }
        }
    }
}
