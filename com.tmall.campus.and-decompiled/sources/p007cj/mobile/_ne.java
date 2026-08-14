package p007cj.mobile;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
public final class _ne {

    /* JADX INFO: renamed from: _a */
    public final String f2101_a;

    /* JADX INFO: renamed from: _b */
    public final long f2102_b;

    /* JADX INFO: renamed from: _c */
    public final String f2103_c;

    public _ne(String str, String str2, long j) {
        this.f2101_a = str;
        this.f2102_b = j;
        this.f2103_c = str2;
    }

    public final String toString() {
        StringBuilder sbM798_a = C1597_j.m798_a(_ib.m779_a("SourceInfo{url='"), this.f2101_a, DinamicTokenizer.TokenSQ, ", length=");
        sbM798_a.append(this.f2102_b);
        sbM798_a.append(", mime='");
        sbM798_a.append(this.f2103_c);
        sbM798_a.append(DinamicTokenizer.TokenSQ);
        sbM798_a.append(DinamicTokenizer.TokenRBR);
        return sbM798_a.toString();
    }
}
