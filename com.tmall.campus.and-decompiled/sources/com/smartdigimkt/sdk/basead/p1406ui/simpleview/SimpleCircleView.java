package com.smartdigimkt.sdk.basead.p1406ui.simpleview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1360l2.RunnableC18185b;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleCircleView extends View {

    /* JADX INFO: renamed from: a */
    public final Paint f69826a;

    /* JADX INFO: renamed from: b */
    public ValueAnimator f69827b;

    public SimpleCircleView(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69827b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float width = getWidth() / 2;
        float height = getHeight() / 2;
        canvas.drawCircle(width, height, Math.min(width, height), this.f69826a);
    }

    public SimpleCircleView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SimpleCircleView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.f69826a = paint;
        paint.setColor(1711276032);
        paint.setAntiAlias(true);
        post(new RunnableC18185b(this));
    }
}
