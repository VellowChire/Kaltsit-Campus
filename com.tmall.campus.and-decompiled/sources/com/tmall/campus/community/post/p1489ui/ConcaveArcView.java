package com.tmall.campus.community.post.p1489ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ConcaveArcView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0015R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/community/post/ui/ConcaveArcView;", "Landroid/view/View;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bottomLeftArcRect", "Landroid/graphics/RectF;", "bottomRightArcRect", "concaveCornerRadius", "", "getConcaveCornerRadius", "()F", "setConcaveCornerRadius", "(F)V", "fillPaint", "Landroid/graphics/Paint;", FileProvider.ATTR_PATH, "Landroid/graphics/Path;", "topLeftArcRect", "topRightArcRect", "onDraw", "", "canvas", "Landroid/graphics/Canvas;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ConcaveArcView extends View {

    @NotNull
    public final RectF bottomLeftArcRect;

    @NotNull
    public final RectF bottomRightArcRect;
    public float concaveCornerRadius;

    @NotNull
    public final Paint fillPaint;

    @NotNull
    public final Path path;

    @NotNull
    public final RectF topLeftArcRect;

    @NotNull
    public final RectF topRightArcRect;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConcaveArcView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConcaveArcView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConcaveArcView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.topLeftArcRect = new RectF();
        this.topRightArcRect = new RectF();
        this.bottomLeftArcRect = new RectF();
        this.bottomRightArcRect = new RectF();
        int iSafeParseColor$default = Resource.safeParseColor$default(Resource.INSTANCE, "#F4F4F4", 0, 2, null);
        this.path = new Path();
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iSafeParseColor$default);
        this.fillPaint = paint;
        this.concaveCornerRadius = Resource.getDimens(R$dimen.dp_8);
    }

    public /* synthetic */ ConcaveArcView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final float getConcaveCornerRadius() {
        return this.concaveCornerRadius;
    }

    public final void setConcaveCornerRadius(float f) {
        this.concaveCornerRadius = f;
    }

    @Override // android.view.View
    @SuppressLint({"DrawAllocation"})
    public void onDraw(@NotNull Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.path.reset();
        float width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.concaveCornerRadius, Math.min(width, height) / 4);
        float f = paddingLeft + fCoerceAtMost;
        float f2 = paddingTop + fCoerceAtMost;
        this.path.moveTo(f, f2);
        float f3 = paddingTop - fCoerceAtMost;
        this.topLeftArcRect.set(paddingLeft, f3, f, f2);
        this.path.arcTo(this.topLeftArcRect, 90.0f, 90.0f, false);
        float f4 = height + paddingTop;
        this.path.lineTo(paddingLeft, f4);
        float f5 = f4 - fCoerceAtMost;
        float f6 = 2 * fCoerceAtMost;
        float f7 = f4 + fCoerceAtMost;
        this.bottomRightArcRect.set(paddingLeft, f5, paddingLeft + f6, f7);
        this.path.arcTo(this.bottomRightArcRect, 180.0f, 90.0f, false);
        float f8 = paddingLeft + width;
        this.path.lineTo(f8 - fCoerceAtMost, f5);
        float f9 = f8 - f6;
        this.bottomLeftArcRect.set(f9, f5, f8, f7);
        this.path.arcTo(this.bottomLeftArcRect, 270.0f, 90.0f, false);
        this.path.lineTo(f8, paddingTop);
        this.topRightArcRect.set(f9, f3, f8, f2);
        this.path.arcTo(this.topRightArcRect, 0.0f, 90.0f, false);
        this.path.close();
        canvas.drawPath(this.path, this.fillPaint);
    }
}
