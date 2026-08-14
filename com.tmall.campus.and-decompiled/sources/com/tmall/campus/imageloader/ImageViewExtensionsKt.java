package com.tmall.campus.imageloader;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.integration.webp.decoder.WebpDrawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.CircleCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.BaseRequestOptions;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.taobao.android.dinamicx.expression.ExepressionEvaluation.DXDataParserVideoControlConfig;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.logger.Logger;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ImageViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001ab\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u001ab\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u001ab\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0015\u001a\u00020\n2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u001ab\u0010\u0004\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00162\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012\u001aj\u0010\u0017\u001a\u00020\u0005*\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\n2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0018\u001a\u00020\u0001H\u0007\u001ab\u0010\u0019\u001a\u00020\u0005*\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00162\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\n2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0012¨\u0006\u001a"}, m86443d2 = {"isSafeDrawableForPlaceholder", "", "drawable", "Landroid/graphics/drawable/Drawable;", MUSEvent.ON_LOAD, "", "Landroid/widget/ImageView;", "url", "Lcom/bumptech/glide/load/model/GlideUrl;", "placeHolderId", "", "width", "height", "isCircle", "roundingRadius", "scaleType", "Lcom/bumptech/glide/load/resource/bitmap/BitmapTransformation;", "listener", "Lcom/bumptech/glide/request/RequestListener;", FileSchemeHandler.SCHEME, "Ljava/io/File;", "resourceId", "", "loadTabResource", DXDataParserVideoControlConfig.LOOP_PLAY, "loadWithAppContext", "campus_imageloader_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nImageViewExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageViewExtensions.kt\ncom/tmall/campus/imageloader/ImageViewExtensionsKt\n+ 2 ColorDrawable.kt\nandroidx/core/graphics/drawable/ColorDrawableKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,372:1\n27#2:373\n27#2:375\n27#2:376\n1#3:374\n*S KotlinDebug\n*F\n+ 1 ImageViewExtensions.kt\ncom/tmall/campus/imageloader/ImageViewExtensionsKt\n*L\n58#1:373\n107#1:375\n154#1:376\n*E\n"})
public final class ImageViewExtensionsKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.bumptech.glide.RequestBuilder] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.bumptech.glide.request.BaseRequestOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final void load(@NotNull ImageView imageView, @NotNull GlideUrl url, int i, int i2, int i3, boolean z, int i4, @Nullable BitmapTransformation bitmapTransformation, @Nullable RequestListener<Drawable> requestListener) {
        ?? Override;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = imageView.getContext();
        while ((context instanceof ContextWrapper) && !(context instanceof Activity)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null) {
            Logger.INSTANCE.warn("ImageLoader", "extensions", 1, false, "invalid context: " + context);
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load((Object) url);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (i > 0) {
            RequestBuilder requestBuilderPlaceholder = requestBuilderLoad.placeholder(i);
            Intrinsics.checkNotNull(requestBuilderPlaceholder);
            Override = requestBuilderPlaceholder;
        } else {
            RequestBuilder requestBuilderPlaceholder2 = requestBuilderLoad.placeholder(new ColorDrawable(-1973791));
            Intrinsics.checkNotNull(requestBuilderPlaceholder2);
            Override = requestBuilderPlaceholder2;
        }
        RequestBuilder requestBuilderListener = requestListener != null ? Override.listener(requestListener) : null;
        if (requestBuilderListener != null) {
            Override = requestBuilderListener;
        }
        if (i2 > 0 && i3 > 0) {
            Override = Override.override(i2, i3);
            Intrinsics.checkNotNullExpressionValue(Override, "override(...)");
        }
        BaseRequestOptions baseRequestOptionsTransform = bitmapTransformation != null ? (RequestBuilder) ((RequestBuilder) Override).transform(bitmapTransformation) : null;
        if (baseRequestOptionsTransform == null) {
            baseRequestOptionsTransform = (RequestBuilder) Override;
        }
        if (z) {
            baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
            Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
        } else if (i4 > 0) {
            baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new RoundedCorners(i4));
            Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
        }
        ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.bumptech.glide.request.BaseRequestOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.bumptech.glide.RequestBuilder] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void load(@NotNull ImageView imageView, @NotNull String url, int i, int i2, int i3, boolean z, int i4, @Nullable BitmapTransformation bitmapTransformation, @Nullable RequestListener<Drawable> requestListener) {
        ?? Override;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Context element = imageView.getContext();
        while ((element instanceof ContextWrapper) && !(element instanceof Activity)) {
            element = ((ContextWrapper) element).getBaseContext();
        }
        Activity activity = element instanceof Activity ? (Activity) element : null;
        if (activity == null) {
            Logger.INSTANCE.warn("ImageLoader", "extensions", 1, false, "invalid context: " + element);
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(StringsKt__StringsKt.trim((CharSequence) url).toString());
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (i > 0) {
            RequestBuilder requestBuilderPlaceholder = requestBuilderLoad.placeholder(i);
            Intrinsics.checkNotNull(requestBuilderPlaceholder);
            Override = requestBuilderPlaceholder;
        } else {
            RequestBuilder requestBuilderPlaceholder2 = requestBuilderLoad.placeholder(new ColorDrawable(-1973791));
            Intrinsics.checkNotNull(requestBuilderPlaceholder2);
            Override = requestBuilderPlaceholder2;
        }
        RequestBuilder requestBuilderListener = requestListener != null ? Override.listener(requestListener) : null;
        if (requestBuilderListener != null) {
            Override = requestBuilderListener;
        }
        if (i2 > 0 && i3 > 0) {
            Override = Override.override(i2, i3);
            Intrinsics.checkNotNullExpressionValue(Override, "override(...)");
        }
        BaseRequestOptions baseRequestOptionsTransform = bitmapTransformation != null ? (RequestBuilder) ((RequestBuilder) Override).transform(bitmapTransformation) : null;
        if (baseRequestOptionsTransform == null) {
            baseRequestOptionsTransform = (RequestBuilder) Override;
        }
        if (z) {
            baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
            Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
        }
        if (i4 > 0) {
            if (bitmapTransformation instanceof CenterCrop) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                RequestBuilder requestBuilderTransform = ((RequestBuilder) baseRequestOptionsTransform).transform(new GlideRoundTransform(element, i4));
                Intrinsics.checkNotNullExpressionValue(requestBuilderTransform, "transform(...)");
                baseRequestOptionsTransform = requestBuilderTransform;
            } else {
                RequestBuilder requestBuilderTransform2 = ((RequestBuilder) baseRequestOptionsTransform).transform(new RoundedCorners(i4));
                Intrinsics.checkNotNull(requestBuilderTransform2);
                baseRequestOptionsTransform = requestBuilderTransform2;
            }
        }
        ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v11, types: [com.bumptech.glide.request.BaseRequestOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.bumptech.glide.RequestBuilder] */
    /* JADX WARN: Type inference failed for: r4v8, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public static final void load(@NotNull ImageView imageView, int i, int i2, int i3, int i4, boolean z, int i5, @Nullable BitmapTransformation bitmapTransformation, @Nullable RequestListener<Drawable> requestListener) {
        ?? Override;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Context context = imageView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                activity = null;
            }
            if (activity != null) {
                RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(Integer.valueOf(i));
                Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
                if (i2 > 0) {
                    RequestBuilder requestBuilderPlaceholder = requestBuilderLoad.placeholder(i2);
                    Intrinsics.checkNotNull(requestBuilderPlaceholder);
                    Override = requestBuilderPlaceholder;
                } else {
                    RequestBuilder requestBuilderPlaceholder2 = requestBuilderLoad.placeholder(new ColorDrawable(-1973791));
                    Intrinsics.checkNotNull(requestBuilderPlaceholder2);
                    Override = requestBuilderPlaceholder2;
                }
                RequestBuilder requestBuilderListener = requestListener != null ? Override.listener(requestListener) : null;
                if (requestBuilderListener != null) {
                    Override = requestBuilderListener;
                }
                if (i3 > 0 && i4 > 0) {
                    Override = Override.override(i3, i4);
                    Intrinsics.checkNotNullExpressionValue(Override, "override(...)");
                }
                BaseRequestOptions baseRequestOptionsTransform = bitmapTransformation != null ? (RequestBuilder) ((RequestBuilder) Override).transform(bitmapTransformation) : null;
                if (baseRequestOptionsTransform == null) {
                    baseRequestOptionsTransform = (RequestBuilder) Override;
                }
                if (z) {
                    baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
                    Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
                } else if (i5 > 0) {
                    baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new RoundedCorners(i5));
                    Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
                }
                ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
                return;
            }
        }
        Logger.INSTANCE.error("ImageLoader", "extensions", 1, false, "invalid context!");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r5v11, types: [com.bumptech.glide.request.BaseRequestOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.bumptech.glide.RequestBuilder] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void load(@NotNull ImageView imageView, @NotNull File file, int i, int i2, int i3, boolean z, int i4, @Nullable BitmapTransformation bitmapTransformation, @Nullable RequestListener<Drawable> requestListener) {
        ?? Override;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(file, "file");
        Context element = imageView.getContext();
        while ((element instanceof ContextWrapper) && !(element instanceof Activity)) {
            element = ((ContextWrapper) element).getBaseContext();
        }
        Activity activity = element instanceof Activity ? (Activity) element : null;
        if (activity == null) {
            Logger.INSTANCE.warn("ImageLoader", "extensions", 1, false, "invalid context: " + element);
            return;
        }
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(file);
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (i > 0) {
            RequestBuilder requestBuilderPlaceholder = requestBuilderLoad.placeholder(i);
            Intrinsics.checkNotNull(requestBuilderPlaceholder);
            Override = requestBuilderPlaceholder;
        } else {
            RequestBuilder requestBuilderPlaceholder2 = requestBuilderLoad.placeholder(new ColorDrawable(-1973791));
            Intrinsics.checkNotNull(requestBuilderPlaceholder2);
            Override = requestBuilderPlaceholder2;
        }
        RequestBuilder requestBuilderListener = requestListener != null ? Override.listener(requestListener) : null;
        if (requestBuilderListener != null) {
            Override = requestBuilderListener;
        }
        if (i2 > 0 && i3 > 0) {
            Override = Override.override(i2, i3);
            Intrinsics.checkNotNullExpressionValue(Override, "override(...)");
        }
        BaseRequestOptions baseRequestOptionsTransform = bitmapTransformation != null ? (RequestBuilder) ((RequestBuilder) Override).transform(bitmapTransformation) : null;
        if (baseRequestOptionsTransform == null) {
            baseRequestOptionsTransform = (RequestBuilder) Override;
        }
        if (z) {
            baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
            Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
        }
        if (i4 > 0) {
            if (bitmapTransformation instanceof CenterCrop) {
                Intrinsics.checkNotNullExpressionValue(element, "element");
                RequestBuilder requestBuilderTransform = ((RequestBuilder) baseRequestOptionsTransform).transform(new GlideRoundTransform(element, i4));
                Intrinsics.checkNotNullExpressionValue(requestBuilderTransform, "transform(...)");
                baseRequestOptionsTransform = requestBuilderTransform;
            } else {
                RequestBuilder requestBuilderTransform2 = ((RequestBuilder) baseRequestOptionsTransform).transform(new RoundedCorners(i4));
                Intrinsics.checkNotNull(requestBuilderTransform2);
                baseRequestOptionsTransform = requestBuilderTransform2;
            }
        }
        ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.bumptech.glide.request.BaseRequestOptions, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v6, types: [com.bumptech.glide.RequestBuilder] */
    /* JADX WARN: Type inference failed for: r2v7, types: [com.bumptech.glide.request.BaseRequestOptions] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v16 */
    public static final void loadWithAppContext(@NotNull ImageView imageView, @NotNull String url, int i, int i2, int i3, boolean z, int i4, @Nullable BitmapTransformation bitmapTransformation, @Nullable RequestListener<Drawable> requestListener) {
        ?? Override;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        RequestBuilder<Drawable> requestBuilderLoad = Glide.with(imageView).load(StringsKt__StringsKt.trim((CharSequence) url).toString());
        Intrinsics.checkNotNullExpressionValue(requestBuilderLoad, "load(...)");
        if (i > 0) {
            RequestBuilder requestBuilderPlaceholder = requestBuilderLoad.placeholder(i);
            Intrinsics.checkNotNull(requestBuilderPlaceholder);
            Override = requestBuilderPlaceholder;
        } else {
            RequestBuilder requestBuilderPlaceholder2 = requestBuilderLoad.placeholder(new ColorDrawable(-1973791));
            Intrinsics.checkNotNull(requestBuilderPlaceholder2);
            Override = requestBuilderPlaceholder2;
        }
        RequestBuilder requestBuilderListener = requestListener != null ? Override.listener(requestListener) : null;
        if (requestBuilderListener != null) {
            Override = requestBuilderListener;
        }
        if (i2 > 0 && i3 > 0) {
            Override = Override.override(i2, i3);
            Intrinsics.checkNotNullExpressionValue(Override, "override(...)");
        }
        BaseRequestOptions baseRequestOptionsTransform = bitmapTransformation != null ? (RequestBuilder) ((RequestBuilder) Override).transform(bitmapTransformation) : null;
        if (baseRequestOptionsTransform == null) {
            baseRequestOptionsTransform = (RequestBuilder) Override;
        }
        if (z) {
            baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
            Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform, "transform(...)");
        }
        if (i4 > 0) {
            if (bitmapTransformation instanceof CenterCrop) {
                Context context = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                BaseRequestOptions baseRequestOptionsTransform2 = ((RequestBuilder) baseRequestOptionsTransform).transform(new GlideRoundTransform(context, i4));
                Intrinsics.checkNotNullExpressionValue(baseRequestOptionsTransform2, "transform(...)");
                baseRequestOptionsTransform = (RequestBuilder) baseRequestOptionsTransform2;
            } else {
                RequestBuilder requestBuilderTransform = ((RequestBuilder) baseRequestOptionsTransform).transform(new RoundedCorners(i4));
                Intrinsics.checkNotNull(requestBuilderTransform);
                baseRequestOptionsTransform = requestBuilderTransform;
            }
        }
        ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
    }

    public static /* synthetic */ void loadTabResource$default(ImageView imageView, int i, File file, int i2, int i3, int i4, boolean z, int i5, BitmapTransformation bitmapTransformation, boolean z2, int i6, Object obj) throws Exception {
        if ((i6 & 1) != 0) {
            i = 0;
        }
        if ((i6 & 2) != 0) {
            file = null;
        }
        if ((i6 & 4) != 0) {
            i2 = 0;
        }
        if ((i6 & 8) != 0) {
            i3 = 0;
        }
        if ((i6 & 16) != 0) {
            i4 = 0;
        }
        if ((i6 & 32) != 0) {
            z = false;
        }
        if ((i6 & 64) != 0) {
            i5 = 0;
        }
        if ((i6 & 128) != 0) {
            bitmapTransformation = null;
        }
        if ((i6 & 256) != 0) {
            z2 = false;
        }
        loadTabResource(imageView, i, file, i2, i3, i4, z, i5, bitmapTransformation, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    @SuppressLint({"CheckResult"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void loadTabResource(@NotNull ImageView imageView, int i, @Nullable File file, int i2, int i3, int i4, boolean z, int i5, @Nullable BitmapTransformation bitmapTransformation, final boolean z2) throws Exception {
        RequestBuilder requestBuilderPlaceholder;
        RequestBuilder requestBuilder;
        BaseRequestOptions baseRequestOptionsTransform;
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        Context context = imageView.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            if (activity.isFinishing() || activity.isDestroyed()) {
                activity = null;
            }
            if (activity != null) {
                if (i != 0 && file != null) {
                    throw new Exception("params is invalid，These two parameters can only assign a value to one");
                }
                RequestBuilder<Drawable> requestBuilderLoad = file != null ? Glide.with(imageView).load(file) : null;
                if (i != 0) {
                    requestBuilderLoad = Glide.with(imageView).load(Integer.valueOf(i));
                }
                if (requestBuilderLoad == null) {
                    return;
                }
                RequestBuilder requestBuilderSkipMemoryCache = requestBuilderLoad.dontAnimate().skipMemoryCache(true);
                if (i2 > 0) {
                    requestBuilderPlaceholder = (RequestBuilder) requestBuilderSkipMemoryCache.placeholder(i2);
                } else {
                    try {
                        Drawable drawable = imageView.getDrawable();
                        if (drawable != null && isSafeDrawableForPlaceholder(drawable)) {
                            requestBuilder = (RequestBuilder) requestBuilderSkipMemoryCache.placeholder(drawable);
                        } else {
                            requestBuilder = (RequestBuilder) requestBuilderSkipMemoryCache.placeholder(new ColorDrawable(0));
                        }
                        requestBuilderPlaceholder = requestBuilder;
                    } catch (Exception unused) {
                        requestBuilderPlaceholder = requestBuilderSkipMemoryCache.placeholder(new ColorDrawable(0));
                    }
                }
                BaseRequestOptions baseRequestOptionsListener = requestBuilderPlaceholder.listener(new RequestListener<Drawable>() { // from class: com.tmall.campus.imageloader.ImageViewExtensionsKt$loadTabResource$listener$1
                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onLoadFailed(@Nullable GlideException e, @Nullable Object model, @Nullable Target<Drawable> target, boolean isFirstResource) {
                        return false;
                    }

                    @Override // com.bumptech.glide.request.RequestListener
                    public boolean onResourceReady(@NotNull Drawable resource, @Nullable Object model, @Nullable Target<Drawable> target, @Nullable DataSource dataSource, boolean isFirstResource) {
                        Intrinsics.checkNotNullParameter(resource, "resource");
                        if (!(resource instanceof GifDrawable)) {
                            return false;
                        }
                        GifDrawable gifDrawable = (GifDrawable) resource;
                        gifDrawable.stop();
                        gifDrawable.setLoopCount(z2 ? -1 : 1);
                        gifDrawable.start();
                        return false;
                    }
                });
                if (i3 > 0 && i4 > 0) {
                    baseRequestOptionsListener = baseRequestOptionsListener.override(i3, i4);
                }
                if (bitmapTransformation == null) {
                    baseRequestOptionsTransform = (RequestBuilder) baseRequestOptionsListener;
                } else {
                    RequestBuilder requestBuilder2 = (RequestBuilder) baseRequestOptionsListener;
                    baseRequestOptionsTransform = requestBuilder2 != null ? (RequestBuilder) requestBuilder2.transform(bitmapTransformation) : null;
                    if (baseRequestOptionsTransform == null) {
                    }
                }
                if (z) {
                    baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new CircleCrop());
                } else if (i5 > 0) {
                    baseRequestOptionsTransform = baseRequestOptionsTransform.transform(new RoundedCorners(i5));
                }
                ((RequestBuilder) baseRequestOptionsTransform).into(imageView);
                return;
            }
        }
        Logger.INSTANCE.error("ImageLoader", "extensions", 1, false, "invalid context!");
    }

    public static final boolean isSafeDrawableForPlaceholder(Drawable drawable) {
        if ((drawable instanceof WebpDrawable) || (drawable instanceof GifDrawable)) {
            return false;
        }
        if (!(drawable instanceof ColorDrawable)) {
            try {
                if (drawable.isStateful()) {
                    if (drawable.getConstantState() == null) {
                        return false;
                    }
                }
            } catch (Exception unused) {
                return false;
            }
        }
        return true;
    }
}
