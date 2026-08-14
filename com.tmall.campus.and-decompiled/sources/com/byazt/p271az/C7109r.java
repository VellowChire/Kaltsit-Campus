package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p649se.AbstractC9902l;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.az.r */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 474})
public class C7109r {

    /* JADX INFO: renamed from: a */
    public int f29499a;

    /* JADX INFO: renamed from: dt */
    public double f29500dt;

    /* JADX INFO: renamed from: i */
    public boolean f29501i;

    /* JADX INFO: renamed from: t */
    public int f29502t;

    /* JADX INFO: renamed from: vf */
    public String f29503vf;

    /* JADX INFO: renamed from: w */
    public String f29504w;

    /* JADX INFO: renamed from: vf */
    public String m28759vf() {
        return this.f29503vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m28762vf(String str) {
        this.f29503vf = str;
    }

    /* JADX INFO: renamed from: a */
    public int m28752a() {
        return this.f29499a;
    }

    /* JADX INFO: renamed from: vf */
    public void m28761vf(int i) {
        this.f29499a = i;
    }

    /* JADX INFO: renamed from: t */
    public int m28758t() {
        return this.f29502t;
    }

    /* JADX INFO: renamed from: a */
    public void m28753a(int i) {
        this.f29502t = i;
    }

    /* JADX INFO: renamed from: dt */
    public double m28755dt() {
        return this.f29500dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m28760vf(double d) {
        this.f29500dt = d;
    }

    /* JADX INFO: renamed from: i */
    public boolean m28756i() {
        return !TextUtils.isEmpty(this.f29503vf) && this.f29499a > 0 && this.f29502t > 0;
    }

    /* JADX INFO: renamed from: w */
    public boolean m28764w() {
        return this.f29501i;
    }

    /* JADX INFO: renamed from: vf */
    public void m28763vf(boolean z) {
        this.f29501i = z;
    }

    /* JADX INFO: renamed from: mj */
    public String m28757mj() {
        return this.f29504w;
    }

    /* JADX INFO: renamed from: a */
    public void m28754a(String str) {
        this.f29504w = str;
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC9902l m28751vf(C7109r c7109r) {
        if (c7109r == null || !c7109r.m28756i()) {
            return null;
        }
        return new vf(c7109r.m28758t(), c7109r.m28752a(), c7109r.m28759vf(), c7109r.m28755dt());
    }

    /* JADX INFO: renamed from: vf */
    public static final AbstractC9902l m28750vf(int i, int i2, String str, double d) {
        return new vf(i, i2, str, d);
    }

    /* JADX INFO: renamed from: com.byazt.az.r$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 315, 2496})
    public static final class vf extends AbstractC9902l {

        /* JADX INFO: renamed from: a */
        public int f29505a;

        /* JADX INFO: renamed from: dt */
        public double f29506dt;

        /* JADX INFO: renamed from: t */
        public String f29507t;

        /* JADX INFO: renamed from: vf */
        public int f29508vf;

        public vf(int i, int i2, String str, double d) {
            this.f29508vf = i;
            this.f29505a = i2;
            this.f29507t = str;
            this.f29506dt = d;
        }

        @Override // com.byazt.p649se.AbstractC9902l
        public int getHeight() {
            return this.f29508vf;
        }

        @Override // com.byazt.p649se.AbstractC9902l
        public int getWidth() {
            return this.f29505a;
        }

        @Override // com.byazt.p649se.AbstractC9902l
        public String getImageUrl() {
            return this.f29507t;
        }

        @Override // com.byazt.p649se.AbstractC9902l
        public double getDuration() {
            return this.f29506dt;
        }

        @Override // com.byazt.p649se.AbstractC9902l
        public boolean isValid() {
            String str;
            return this.f29508vf > 0 && this.f29505a > 0 && (str = this.f29507t) != null && str.length() > 0;
        }
    }
}
