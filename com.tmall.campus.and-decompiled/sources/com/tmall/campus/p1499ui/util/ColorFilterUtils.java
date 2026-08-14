package com.tmall.campus.p1499ui.util;

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.view.View;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ColorFilterUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/util/ColorFilterUtils;", "", "Landroid/view/View;", "view", "", "saturation", "", "colorFilterView", "(Landroid/view/View;F)V", "Landroid/graphics/Paint;", "paint", "Landroid/graphics/Paint;", "Landroid/graphics/ColorMatrix;", "colorMatrix", "Landroid/graphics/ColorMatrix;", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ColorFilterUtils {

    @NotNull
    public static final ColorFilterUtils INSTANCE = new ColorFilterUtils();

    @NotNull
    public static final Paint paint = new Paint();

    @NotNull
    public static final ColorMatrix colorMatrix = new ColorMatrix();

    public final void colorFilterView(@NotNull View view, float saturation) {
        Intrinsics.checkNotNullParameter(view, "view");
        ColorMatrix colorMatrix2 = colorMatrix;
        colorMatrix2.setSaturation(saturation);
        Paint paint2 = paint;
        paint2.setColorFilter(new ColorMatrixColorFilter(colorMatrix2));
        view.setLayerType(2, paint2);
    }
}
