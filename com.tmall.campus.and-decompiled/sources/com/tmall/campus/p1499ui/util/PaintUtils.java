package com.tmall.campus.p1499ui.util;

import android.graphics.Paint;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt__MathJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PaintUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, m86443d2 = {"Lcom/tmall/campus/ui/util/PaintUtils;", "", "()V", "getTheTextNeedWidth", "", "thePaint", "Landroid/graphics/Paint;", "text", "", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPaintUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PaintUtils.kt\ncom/tmall/campus/ui/util/PaintUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,20:1\n1#2:21\n*E\n"})
public final class PaintUtils {

    @NotNull
    public static final PaintUtils INSTANCE = new PaintUtils();

    public final int getTheTextNeedWidth(@Nullable Paint thePaint, @Nullable String text) {
        if (thePaint == null || text == null) {
            throw new IllegalArgumentException("Paint and text arguments cannot be null".toString());
        }
        float[] fArr = new float[text.length()];
        thePaint.getTextWidths(text, fArr);
        return MathKt__MathJVMKt.roundToInt(ArraysKt___ArraysKt.sum(fArr));
    }
}
