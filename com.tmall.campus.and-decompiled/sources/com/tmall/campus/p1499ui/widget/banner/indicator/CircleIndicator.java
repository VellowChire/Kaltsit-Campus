package com.tmall.campus.p1499ui.widget.banner.indicator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: CircleIndicator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J\u0018\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\tH\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/banner/indicator/CircleIndicator;", "Lcom/tmall/campus/ui/widget/banner/indicator/BaseIndicator;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defAttrStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "strokeFix", "", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "onMeasure", "widthMeasureSpec", "heightMeasureSpec", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CircleIndicator extends BaseIndicator {
    public final float strokeFix;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.strokeFix = Resource.getDimens(R$dimen.dp_0_5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.strokeFix = Resource.getDimens(R$dimen.dp_0_5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleIndicator(@NotNull Context context, @NotNull AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.strokeFix = Resource.getDimens(R$dimen.dp_0_5);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int indicatorSize = getMConfig().getIndicatorSize();
        float indicatorRadius = getMConfig().getIndicatorRadius();
        float indicatorSpan = getMConfig().getIndicatorSpan();
        if (indicatorSize <= 1) {
            return;
        }
        float f = indicatorRadius * 2;
        setMeasuredDimension((int) Math.ceil(((indicatorSize - 1) * indicatorSpan) + (indicatorSize * f)), (int) Math.ceil(f));
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int indicatorSize = getMConfig().getIndicatorSize();
        float indicatorRadius = getMConfig().getIndicatorRadius();
        float indicatorSpan = getMConfig().getIndicatorSpan();
        if (indicatorSize <= 1) {
            return;
        }
        float f = 0.0f;
        int i = 0;
        while (i < indicatorSize) {
            long selectedStrokeColor = getMConfig().getCurrentPosition() == i ? getMConfig().getSelectedStrokeColor() : getMConfig().getNormalStrokeColor();
            if (selectedStrokeColor != 0) {
                getMPaint().setColor((int) selectedStrokeColor);
                getMPaint().setStyle(Paint.Style.STROKE);
                getMPaint().setStrokeWidth(this.strokeFix);
                getMPaint().setAntiAlias(true);
                canvas.drawCircle(f + indicatorRadius, indicatorRadius, indicatorRadius - (this.strokeFix / 2.0f), getMPaint());
                getMPaint().reset();
            }
            getMPaint().setColor((int) (getMConfig().getCurrentPosition() == i ? getMConfig().getSelectedColor() : getMConfig().getNormalColor()));
            canvas.drawCircle(f + indicatorRadius, indicatorRadius, indicatorRadius, getMPaint());
            f += (2 * indicatorRadius) + indicatorSpan;
            i++;
        }
    }
}
