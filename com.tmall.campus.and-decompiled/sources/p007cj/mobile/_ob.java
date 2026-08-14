package p007cj.mobile;

import java.io.Serializable;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _ob implements Serializable {

    /* JADX INFO: renamed from: _a */
    public int f2231_a;

    /* JADX INFO: renamed from: _b */
    public int f2232_b;

    /* JADX INFO: renamed from: _c */
    public int f2233_c;

    /* JADX INFO: renamed from: _d */
    public double f2234_d;

    /* JADX INFO: renamed from: _e */
    public float f2235_e;

    /* JADX INFO: renamed from: _a */
    public static _ob m1015_a(float f, float f2, float f3, double d, float f4, boolean z) {
        _ob _obVar = new _ob();
        _obVar.f2234_d = d;
        _obVar.f2235_e = f4;
        int i = (int) (f * 100.0f);
        int i2 = (int) (f2 * 100.0f);
        int i3 = (int) (f3 * 100.0f);
        if (z) {
            float fNextFloat = (C1973_a.f2662_a.nextFloat() * 60.0f) - 30.0f;
            float fAbs = 5.0f - (Math.abs(fNextFloat) / 10.0f);
            float fNextFloat2 = (fAbs * 2.0f * C1973_a.f2662_a.nextFloat()) + (-fAbs);
            float fAbs2 = (12.0f - (Math.abs(fNextFloat) / 10.0f)) - (Math.abs(fNextFloat2) / 10.0f);
            if (fAbs2 < 5.0f) {
                fAbs2 = 5.0f;
            }
            float fNextFloat3 = (C1973_a.f2662_a.nextFloat() * fAbs2) + 5.0f;
            _obVar.f2231_a = (int) (fNextFloat * 100.0f);
            _obVar.f2232_b = (int) (fNextFloat2 * 100.0f);
            _obVar.f2233_c = (int) (fNextFloat3 * 100.0f);
        } else {
            _obVar.f2231_a = i;
            _obVar.f2232_b = i2;
            _obVar.f2233_c = i3;
        }
        return _obVar;
    }
}
