package com.tmall.campus.utils.extensions;

import android.taobao.windvane.embed.BaseEmbedView;
import com.alibaba.fastjson.JSON;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EmbedViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a5\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0014\"\u0004\b\u0000\u0010\u0011*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m86443d2 = {"Landroid/taobao/windvane/embed/BaseEmbedView;", "", "key", "", "parseBooleanParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;)Z", "", "parseFloatParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;)F", "", "parseDoubleParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;)D", "", "parseLongParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;)J", "parseStringParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;)Ljava/lang/String;", "T", "Ljava/lang/Class;", "clazz", "", "parseJsonArrayParams", "(Landroid/taobao/windvane/embed/BaseEmbedView;Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0})
public final class EmbedViewExtensionsKt {
    public static final boolean parseBooleanParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Boolean.parseBoolean(String.valueOf(baseEmbedView.params.mObjectParam.get(key)));
        } catch (Exception unused) {
            return false;
        }
    }

    public static final float parseFloatParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Float.parseFloat(String.valueOf(baseEmbedView.params.mObjectParam.get(key)));
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    public static final double parseDoubleParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Double.parseDouble(String.valueOf(baseEmbedView.params.mObjectParam.get(key)));
        } catch (Exception unused) {
            return 0.0d;
        }
    }

    public static final long parseLongParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return Long.parseLong(String.valueOf(baseEmbedView.params.mObjectParam.get(key)));
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Nullable
    public static final String parseStringParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return String.valueOf(baseEmbedView.params.mObjectParam.get(key));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public static final <T> List<T> parseJsonArrayParams(@NotNull BaseEmbedView baseEmbedView, @NotNull String key, @NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(baseEmbedView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return JSON.parseArray(String.valueOf(baseEmbedView.params.mObjectParam.get(key)), clazz);
        } catch (Exception unused) {
            return null;
        }
    }
}
