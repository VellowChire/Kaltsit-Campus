package p007cj.mobile;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;

/* JADX INFO: renamed from: cj.mobile._r */
/* JADX INFO: loaded from: classes.dex */
public final class C1691_r {

    /* JADX INFO: renamed from: _a */
    public List<C1522_f> f2358_a;

    /* JADX INFO: renamed from: _b */
    public String f2359_b;

    /* JADX INFO: renamed from: _c */
    public long f2360_c;

    /* JADX INFO: renamed from: _d */
    public String f2361_d;

    /* JADX INFO: renamed from: _e */
    public int f2362_e;

    /* JADX INFO: renamed from: _f */
    public String f2363_f;

    /* JADX INFO: renamed from: _g */
    public String f2364_g;

    /* JADX INFO: renamed from: _h */
    public long f2365_h;

    /* JADX INFO: renamed from: _i */
    public String f2366_i;

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("AdObject{ad=");
        sbM779_a.append(this.f2358_a);
        sbM779_a.append(", version='");
        StringBuilder sbM798_a = C1597_j.m798_a(sbM779_a, this.f2359_b, DinamicTokenizer.TokenSQ, ", process_time=");
        sbM798_a.append(this.f2360_c);
        sbM798_a.append(", reqid='");
        StringBuilder sbM798_a2 = C1597_j.m798_a(sbM798_a, this.f2361_d, DinamicTokenizer.TokenSQ, ", code=");
        sbM798_a2.append(this.f2362_e);
        sbM798_a2.append(", error_message='");
        StringBuilder sbM798_a3 = C1597_j.m798_a(C1597_j.m798_a(sbM798_a2, this.f2363_f, DinamicTokenizer.TokenSQ, ", rawData='"), this.f2364_g, DinamicTokenizer.TokenSQ, ", requestTime=");
        sbM798_a3.append(this.f2365_h);
        sbM798_a3.append(", ctl='");
        sbM798_a3.append(this.f2366_i);
        sbM798_a3.append(DinamicTokenizer.TokenSQ);
        sbM798_a3.append(DinamicTokenizer.TokenRBR);
        return sbM798_a3.toString();
    }
}
