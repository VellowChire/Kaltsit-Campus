package p007cj.mobile.p012fw.component.base;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public class AdvertRatioLayout extends FrameLayout {

    /* JADX INFO: renamed from: _a */
    public float f2764_a;

    /* JADX INFO: renamed from: _b */
    public float f2765_b;

    /* JADX INFO: renamed from: _c */
    public int f2766_c;

    /* JADX INFO: renamed from: _d */
    public float f2767_d;

    /* JADX INFO: renamed from: _e */
    public int f2768_e;

    /* JADX INFO: renamed from: _f */
    public int f2769_f;

    /* JADX INFO: renamed from: _g */
    public InterfaceC2071_a f2770_g;

    /* JADX INFO: renamed from: cj.mobile.fw.component.base.AdvertRatioLayout$_a */
    public interface InterfaceC2071_a {
        /* JADX INFO: renamed from: _a */
        void mo417_a(int i, int i2);
    }

    public AdvertRatioLayout(Context context) {
        this(context, null, 0);
        m1246_a();
    }

    public AdvertRatioLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        m1246_a();
    }

    public AdvertRatioLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f2764_a = -1.0f;
        this.f2765_b = -1.0f;
        this.f2766_c = 0;
        m1246_a();
    }

    /* JADX INFO: renamed from: _a */
    public final void m1246_a() {
        this.f2766_c = 1;
        this.f2767_d = 0.55f;
    }

    public float getMaxHeight() {
        return this.f2764_a;
    }

    public float getMaxWidth() {
        return this.f2765_b;
    }

    public float getRatio() {
        return this.f2767_d;
    }

    public int getRatioStandard() {
        return this.f2766_c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        InterfaceC2071_a interfaceC2071_a;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i);
        if (this.f2767_d == 0.0f && (mode == 0 || mode == Integer.MIN_VALUE)) {
            this.f2767_d = 0.55f;
        }
        float f = this.f2767_d;
        if (f <= 0.0f || !((i3 = this.f2766_c) == 1 || i3 == 2)) {
            super.onMeasure(i, i2);
            return;
        }
        if (i3 == 1) {
            float f2 = this.f2765_b;
            if (f2 > -1.0f && size2 > f2) {
                size2 = (int) f2;
            }
            if (f >= 0.0f) {
                size = (int) (size2 * f);
            }
            float f3 = this.f2764_a;
            if (f3 > -1.0f && size > f3) {
                size = (int) f3;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, 1073741824));
        } else if (i3 == 2) {
            float f4 = this.f2764_a;
            if (f4 > -1.0f && size > f4) {
                size = (int) f4;
            }
            if (f >= 0.0f) {
                size2 = (int) (size * f);
            }
            float f5 = this.f2765_b;
            if (f5 > -1.0f && size2 > f5) {
                size2 = (int) f5;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, 1073741824), View.MeasureSpec.makeMeasureSpec(size, mode));
        } else {
            float f6 = this.f2765_b;
            if (f6 > -1.0f && size2 > f6) {
                size2 = (int) f6;
            }
            float f7 = this.f2764_a;
            if (f7 > -1.0f && size > f7) {
                size = (int) f7;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(size2, mode2), View.MeasureSpec.makeMeasureSpec(size, mode));
        }
        if ((this.f2768_e != size2 || this.f2769_f != size) && (interfaceC2071_a = this.f2770_g) != null) {
            interfaceC2071_a.mo417_a(size2, size);
        }
        this.f2768_e = size2;
        this.f2769_f = size;
    }

    public void setMaxHeight(float f) {
        this.f2764_a = f;
    }

    public void setMaxWidth(float f) {
        this.f2765_b = f;
    }

    public void setRatio(float f) {
        this.f2767_d = f;
    }

    public void setRatioStandard(int i) {
        this.f2766_c = i;
    }

    public void setSizeCallback(InterfaceC2071_a interfaceC2071_a) {
        this.f2770_g = interfaceC2071_a;
    }
}
