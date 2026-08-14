package p007cj.mobile;

import android.view.View;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class _oc implements Serializable {

    /* JADX INFO: renamed from: _a */
    public int f2236_a;

    /* JADX INFO: renamed from: _b */
    public int f2237_b;

    /* JADX INFO: renamed from: _c */
    public long f2238_c;

    /* JADX INFO: renamed from: _d */
    public int f2239_d;

    /* JADX INFO: renamed from: _e */
    public int f2240_e;

    /* JADX INFO: renamed from: _f */
    public long f2241_f;

    /* JADX INFO: renamed from: _g */
    public int f2242_g;

    /* JADX INFO: renamed from: _h */
    public int f2243_h;

    /* JADX INFO: renamed from: _i */
    public int f2244_i;

    /* JADX INFO: renamed from: _j */
    public int f2245_j;

    /* JADX INFO: renamed from: _k */
    public int f2246_k;

    public _oc(int i, int i2, long j) {
        this.f2236_a = i;
        this.f2237_b = i2;
        this.f2238_c = j;
    }

    public _oc(View view) {
        _mt.m978_a(this, view);
    }

    public final String toString() {
        StringBuilder sbM779_a = _ib.m779_a("TInfo{downX=");
        sbM779_a.append(this.f2236_a);
        sbM779_a.append(", downY=");
        sbM779_a.append(this.f2237_b);
        sbM779_a.append(", downTime=");
        sbM779_a.append(this.f2238_c);
        sbM779_a.append(", upX=");
        sbM779_a.append(this.f2239_d);
        sbM779_a.append(", upY=");
        sbM779_a.append(this.f2240_e);
        sbM779_a.append(", upTime=");
        sbM779_a.append(this.f2241_f);
        sbM779_a.append(", mDx=");
        sbM779_a.append(this.f2242_g);
        sbM779_a.append(", mDy=");
        sbM779_a.append(this.f2243_h);
        sbM779_a.append(", mUx=");
        sbM779_a.append(this.f2244_i);
        sbM779_a.append(", mUy=");
        sbM779_a.append(this.f2245_j);
        sbM779_a.append(DinamicTokenizer.TokenRBR);
        return sbM779_a.toString();
    }
}
