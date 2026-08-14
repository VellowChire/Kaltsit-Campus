package com.tmall.campus.scancode.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.scancode.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DividedBorderView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0018H\u0014R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/scancode/widget/DividedBorderView;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "borderPaint", "Landroid/graphics/Paint;", "borderWidth", "", "cornerRadius", "linePaint", "lineWidth", "rect", "Landroid/graphics/RectF;", "init", "", "onDraw", "canvas", "Landroid/graphics/Canvas;", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nDividedBorderView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DividedBorderView.kt\ncom/tmall/campus/scancode/widget/DividedBorderView\n+ 2 Context.kt\nandroidx/core/content/ContextKt\n*L\n1#1,73:1\n52#2,9:74\n*S KotlinDebug\n*F\n+ 1 DividedBorderView.kt\ncom/tmall/campus/scancode/widget/DividedBorderView\n*L\n36#1:74,9\n*E\n"})
public final class DividedBorderView extends FrameLayout {

    @NotNull
    public final Paint borderPaint;
    public float borderWidth;
    public float cornerRadius;

    @NotNull
    public final Paint linePaint;
    public float lineWidth;

    @NotNull
    public final RectF rect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DividedBorderView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DividedBorderView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DividedBorderView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rect = new RectF();
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(-1);
        this.borderPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setColor(-1);
        this.linePaint = paint2;
        init(context, attributeSet);
    }

    public final void init(Context context, AttributeSet attrs) {
        int[] DividedBorderView = R$styleable.DividedBorderView;
        Intrinsics.checkNotNullExpressionValue(DividedBorderView, "DividedBorderView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, DividedBorderView, 0, 0);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(set, attrs, defStyleAttr, defStyleRes)");
        this.borderWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.DividedBorderView_borderWidth, 2.0f);
        this.lineWidth = typedArrayObtainStyledAttributes.getDimension(R$styleable.DividedBorderView_lineWidth, 1.0f);
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.DividedBorderView_cornerRadius, 8.0f);
        typedArrayObtainStyledAttributes.recycle();
        this.borderPaint.setStrokeWidth(this.borderWidth);
        this.linePaint.setStrokeWidth(this.lineWidth);
        setWillNotDraw(false);
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float f = 2;
        float f2 = this.borderWidth / f;
        this.rect.set(f2, f2, getWidth() - f2, getHeight() - f2);
        RectF rectF = this.rect;
        float f3 = this.cornerRadius;
        canvas.drawRoundRect(rectF, f3, f3, this.borderPaint);
        float height = getHeight() / 3.0f;
        float height2 = (getHeight() * 2.0f) / 3.0f;
        float f4 = this.lineWidth / f;
        float f5 = f4 + 0.0f;
        canvas.drawLine(f5, height, getWidth() - f4, height, this.linePaint);
        canvas.drawLine(f5, height2, getWidth() - f4, height2, this.linePaint);
    }
}
