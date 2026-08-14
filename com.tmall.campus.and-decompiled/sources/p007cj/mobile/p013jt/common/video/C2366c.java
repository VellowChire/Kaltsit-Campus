package p007cj.mobile.p013jt.common.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.TextureView;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.common.video.c */
/* JADX INFO: loaded from: classes.dex */
public final class C2366c extends TextureView {

    /* JADX INFO: renamed from: a */
    public int f3362a;

    /* JADX INFO: renamed from: b */
    public int f3363b;

    /* JADX INFO: renamed from: c */
    public int f3364c;

    public C2366c(@NonNull Context context) {
        super(context);
        m1567a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1567a() {
        setOpaque(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00e4  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        C2168a.m1335a("JTTextureView onMeasure - container: " + View.MeasureSpec.getSize(i) + "x" + View.MeasureSpec.getSize(i2) + ", video: " + this.f3362a + "x" + this.f3363b + ", displayType: " + this.f3364c);
        if (this.f3362a <= 0 || this.f3363b <= 0) {
            super.onMeasure(i, i2);
            return;
        }
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        float f = this.f3362a / this.f3363b;
        float f2 = size;
        float f3 = size2;
        float f4 = f2 / f3;
        C2168a.m1335a("measureWithVideoSize - container: " + size + "x" + size2 + ", video: " + this.f3362a + "x" + this.f3363b + ", videoRatio=" + f + ", containerRatio=" + f4 + ", scaleType=" + this.f3364c);
        int i3 = this.f3364c;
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
            size = Math.min(this.f3362a, size);
            size2 = Math.min(this.f3363b, size2);
            C2168a.m1335a("SCALE_TYPE_CENTER - 原始尺寸居中");
        } else if (i3 != 4 && i3 != 5) {
            C2168a.m1344f("Unknown scale type: " + this.f3364c);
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

    /* JADX INFO: renamed from: a */
    public final void m1568a(int i, int i2, int i3) {
        if (i == this.f3362a && i2 == this.f3363b) {
            return;
        }
        C2168a.m1336a("JTTextureView", "setSize: " + i + "x" + i2);
        this.f3362a = i;
        this.f3363b = i2;
        this.f3364c = i3;
        requestLayout();
    }

    public C2366c(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m1567a();
    }
}
