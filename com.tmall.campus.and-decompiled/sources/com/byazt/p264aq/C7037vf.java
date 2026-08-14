package com.byazt.p264aq;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.aq.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1840, 16})
public class C7037vf {

    /* JADX INFO: renamed from: a */
    public double f28551a;

    /* JADX INFO: renamed from: dt */
    public double f28552dt;

    /* JADX INFO: renamed from: fo */
    public String f28553fo;

    /* JADX INFO: renamed from: i */
    public String f28555i;

    /* JADX INFO: renamed from: t */
    public double f28557t;

    /* JADX INFO: renamed from: vf */
    public double f28558vf;

    /* JADX INFO: renamed from: w */
    public int f28559w;

    /* JADX INFO: renamed from: z */
    public String f28561z;

    /* JADX INFO: renamed from: mj */
    public int f28556mj = 0;

    /* JADX INFO: renamed from: y */
    public int f28560y = 0;

    /* JADX INFO: renamed from: g */
    public int f28554g = 0;

    public C7037vf(double d, double d2, double d3, double d4, int i, String str) {
        this.f28558vf = d;
        this.f28551a = d2;
        this.f28557t = d3;
        this.f28552dt = d4;
        this.f28555i = str;
        this.f28559w = i;
    }

    public String toString() {
        return "adnName = " + this.f28553fo + " adnRit = " + this.f28561z + ", send = " + this.f28556mj + ", fill = " + this.f28560y + ", show = " + this.f28554g + " localSsr = " + this.f28558vf + ", serviceSsr = " + this.f28557t + ", localSrr = " + this.f28551a + ", serviceSrr = " + this.f28552dt + ", opt = " + this.f28555i + ", condition = " + this.f28559w + ", compareBehaviorSsr = " + m27079dt() + ", compareBehaviorSrr = " + m27080i() + ", checkBehaviorRule = " + m27089vf();
    }

    /* JADX INFO: renamed from: vf */
    public boolean m27089vf() {
        return m27079dt();
    }

    /* JADX INFO: renamed from: dt */
    private boolean m27079dt() {
        return m27081vf(this.f28558vf, this.f28557t);
    }

    /* JADX INFO: renamed from: i */
    private boolean m27080i() {
        return m27081vf(this.f28551a, this.f28552dt);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m27081vf(double d, double d2) {
        String str = this.f28555i;
        str.hashCode();
        switch (str) {
            case "1":
                if (d > d2) {
                }
                break;
            case "2":
                if (d < d2) {
                }
                break;
            case "3":
                if (d >= d2) {
                }
                break;
            case "4":
                if (d <= d2) {
                }
                break;
            case "5":
                if (d == d2) {
                }
                break;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public double m27082a() {
        return this.f28558vf;
    }

    /* JADX INFO: renamed from: t */
    public double m27085t() {
        return this.f28551a;
    }

    /* JADX INFO: renamed from: vf */
    public void m27087vf(int i) {
        this.f28556mj = i;
    }

    /* JADX INFO: renamed from: a */
    public void m27083a(int i) {
        this.f28560y = i;
    }

    /* JADX INFO: renamed from: t */
    public void m27086t(int i) {
        this.f28554g = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m27088vf(String str) {
        this.f28553fo = str;
    }

    /* JADX INFO: renamed from: a */
    public void m27084a(String str) {
        this.f28561z = str;
    }
}
