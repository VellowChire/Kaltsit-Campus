package com.byazt.p356et;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.et.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 581, 73})
public class C7699i {

    /* JADX INFO: renamed from: a */
    public vf f32773a;

    /* JADX INFO: renamed from: dt */
    public int f32774dt = 10;

    /* JADX INFO: renamed from: t */
    public int f32775t;

    /* JADX INFO: renamed from: vf */
    public vf f32776vf;

    /* JADX INFO: renamed from: com.byazt.et.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 581, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public long f32777a;

        /* JADX INFO: renamed from: dt */
        public vf f32778dt;

        /* JADX INFO: renamed from: t */
        public vf f32779t;

        /* JADX INFO: renamed from: vf */
        public long f32780vf;

        private vf() {
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m33356vf(long j, long j2) {
        synchronized (this) {
            try {
                vf vfVar = this.f32776vf;
                if (vfVar != null) {
                    if (j >= vfVar.f32780vf && j2 >= vfVar.f32777a) {
                        vf vfVar2 = vfVar.f32779t;
                        if (vfVar2 != null && j2 - vfVar2.f32777a < 1000) {
                            vfVar.f32780vf = j;
                            vfVar.f32777a = j2;
                            return true;
                        }
                    }
                    return false;
                }
                vf vfVarM33353vf = m33353vf();
                vfVarM33353vf.f32780vf = j;
                vfVarM33353vf.f32777a = j2;
                if (vfVar != null) {
                    vfVarM33353vf.f32779t = vfVar;
                    vfVar.f32778dt = vfVarM33353vf;
                }
                this.f32776vf = vfVarM33353vf;
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public long m33355a(long j, long j2) {
        synchronized (this) {
            try {
                vf vfVar = this.f32776vf;
                if (vfVar == null) {
                    return -1L;
                }
                vf vfVarM33354vf = m33354vf(j);
                if (vfVarM33354vf == null) {
                    return -1L;
                }
                long j3 = vfVar.f32780vf - vfVarM33354vf.f32780vf;
                long j4 = j2 - vfVarM33354vf.f32777a;
                if (j3 < 0 || j4 <= 0) {
                    return -1L;
                }
                return j3 / j4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private vf m33353vf() {
        vf vfVar;
        int i = this.f32775t;
        if (i >= this.f32774dt && (vfVar = this.f32773a) != null) {
            vf vfVar2 = vfVar.f32778dt;
            vfVar.f32778dt = null;
            this.f32773a = vfVar2;
            if (vfVar2 != null) {
                vfVar2.f32779t = null;
            }
            return vfVar;
        }
        this.f32775t = i + 1;
        return new vf();
    }

    /* JADX INFO: renamed from: vf */
    private vf m33354vf(long j) {
        vf vfVar = this.f32776vf;
        vf vfVar2 = null;
        while (vfVar != null && vfVar.f32777a > j) {
            vfVar2 = vfVar;
            vfVar = vfVar.f32779t;
        }
        return (vfVar == null || vfVar2 == null || vfVar == vfVar2 || j - vfVar.f32777a >= vfVar2.f32777a - j) ? vfVar2 : vfVar;
    }
}
