package p007cj.mobile;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class _lx {
    /* JADX INFO: renamed from: _a */
    public static _i6 m917_a(C1522_f c1522_f, int i, int i2) {
        double d;
        double d2;
        int i3;
        boolean z;
        if (c1522_f == null) {
            return null;
        }
        _i6 _i6Var = new _i6();
        int iM651_o = c1522_f.m651_o();
        int iM643_g = c1522_f.m643_g();
        int i4 = i2;
        double d3 = i4;
        double d4 = i;
        double d5 = d3 / d4;
        double d6 = c1522_f.f887_S;
        if (d5 > 1.0d) {
            double d7 = ((double) iM643_g) / ((double) iM651_o);
            double d8 = d5 - d7;
            if (d8 > d6) {
                d = d4 * d7;
                i4 = (int) d;
                i3 = i;
                z = true;
            } else {
                if (d8 < (-d6)) {
                    d2 = d3 / d7;
                    i3 = (int) d2;
                    z = true;
                }
                i3 = -1;
                z = false;
                i4 = -1;
            }
        } else {
            double d9 = ((double) iM651_o) / ((double) iM643_g);
            double d10 = (d4 / d3) - d9;
            if (d10 > d6) {
                d2 = d3 * d9;
                i3 = (int) d2;
                z = true;
            } else {
                if (d10 < (-d6)) {
                    d = d4 / d9;
                    i4 = (int) d;
                    i3 = i;
                    z = true;
                }
                i3 = -1;
                z = false;
                i4 = -1;
            }
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i3, i4);
        layoutParams.gravity = 17;
        _i6Var.f1378_b = z;
        _i6Var.f1377_a = layoutParams;
        return _i6Var;
    }

    /* JADX INFO: renamed from: _a */
    public static boolean m918_a(View view, float f) {
        Rect rect = new Rect();
        if (view == null || !view.getGlobalVisibleRect(rect)) {
            return false;
        }
        return ((float) (rect.height() * rect.width())) >= ((float) (view.getHeight() * view.getWidth())) * f;
    }
}
