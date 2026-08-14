package com.tmall.campus.p1499ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CircleProgressView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0014J(\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u0007H\u0014J\u0010\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0007H\u0016J\u000e\u0010 \u001a\u00020\u00162\u0006\u0010!\u001a\u00020\rJ\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\rJ\b\u0010%\u001a\u00020\u0016H\u0002R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0012\u001a\u00020\r*\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/CircleProgressView;", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "backgroundColor", "paint", "Landroid/graphics/Paint;", "progress", "", "progressColor", "rectF", "Landroid/graphics/RectF;", "strokeWidth", C13009t.f54756q, "getDp", "(F)F", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onSizeChanged", "w", IAdInterListener.AdReqParam.HEIGHT, "oldw", "oldh", "setBackgroundColor", "color", "setProgress", "value", "setProgressColor", "setStrokeWidth", "width", "updateRectF", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CircleProgressView extends View {
    public int backgroundColor;

    @NotNull
    public final Paint paint;
    public float progress;
    public int progressColor;

    @NotNull
    public final RectF rectF;
    public float strokeWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleProgressView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CircleProgressView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public CircleProgressView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.strokeWidth = Resource.getDimens(R$dimen.dp_1_5);
        this.progressColor = Resource.INSTANCE.getColor(R$color.ct_ai_warning);
        this.backgroundColor = -7829368;
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.strokeWidth);
        paint.setStrokeCap(Paint.Cap.ROUND);
        this.paint = paint;
        this.rectF = new RectF();
    }

    public final float getDp(float f) {
        return f * getContext().getResources().getDisplayMetrics().density;
    }

    @Override // android.view.View
    public void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        updateRectF();
    }

    public final void updateRectF() {
        float f = this.strokeWidth;
        float width = getWidth() - f;
        float height = getHeight() - f;
        if (width <= f || height <= f) {
            return;
        }
        this.rectF.set(f, f, width, height);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.rectF.isEmpty()) {
            updateRectF();
        }
        this.paint.setStrokeWidth(this.strokeWidth);
        this.paint.setColor(this.backgroundColor);
        canvas.drawArc(this.rectF, 0.0f, 360.0f, false, this.paint);
        if (this.progress > 0.0f) {
            this.paint.setColor(this.progressColor);
            canvas.drawArc(this.rectF, -90.0f, (this.progress * 360.0f) / 100.0f, false, this.paint);
        }
    }

    public final void setProgress(float value) {
        this.progress = RangesKt___RangesKt.coerceIn(value, 0.0f, 100.0f);
        invalidate();
    }

    public final void setProgressColor(int color) {
        this.progressColor = color;
        invalidate();
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        this.backgroundColor = color;
        invalidate();
    }

    public final void setStrokeWidth(float width) {
        float dp = getDp(width);
        this.strokeWidth = dp;
        this.paint.setStrokeWidth(dp);
        updateRectF();
        invalidate();
    }
}
