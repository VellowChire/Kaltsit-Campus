package com.tmall.campus.utils;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import androidx.annotation.RequiresApi;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\t\u001a\u0004\u0018\u00010\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u0017\u001a\u0004\u0018\u00010\u00102\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\r¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001d\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006!"}, m86443d2 = {"Lcom/tmall/campus/utils/ImageUtil;", "", "", "filePath", "Lkotlin/Pair;", "", "getImageSize", "(Ljava/lang/String;)Lkotlin/Pair;", "imagePath", "getConvertImagePath", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/widget/ImageView;", "imageView", "Landroid/graphics/RectF;", "getDisplayedRectF", "(Landroid/widget/ImageView;)Landroid/graphics/RectF;", "Landroid/graphics/Bitmap;", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "imageViewWidth", "imageViewHeight", "(Landroid/graphics/Bitmap;II)Landroid/graphics/RectF;", "sourceBitmap", "cropRect", "cropImage", "(Landroid/widget/ImageView;Landroid/graphics/Bitmap;Landroid/graphics/RectF;)Landroid/graphics/Bitmap;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/net/Uri;", "imageUri", "getImageFormatFromUri", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ImageUtil {

    @NotNull
    public static final ImageUtil INSTANCE = new ImageUtil();

    @Nullable
    public final Pair<Integer, Integer> getImageSize(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(filePath, options);
        int i = options.outWidth;
        if (i == -1 || options.outHeight == -1) {
            return null;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(options.outHeight));
    }

    public final String getImageFormatFromUri(Context context, Uri imageUri) {
        ContentResolver contentResolver = context.getContentResolver();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeStream(contentResolver.openInputStream(imageUri), null, options);
            return options.outMimeType;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @RequiresApi(28)
    @Nullable
    public final String getConvertImagePath(@Nullable String imagePath) {
        if (imagePath == null || StringsKt__StringsJVMKt.isBlank(imagePath)) {
            return null;
        }
        Uri uriFromFile = Uri.fromFile(new File(imagePath));
        AppInfo appInfo = AppInfo.INSTANCE;
        Application application = appInfo.getApplication();
        Intrinsics.checkNotNull(uriFromFile);
        String imageFormatFromUri = getImageFormatFromUri(application, uriFromFile);
        if (!Intrinsics.areEqual(imageFormatFromUri, "image/heif") && !Intrinsics.areEqual(imageFormatFromUri, "image/heic")) {
            return imagePath;
        }
        try {
            ImageDecoder.Source sourceCreateSource = ImageDecoder.createSource(appInfo.getApplication().getContentResolver(), uriFromFile);
            Intrinsics.checkNotNullExpressionValue(sourceCreateSource, "createSource(...)");
            Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(sourceCreateSource);
            Intrinsics.checkNotNullExpressionValue(bitmapDecodeBitmap, "decodeBitmap(...)");
            File fileCreateTempFile = File.createTempFile("converted_", PictureMimeType.JPG, appInfo.getApplication().getCacheDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            bitmapDecodeBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            String path = Uri.fromFile(fileCreateTempFile).getPath();
            return path == null ? imagePath : path;
        } catch (Exception e) {
            e.printStackTrace();
            return imagePath;
        }
    }

    @Nullable
    public final RectF getDisplayedRectF(@NotNull ImageView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Drawable drawable = imageView.getDrawable();
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable == null) {
            return null;
        }
        float width = imageView.getWidth();
        float height = imageView.getHeight();
        Bitmap bitmap = bitmapDrawable.getBitmap();
        float width2 = bitmap.getWidth();
        float height2 = bitmap.getHeight();
        float fMin = Math.min(width / width2, height / height2);
        float f = width2 * fMin;
        float f2 = 2;
        float f3 = (width - f) / f2;
        float f4 = height2 * fMin;
        float f5 = (height - f4) / f2;
        return new RectF(f3, f5, f + f3, f4 + f5);
    }

    @Nullable
    public final RectF getDisplayedRectF(@Nullable Bitmap bitmap, int imageViewWidth, int imageViewHeight) {
        if (bitmap == null || bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return null;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f = imageViewWidth;
        float f2 = imageViewHeight;
        float fMin = Math.min(f / width, f2 / height);
        float f3 = width * fMin;
        float f4 = 2;
        float f5 = (f - f3) / f4;
        float f6 = height * fMin;
        float f7 = (f2 - f6) / f4;
        return new RectF(f5, f7, f3 + f5, f6 + f7);
    }

    @Nullable
    public final Bitmap cropImage(@NotNull ImageView imageView, @NotNull Bitmap sourceBitmap, @NotNull RectF cropRect) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
        Intrinsics.checkNotNullParameter(cropRect, "cropRect");
        try {
            float width = imageView.getWidth();
            float height = imageView.getHeight();
            float width2 = sourceBitmap.getWidth();
            float height2 = sourceBitmap.getHeight();
            float fMin = Math.min(width / width2, height / height2);
            float f = width - (width2 * fMin);
            float f2 = 2;
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((cropRect.left - (f / f2)) / fMin), 0);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((cropRect.top - ((height - (height2 * fMin)) / f2)) / fMin), 0);
            return Bitmap.createBitmap(sourceBitmap, iCoerceAtLeast, iCoerceAtLeast2, RangesKt___RangesKt.coerceAtMost((int) (cropRect.width() / fMin), sourceBitmap.getWidth() - iCoerceAtLeast), RangesKt___RangesKt.coerceAtMost((int) (cropRect.height() / fMin), sourceBitmap.getHeight() - iCoerceAtLeast2));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
