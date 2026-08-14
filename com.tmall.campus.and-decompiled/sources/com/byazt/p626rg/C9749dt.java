package com.byazt.p626rg;

import com.byazt.p448iu.C8441qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.rg.dt */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1354, 71})
public class C9749dt {

    /* JADX INFO: renamed from: a */
    public final char f43849a;

    /* JADX INFO: renamed from: dt */
    public final double f43850dt;

    /* JADX INFO: renamed from: i */
    public final String f43851i;

    /* JADX INFO: renamed from: t */
    public final double f43852t;

    /* JADX INFO: renamed from: vf */
    public final List<C8441qa> f43853vf;

    /* JADX INFO: renamed from: w */
    public final String f43854w;

    /* JADX INFO: renamed from: vf */
    public static int m46984vf(char c, String str, String str2) {
        return (((c * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    public C9749dt(List<C8441qa> list, char c, double d, double d2, String str, String str2) {
        this.f43853vf = list;
        this.f43849a = c;
        this.f43852t = d;
        this.f43850dt = d2;
        this.f43851i = str;
        this.f43854w = str2;
    }

    /* JADX INFO: renamed from: vf */
    public List<C8441qa> m46986vf() {
        return this.f43853vf;
    }

    /* JADX INFO: renamed from: a */
    public double m46985a() {
        return this.f43850dt;
    }

    public int hashCode() {
        return m46984vf(this.f43849a, this.f43854w, this.f43851i);
    }
}
