package p007cj.mobile.p013jt.common.track.event;

import android.view.View;
import p007cj.mobile.p013jt.common.track.C2282a;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.modle.C2468g0;
import p007cj.mobile.p013jt.core.modle.C2500s;

/* JADX INFO: renamed from: cj.mobile.jt.common.track.event.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2288b extends C2282a {

    /* JADX INFO: renamed from: g */
    public int f3208g;

    /* JADX INFO: renamed from: h */
    public int f3209h;

    /* JADX INFO: renamed from: i */
    public int f3210i;

    /* JADX INFO: renamed from: j */
    public int f3211j;

    /* JADX INFO: renamed from: k */
    public int f3212k;

    /* JADX INFO: renamed from: l */
    public int f3213l;

    /* JADX INFO: renamed from: m */
    public int f3214m;

    /* JADX INFO: renamed from: n */
    public int f3215n;

    /* JADX INFO: renamed from: o */
    public int f3216o;

    /* JADX INFO: renamed from: p */
    public int f3217p;

    /* JADX INFO: renamed from: q */
    public float f3218q;

    /* JADX INFO: renamed from: r */
    public float f3219r;

    /* JADX INFO: renamed from: s */
    public float f3220s;

    public C2288b(int i, String str) {
        super(str);
        this.f3208g = -999;
        this.f3209h = -999;
        this.f3210i = -999;
        this.f3211j = -999;
        this.f3212k = -999;
        this.f3213l = -999;
        this.f3214m = -999;
        this.f3215n = -999;
        this.f3218q = -999.0f;
        this.f3219r = -999.0f;
        this.f3220s = -999.0f;
        this.f3216o = i;
    }

    @Override // p007cj.mobile.p013jt.common.track.C2282a
    /* JADX INFO: renamed from: a */
    public final void mo1454a() {
        super.mo1454a();
        this.f3187b.put("__SLD__", String.valueOf(this.f3216o));
        this.f3187b.put("_JT_CCB_", String.valueOf(this.f3217p));
        this.f3187b.put("_ABZMX_", String.valueOf(this.f3208g));
        this.f3187b.put("_ABZMY_", String.valueOf(this.f3209h));
        this.f3187b.put("_ABZCX_", String.valueOf(this.f3210i));
        this.f3187b.put("_ABZCY_", String.valueOf(this.f3211j));
        this.f3187b.put("_SBZMX_", String.valueOf(this.f3212k));
        this.f3187b.put("_SBZMY_", String.valueOf(this.f3213l));
        this.f3187b.put("_SBZCX_", String.valueOf(this.f3214m));
        this.f3187b.put("_SBZCY_", String.valueOf(this.f3215n));
        if (this.f3216o == 1) {
            this.f3187b.put("__X_MAX_ACC__", String.valueOf(this.f3218q));
            this.f3187b.put("__Y_MAX_ACC__", String.valueOf(this.f3219r));
            this.f3187b.put("__Z_MAX_ACC__", String.valueOf(this.f3220s));
        }
        this.f3187b.put("_DENSITY_", String.valueOf(C2313f1.m1485c(JuTuiAdSdk.getAppContext())));
    }

    /* JADX INFO: renamed from: b */
    public final void m1459b() {
        this.f3208g = -999;
        this.f3209h = -999;
        this.f3210i = -999;
        this.f3211j = -999;
        this.f3212k = -999;
        this.f3213l = -999;
        this.f3214m = -999;
        this.f3215n = -999;
        this.f3218q = 0.0f;
        this.f3219r = 0.0f;
        this.f3220s = 0.0f;
        this.f3216o = 3;
    }

    /* JADX INFO: renamed from: a */
    public final void m1458a(View view, C2468g0 c2468g0) {
        double d;
        double d2;
        C2500s c2500s;
        int iM1488e = C2313f1.m1488e(JuTuiAdSdk.getAppContext());
        int iM1487d = C2313f1.m1487d(JuTuiAdSdk.getAppContext());
        int iRandom = (int) ((Math.random() * 5.0d) + 0.0d);
        int[] iArr = new int[2];
        if (view != null) {
            iM1488e = view.getWidth();
            iM1487d = view.getHeight();
            view.getLocationOnScreen(iArr);
        }
        if (c2468g0 == null || (c2500s = c2468g0.f3686c) == null) {
            d = 0.5d;
            d2 = 0.5d;
        } else {
            d = c2500s.f3768q;
            d2 = c2500s.f3769r;
        }
        int i = (int) (((double) iM1488e) * d);
        this.f3212k = i;
        int i2 = (int) (((double) iM1487d) * d2);
        this.f3213l = i2;
        int i3 = i + iRandom;
        this.f3214m = i3;
        int i4 = iRandom + i2;
        this.f3215n = i4;
        int i5 = iArr[0];
        this.f3208g = i + i5;
        int i6 = iArr[1];
        this.f3209h = i2 + i6;
        this.f3210i = i5 + i3;
        this.f3211j = i6 + i4;
        this.f3189d = iM1488e;
        this.f3190e = iM1487d;
    }
}
