package com.tmall.campus.community;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: BitmapUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/community/BitmapUtils;", "", "()V", "getBottomRoundCornerBitmap", "Landroid/graphics/Bitmap;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "resId", "", "cornerRadius", "", "getRoundCornerBitmap", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BitmapUtils {

    @NotNull
    public static final BitmapUtils INSTANCE = new BitmapUtils();

    @NotNull
    public final Bitmap getRoundCornerBitmap(@NotNull Context context, int resId, float cornerRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(context.getResources(), BitmapFactory.decodeResource(context.getResources(), resId));
        Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
        roundedBitmapDrawableCreate.setCornerRadius(cornerRadius);
        roundedBitmapDrawableCreate.setAntiAlias(true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(roundedBitmapDrawableCreate.getIntrinsicWidth(), roundedBitmapDrawableCreate.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        roundedBitmapDrawableCreate.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        roundedBitmapDrawableCreate.draw(canvas);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @NotNull
    public final Bitmap getBottomRoundCornerBitmap(@NotNull Context context, int resId, float cornerRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), resId);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        Path path = new Path();
        path.addRoundRect(new RectF(0.0f, 0.0f, bitmapDecodeResource.getWidth(), bitmapDecodeResource.getHeight()), new float[]{0.0f, 0.0f, 0.0f, 0.0f, cornerRadius, cornerRadius, cornerRadius, cornerRadius}, Path.Direction.CW);
        canvas.clipPath(path);
        canvas.drawBitmap(bitmapDecodeResource, 0.0f, 0.0f, paint);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }
}
