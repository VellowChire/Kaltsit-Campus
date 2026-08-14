package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import p007cj.mobile.p013jt.common.utils.C2325j1;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.q0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2614q0 extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final Paint f4130a;

    /* JADX INFO: renamed from: b */
    public float f4131b;

    /* JADX INFO: renamed from: c */
    public RectF f4132c;

    public C2614q0(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.f4132c == null) {
            this.f4132c = new RectF(0.0f, 0.0f, getWidth(), getHeight());
        }
        float width = getWidth();
        float height = getHeight();
        float f = this.f4131b;
        canvas.drawRoundRect(0.0f, 0.0f, width, height, f, f, this.f4130a);
    }

    public void setBgColor(String str) {
        this.f4130a.setColor(Color.parseColor(str));
        invalidate();
    }

    public void setRadius(float f) {
        this.f4131b = C2325j1.m1518a(getContext(), f);
        invalidate();
    }

    public C2614q0(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public C2614q0(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.f4130a = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.f4131b = C2325j1.m1518a(context, 6.0f);
        setWillNotDraw(false);
    }
}
