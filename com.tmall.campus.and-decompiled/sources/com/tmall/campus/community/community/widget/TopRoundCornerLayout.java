package com.tmall.campus.community.community.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$styleable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TopRoundCornerLayout.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/community/community/widget/TopRoundCornerLayout;", "Landroid/widget/FrameLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "clipPath", "Landroid/graphics/Path;", "cornerRadius", "", "dispatchDraw", "", "canvas", "Landroid/graphics/Canvas;", "init", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TopRoundCornerLayout extends FrameLayout {

    @NotNull
    public final Path clipPath;
    public float cornerRadius;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TopRoundCornerLayout(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopRoundCornerLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.clipPath = new Path();
        this.cornerRadius = DimensionExtensionsKt.getMargin16();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopRoundCornerLayout(@NotNull Context context, @NotNull AttributeSet attrs, int i) {
        super(context, attrs, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.clipPath = new Path();
        this.cornerRadius = DimensionExtensionsKt.getMargin16();
        init(context, attrs);
    }

    public final void init(Context context, AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R$styleable.TopRoundCornerLayout);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.cornerRadius = typedArrayObtainStyledAttributes.getDimension(R$styleable.TopRoundCornerLayout_cornerRadius, DimensionExtensionsKt.getMargin16());
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.clipPath.reset();
        this.clipPath.moveTo(0.0f, this.cornerRadius);
        Path path = this.clipPath;
        float f = 2;
        float f2 = this.cornerRadius;
        path.addArc(new RectF(0.0f, 0.0f, f * f2, f2 * f), 180.0f, 90.0f);
        this.clipPath.lineTo(getMeasuredWidth() - this.cornerRadius, 0.0f);
        this.clipPath.arcTo(new RectF(getMeasuredWidth() - (this.cornerRadius * f), 0.0f, getMeasuredWidth(), f * this.cornerRadius), 270.0f, 90.0f);
        this.clipPath.lineTo(getMeasuredWidth(), getMeasuredHeight());
        this.clipPath.lineTo(0.0f, getMeasuredHeight());
        this.clipPath.close();
        canvas.clipPath(this.clipPath);
        super.dispatchDraw(canvas);
    }
}
