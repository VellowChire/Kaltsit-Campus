package com.byazt.p429ia;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ia.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, 50})
public final class C8228qa {

    /* JADX INFO: renamed from: a */
    public final String f35941a;

    /* JADX INFO: renamed from: dt */
    public final String f35942dt;

    /* JADX INFO: renamed from: i */
    public final String f35943i;

    /* JADX INFO: renamed from: mj */
    public final String f35944mj;

    /* JADX INFO: renamed from: t */
    public final String f35945t;

    /* JADX INFO: renamed from: vf */
    public final int f35946vf;

    /* JADX INFO: renamed from: w */
    public final String f35947w;

    /* JADX INFO: renamed from: y */
    public final String f35948y;

    /* JADX INFO: renamed from: vf */
    public static vf m37348vf() {
        return new vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C8228qa m37349vf(String str, int i) {
        return new C8228qa(str, i);
    }

    private C8228qa(String str, int i) {
        this.f35941a = null;
        this.f35945t = null;
        this.f35942dt = null;
        this.f35943i = null;
        this.f35947w = str;
        this.f35944mj = null;
        this.f35946vf = i;
        this.f35948y = null;
    }

    private C8228qa(vf vfVar) {
        this.f35941a = vfVar.f35954vf;
        this.f35945t = vfVar.f35949a;
        this.f35942dt = vfVar.f35953t;
        this.f35943i = vfVar.f35950dt;
        this.f35947w = vfVar.f35951i;
        this.f35944mj = vfVar.f35955w;
        this.f35946vf = 1;
        this.f35948y = vfVar.f35952mj;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m37350vf(C8228qa c8228qa) {
        return c8228qa == null || c8228qa.f35946vf != 1 || TextUtils.isEmpty(c8228qa.f35942dt) || TextUtils.isEmpty(c8228qa.f35943i);
    }

    public String toString() {
        return "methodName: " + this.f35942dt + ", params: " + this.f35943i + ", callbackId: " + this.f35947w + ", type: " + this.f35945t + ", version: " + this.f35941a + ", ";
    }

    /* JADX INFO: renamed from: com.byazt.ia.qa$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 888, 660})
    public static final class vf {

        /* JADX INFO: renamed from: a */
        public String f35949a;

        /* JADX INFO: renamed from: dt */
        public String f35950dt;

        /* JADX INFO: renamed from: i */
        public String f35951i;

        /* JADX INFO: renamed from: mj */
        public String f35952mj;

        /* JADX INFO: renamed from: t */
        public String f35953t;

        /* JADX INFO: renamed from: vf */
        public String f35954vf;

        /* JADX INFO: renamed from: w */
        public String f35955w;

        private vf() {
        }

        /* JADX INFO: renamed from: vf */
        public vf m37363vf(String str) {
            this.f35954vf = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m37358a(String str) {
            this.f35949a = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m37362t(String str) {
            this.f35953t = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m37359dt(String str) {
            this.f35950dt = str;
            return this;
        }

        /* JADX INFO: renamed from: i */
        public vf m37360i(String str) {
            this.f35951i = str;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public vf m37365w(String str) {
            this.f35955w = str;
            return this;
        }

        /* JADX INFO: renamed from: mj */
        public vf m37361mj(String str) {
            this.f35952mj = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public C8228qa m37364vf() {
            return new C8228qa(this);
        }
    }
}
