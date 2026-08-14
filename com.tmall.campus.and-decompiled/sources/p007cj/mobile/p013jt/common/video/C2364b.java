package p007cj.mobile.p013jt.common.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.b */
/* JADX INFO: loaded from: classes.dex */
public final class C2364b extends SurfaceView {

    /* JADX INFO: renamed from: a */
    public int f3358a;

    /* JADX INFO: renamed from: b */
    public int f3359b;

    /* JADX INFO: renamed from: c */
    public int f3360c;

    public C2364b(Context context) {
        super(context);
        m1566a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1566a() {
        getHolder().setFormat(-3);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4  */
    @Override // android.view.SurfaceView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        C2168a.m1335a("JTSurfaceView onMeasure - container: " + View.MeasureSpec.getSize(i) + "x" + View.MeasureSpec.getSize(i2) + ", video: " + this.f3358a + "x" + this.f3359b + ", displayType: " + this.f3360c);
        if (this.f3358a <= 0 || this.f3359b <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.f3358a / this.f3359b;
        float f2 = size;
        float f3 = size2;
        float f4 = f2 / f3;
        C2168a.m1335a("measureWithVideoSize - container: " + size + "x" + size2 + ", video: " + this.f3358a + "x" + this.f3359b + ", videoRatio=" + f + ", containerRatio=" + f4 + ", scaleType=" + this.f3360c);
        int i3 = this.f3360c;
        if (i3 == 0) {
            C2168a.m1335a("SCALE_TYPE_FIT_XY - 拉伸填满");
        } else if (i3 == 1) {
            if (f > f4) {
                size2 = (int) (f2 / f);
            } else {
                size = (int) (f3 * f);
            }
            C2168a.m1335a("SCALE_TYPE_FIT_CENTER/START/END - 完整显示");
        } else if (i3 == 2) {
            if (f > f4) {
                size2 = (int) (f2 / f);
            } else {
                size = (int) (f3 * f);
            }
            C2168a.m1335a("SCALE_TYPE_CENTER_CROP - 填满裁剪");
        } else if (i3 == 3) {
            size = Math.min(this.f3358a, size);
            size2 = Math.min(this.f3359b, size2);
            C2168a.m1335a("SCALE_TYPE_CENTER - 原始尺寸居中");
        } else if (i3 != 4 && i3 != 5) {
            C2168a.m1344f("Unknown scale type: " + this.f3360c);
        }
        C2168a.m1335a("Final measured size: " + size + "x" + size2);
        setMeasuredDimension(size, size2);
    }

    @Override // android.view.View
    public void setRotation(float f) {
        if (getRotation() != f) {
            super.setRotation(f);
            requestLayout();
        }
    }

    public void setSurfaceCallback(SurfaceHolder.Callback callback) {
        getHolder().addCallback(callback);
    }

    public C2364b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m1566a();
    }
}
