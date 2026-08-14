package com.tmall.campus.p1499ui.util;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Shader;
import com.anythink.core.common.p157m.C4902f;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.kuaishou.weapon.p887p0.C12938bo;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: GlideCircleBorderTransform.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0015H\u0002J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0096\u0002J\b\u0010\u001d\u001a\u00020\u0005H\u0016J*\u0010\u001e\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0005H\u0014J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0012\u0010\u000e¨\u0006'"}, m86443d2 = {"Lcom/tmall/campus/ui/util/GlideCircleBorderTransform;", "Lcom/bumptech/glide/load/resource/bitmap/BitmapTransformation;", "borderWidth", "", "borderColor", "", "gap", "(FIF)V", "className", "", "kotlin.jvm.PlatformType", "mBorderPaint", "Landroid/graphics/Paint;", "getMBorderPaint", "()Landroid/graphics/Paint;", "mBorderPaint$delegate", "Lkotlin/Lazy;", "mGapPaint", "getMGapPaint", "mGapPaint$delegate", "circleCrop", "Landroid/graphics/Bitmap;", "bitmapPool", "Lcom/bumptech/glide/load/engine/bitmap_recycle/BitmapPool;", "source", "equals", "", "other", "", "hashCode", "transform", C12938bo.f54299g, "p1", C4902f.f15121X, "p3", "updateDiskCacheKey", "", "messageDigest", "Ljava/security/MessageDigest;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class GlideCircleBorderTransform extends BitmapTransformation {
    public final int borderColor;
    public final float borderWidth;
    public final String className;
    public final float gap;

    /* JADX INFO: renamed from: mBorderPaint$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mBorderPaint;

    /* JADX INFO: renamed from: mGapPaint$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy mGapPaint;

    public /* synthetic */ GlideCircleBorderTransform(float f, int i, float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, i, (i2 & 4) != 0 ? 0.0f : f2);
    }

    public GlideCircleBorderTransform(float f, int i, float f2) {
        this.borderWidth = f;
        this.borderColor = i;
        this.gap = f2;
        this.className = GlideCircleBorderTransform.class.getName();
        this.mBorderPaint = LazyKt__LazyJVMKt.lazy(new Function0<Paint>() { // from class: com.tmall.campus.ui.util.GlideCircleBorderTransform$mBorderPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Paint invoke() {
                return new Paint();
            }
        });
        this.mGapPaint = LazyKt__LazyJVMKt.lazy(new Function0<Paint>() { // from class: com.tmall.campus.ui.util.GlideCircleBorderTransform$mGapPaint$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Paint invoke() {
                return new Paint();
            }
        });
        getMGapPaint().setColor(-1);
        Paint mGapPaint = getMGapPaint();
        Paint.Style style = Paint.Style.STROKE;
        mGapPaint.setStyle(style);
        getMGapPaint().setAntiAlias(true);
        getMGapPaint().setStrokeWidth(f2);
        getMGapPaint().setDither(true);
        getMBorderPaint().setColor(i);
        getMBorderPaint().setStyle(style);
        getMBorderPaint().setAntiAlias(true);
        getMBorderPaint().setStrokeWidth(f);
        getMBorderPaint().setDither(true);
    }

    public final Paint getMBorderPaint() {
        return (Paint) this.mBorderPaint.getValue();
    }

    public final Paint getMGapPaint() {
        return (Paint) this.mGapPaint.getValue();
    }

    public final Bitmap circleCrop(BitmapPool bitmapPool, Bitmap source) {
        int iMin = Math.min(source.getWidth(), source.getHeight());
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, (source.getWidth() - iMin) / 2, (source.getHeight() - iMin) / 2, iMin, iMin);
        Bitmap bitmap = bitmapPool.get(iMin, iMin, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmap, "get(...)");
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateBitmap, tileMode, tileMode));
        paint.setAntiAlias(true);
        float f = iMin / 2.0f;
        canvas.drawCircle(f, f, f, paint);
        float f2 = 2;
        canvas.drawCircle(f, f, f - (this.borderWidth / f2), getMBorderPaint());
        canvas.drawCircle(f, f, (f - (this.borderWidth / f2)) - this.gap, getMGapPaint());
        return bitmap;
    }

    @Override // com.bumptech.glide.load.resource.bitmap.BitmapTransformation
    @Nullable
    public Bitmap transform(@NotNull BitmapPool p0, @NotNull Bitmap p1, int p2, int p3) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        return circleCrop(p0, p1);
    }

    @Override // com.bumptech.glide.load.Key
    public boolean equals(@Nullable Object other) {
        return other instanceof GlideCircleBorderTransform;
    }

    @Override // com.bumptech.glide.load.Key
    public int hashCode() {
        return this.className.hashCode();
    }

    @Override // com.bumptech.glide.load.Key
    public void updateDiskCacheKey(@NotNull MessageDigest messageDigest) {
        Intrinsics.checkNotNullParameter(messageDigest, "messageDigest");
        String className = this.className;
        Intrinsics.checkNotNullExpressionValue(className, "className");
        Charset CHARSET = Key.CHARSET;
        Intrinsics.checkNotNullExpressionValue(CHARSET, "CHARSET");
        byte[] bytes = className.getBytes(CHARSET);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
    }
}
