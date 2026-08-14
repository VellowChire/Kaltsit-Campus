package com.tmall.campus.course.beautify;

import android.graphics.drawable.GradientDrawable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: DrawableUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/course/beautify/DrawableUtils;", "", "", "fillColor", "strokeWidthPx", "strokeColor", "", "cornerRadiusPx", "Landroid/graphics/drawable/GradientDrawable;", "createShapeDrawable", "(IIIF)Landroid/graphics/drawable/GradientDrawable;", "<init>", "()V", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class DrawableUtils {

    @NotNull
    public static final DrawableUtils INSTANCE = new DrawableUtils();

    @NotNull
    public final GradientDrawable createShapeDrawable(int fillColor, int strokeWidthPx, int strokeColor, float cornerRadiusPx) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(fillColor);
        gradientDrawable.setStroke(strokeWidthPx, strokeColor);
        gradientDrawable.setCornerRadius(cornerRadiusPx);
        return gradientDrawable;
    }
}
