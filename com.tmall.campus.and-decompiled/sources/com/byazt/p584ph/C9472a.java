package com.byazt.p584ph;

import com.byazt.p537nb.InterfaceC9088cp;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p762xc.C10653ju;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ph.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 610, 63})
public class C9472a extends C10653ju {

    /* JADX INFO: renamed from: a */
    public InterfaceC9088cp f42222a;

    /* JADX INFO: renamed from: dt */
    public float f42223dt;

    /* JADX INFO: renamed from: i */
    public boolean f42224i;

    /* JADX INFO: renamed from: t */
    public float f42225t;

    /* JADX INFO: renamed from: vf */
    public JSONObject f42226vf;

    /* JADX INFO: renamed from: w */
    public int f42227w;

    public C9472a(vf vfVar) {
        super(vfVar);
        this.f42227w = 3;
        this.f42226vf = vfVar.f42232vf;
        this.f42222a = vfVar.f42228a;
        this.f42225t = vfVar.f42231t;
        this.f42223dt = vfVar.f42229dt;
        this.f42224i = vfVar.f42230i;
        this.f42227w = vfVar.f42233w;
    }

    /* JADX INFO: renamed from: gn */
    public float m45183gn() {
        return this.f42225t;
    }

    /* JADX INFO: renamed from: n */
    public float m45184n() {
        return this.f42223dt;
    }

    /* JADX INFO: renamed from: r */
    public JSONObject m45185r() {
        return this.f42226vf;
    }

    /* JADX INFO: renamed from: s */
    public InterfaceC9088cp m45186s() {
        return this.f42222a;
    }

    /* JADX INFO: renamed from: xj */
    public boolean m45187xj() {
        return this.f42224i;
    }

    /* JADX INFO: renamed from: fj */
    public int m45182fj() {
        return this.f42227w;
    }

    /* JADX INFO: renamed from: com.byazt.ph.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 610, 108})
    public static class vf extends C10653ju.vf {

        /* JADX INFO: renamed from: a */
        public InterfaceC9088cp f42228a;

        /* JADX INFO: renamed from: dt */
        public float f42229dt;

        /* JADX INFO: renamed from: i */
        public boolean f42230i;

        /* JADX INFO: renamed from: t */
        public float f42231t;

        /* JADX INFO: renamed from: vf */
        public JSONObject f42232vf;

        /* JADX INFO: renamed from: w */
        public int f42233w;

        /* JADX INFO: renamed from: i */
        public vf m45196i(JSONObject jSONObject) {
            this.f42232vf = jSONObject;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m45199vf(InterfaceC9088cp interfaceC9088cp) {
            this.f42228a = interfaceC9088cp;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m45198vf(float f) {
            this.f42231t = f;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m45194a(float f) {
            this.f42229dt = f;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m45197i(boolean z) {
            this.f42230i = z;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public vf m45201z(int i) {
            this.f42233w = i;
            return this;
        }

        @Override // com.byazt.p762xc.C10653ju.vf
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C9472a mo45200vf() {
            return new C9472a(this);
        }
    }
}
