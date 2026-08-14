package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17756g0;
import com.smartdigimkt.p1408t0.C18942h;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.r0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18536b implements InterfaceC18556l, InterfaceC18554k {

    /* JADX INFO: renamed from: a */
    public final InterfaceC18556l f68380a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18554k f68381b;

    /* JADX INFO: renamed from: c */
    public C18534a[] f68382c = new C18534a[0];

    /* JADX INFO: renamed from: d */
    public long f68383d = 0;

    /* JADX INFO: renamed from: e */
    public final long f68384e;

    public C18536b(C18550i c18550i, long j) {
        this.f68380a = c18550i;
        this.f68384e = j;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final void mo77506a(InterfaceC18554k interfaceC18554k, long j) {
        this.f68381b = interfaceC18554k;
        this.f68380a.mo77506a(this, j);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: b */
    public final void mo77508b(long j) {
        this.f68380a.mo77508b(j);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: c */
    public final boolean mo77510c(long j) {
        return this.f68380a.mo77510c(j);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: d */
    public final void mo77512d(long j) {
        this.f68380a.mo77512d(j);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: e */
    public final void mo77513e() {
        this.f68380a.mo77513e();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: b */
    public final long mo77507b() {
        long jMo77507b = this.f68380a.mo77507b();
        if (jMo77507b != Long.MIN_VALUE) {
            long j = this.f68384e;
            if (j == Long.MIN_VALUE || jMo77507b < j) {
                return jMo77507b;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: c */
    public final long mo77509c() {
        long j = this.f68383d;
        if (j != -9223372036854775807L) {
            this.f68383d = -9223372036854775807L;
            long jMo77509c = mo77509c();
            return jMo77509c != -9223372036854775807L ? jMo77509c : j;
        }
        long jMo77509c2 = this.f68380a.mo77509c();
        if (jMo77509c2 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        if (jMo77509c2 < 0) {
            throw new IllegalStateException();
        }
        long j2 = this.f68384e;
        if (j2 == Long.MIN_VALUE || jMo77509c2 <= j2) {
            return jMo77509c2;
        }
        throw new IllegalStateException();
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: d */
    public final long mo77511d() {
        long jMo77511d = this.f68380a.mo77511d();
        if (jMo77511d != Long.MIN_VALUE) {
            long j = this.f68384e;
            if (j == Long.MIN_VALUE || jMo77511d < j) {
                return jMo77511d;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final C18555k0 mo77505a() {
        return this.f68380a.mo77505a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r3 > r5) goto L18;
     */
    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77504a(C18942h[] c18942hArr, boolean[] zArr, InterfaceC18545f0[] interfaceC18545f0Arr, boolean[] zArr2, long j) {
        this.f68382c = new C18534a[interfaceC18545f0Arr.length];
        InterfaceC18545f0[] interfaceC18545f0Arr2 = new InterfaceC18545f0[interfaceC18545f0Arr.length];
        int i = 0;
        while (true) {
            InterfaceC18545f0 interfaceC18545f0 = null;
            if (i >= interfaceC18545f0Arr.length) {
                break;
            }
            C18534a[] c18534aArr = this.f68382c;
            C18534a c18534a = (C18534a) interfaceC18545f0Arr[i];
            c18534aArr[i] = c18534a;
            if (c18534a != null) {
                interfaceC18545f0 = c18534a.f68374a;
            }
            interfaceC18545f0Arr2[i] = interfaceC18545f0;
            i++;
        }
        long jMo77504a = this.f68380a.mo77504a(c18942hArr, zArr, interfaceC18545f0Arr2, zArr2, j);
        this.f68383d = -9223372036854775807L;
        if (jMo77504a != j) {
            if (jMo77504a >= 0) {
                long j2 = this.f68384e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        for (int i2 = 0; i2 < interfaceC18545f0Arr.length; i2++) {
            InterfaceC18545f0 interfaceC18545f02 = interfaceC18545f0Arr2[i2];
            if (interfaceC18545f02 == null) {
                this.f68382c[i2] = null;
            } else if (interfaceC18545f0Arr[i2] == null || this.f68382c[i2].f68374a != interfaceC18545f02) {
                this.f68382c[i2] = new C18534a(this, interfaceC18545f02);
            }
            interfaceC18545f0Arr[i2] = this.f68382c[i2];
        }
        return jMo77504a;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18554k
    /* JADX INFO: renamed from: b */
    public final void mo76734b(InterfaceC18556l interfaceC18556l) {
        this.f68381b.mo76734b(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0031, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo77502a(long j) {
        this.f68383d = -9223372036854775807L;
        for (C18534a c18534a : this.f68382c) {
            if (c18534a != null) {
                c18534a.f68375b = false;
            }
        }
        long jMo77502a = this.f68380a.mo77502a(j);
        if (jMo77502a != j) {
            if (jMo77502a >= 0) {
                long j2 = this.f68384e;
                if (j2 != Long.MIN_VALUE) {
                }
            }
            throw new IllegalStateException();
        }
        return jMo77502a;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18554k
    /* JADX INFO: renamed from: a */
    public final void mo76727a(InterfaceC18556l interfaceC18556l) {
        this.f68381b.mo76727a(this);
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18556l
    /* JADX INFO: renamed from: a */
    public final long mo77503a(long j, C17756g0 c17756g0) {
        if (j == 0) {
            return 0L;
        }
        long j2 = c17756g0.f65681a;
        int i = AbstractC19100t.f70365a;
        long jMax = Math.max(0L, Math.min(j2, j));
        long j3 = c17756g0.f65682b;
        long j4 = this.f68384e;
        long jMax2 = Math.max(0L, Math.min(j3, j4 == Long.MIN_VALUE ? LongCompanionObject.MAX_VALUE : j4 - j));
        if (jMax != c17756g0.f65681a || jMax2 != c17756g0.f65682b) {
            c17756g0 = new C17756g0(jMax, jMax2);
        }
        return this.f68380a.mo77503a(j, c17756g0);
    }
}
