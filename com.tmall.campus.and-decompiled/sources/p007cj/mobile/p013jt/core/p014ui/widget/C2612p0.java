package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.p0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2612p0 extends ImageView {

    /* JADX INFO: renamed from: a */
    public float f4120a;

    /* JADX INFO: renamed from: b */
    public float f4121b;

    /* JADX INFO: renamed from: c */
    public int f4122c;

    /* JADX INFO: renamed from: d */
    public final boolean f4123d;

    /* JADX INFO: renamed from: e */
    public final boolean f4124e;

    /* JADX INFO: renamed from: f */
    public final boolean f4125f;

    /* JADX INFO: renamed from: g */
    public final boolean f4126g;

    /* JADX INFO: renamed from: h */
    public Path f4127h;

    /* JADX INFO: renamed from: i */
    public boolean f4128i;

    public C2612p0(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f4128i) {
            Path path = this.f4127h;
            if (path == null) {
                this.f4127h = new Path();
            } else {
                path.reset();
            }
            float f = this.f4120a;
            float f2 = this.f4122c;
            if (f > f2 && this.f4121b > f2) {
                if (this.f4123d) {
                    this.f4127h.moveTo(f2, 0.0f);
                } else {
                    this.f4127h.moveTo(0.0f, 0.0f);
                }
                if (this.f4124e) {
                    this.f4127h.lineTo(this.f4120a - this.f4122c, 0.0f);
                    Path path2 = this.f4127h;
                    float f3 = this.f4120a;
                    path2.quadTo(f3, 0.0f, f3, this.f4122c);
                } else {
                    this.f4127h.lineTo(this.f4120a, 0.0f);
                }
                if (this.f4126g) {
                    this.f4127h.lineTo(this.f4120a, this.f4121b - this.f4122c);
                    Path path3 = this.f4127h;
                    float f4 = this.f4120a;
                    float f5 = this.f4121b;
                    path3.quadTo(f4, f5, f4 - this.f4122c, f5);
                } else {
                    this.f4127h.lineTo(this.f4120a, this.f4121b);
                }
                if (this.f4125f) {
                    this.f4127h.lineTo(this.f4122c, this.f4121b);
                    Path path4 = this.f4127h;
                    float f6 = this.f4121b;
                    path4.quadTo(0.0f, f6, 0.0f, f6 - this.f4122c);
                } else {
                    this.f4127h.lineTo(0.0f, this.f4121b);
                }
                if (this.f4123d) {
                    this.f4127h.lineTo(0.0f, this.f4122c);
                    this.f4127h.quadTo(0.0f, 0.0f, this.f4122c, 0.0f);
                } else {
                    this.f4127h.lineTo(0.0f, 0.0f);
                }
                this.f4127h.close();
                this.f4128i = false;
            }
        }
        Path path5 = this.f4127h;
        if (path5 == null || path5.isEmpty()) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.clipPath(this.f4127h);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f4120a = i;
        this.f4121b = i2;
        this.f4128i = true;
    }

    public void setCornerParams(int i) {
        this.f4122c = i;
        this.f4128i = true;
        invalidate();
    }

    public C2612p0(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2612p0(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f4122c = 10;
        this.f4123d = true;
        this.f4124e = true;
        this.f4125f = true;
        this.f4126g = true;
        this.f4128i = true;
    }
}
