package com.tmall.campus.p1499ui.util;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import androidx.annotation.StringRes;
import androidx.core.content.res.ResourcesCompat;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Resource.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0007J\u0012\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007J/\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000f0\u0011\"\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\u0010\u0012J\u001a\u0010\u000e\u001a\u00020\u000f2\b\b\u0001\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u000fH\u0007J\u001a\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0016\u001a\u00020\u0004¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/ui/util/Resource;", "", "()V", "getColor", "", "resId", "getDimens", "", "getDrawable", "Landroid/graphics/drawable/Drawable;", "getDynamicsDimens", "dpValue", "getSpDimens", "getSpDimensPixelSize", "getString", "", "args", "", "(I[Ljava/lang/String;)Ljava/lang/String;", "content", "safeParseColor", "colorStr", "defaultColor", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class Resource {

    @NotNull
    public static final Resource INSTANCE = new Resource();

    @JvmStatic
    @NotNull
    public static final String getString(@StringRes int resId) {
        String string = AppInfo.getAppContext().getResources().getString(resId);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String getString(@StringRes int resId, @NotNull String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String string = AppInfo.getAppContext().getResources().getString(resId, content);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @JvmStatic
    @NotNull
    public static final String getString(@StringRes int resId, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(args, "args");
        String string = AppInfo.getAppContext().getResources().getString(resId, Arrays.copyOf(args, args.length));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Nullable
    public final Drawable getDrawable(int resId) {
        return ResourcesCompat.getDrawable(AppInfo.getAppContext().getResources(), resId, null);
    }

    public final int getColor(int resId) {
        return ResourcesCompat.getColor(AppInfo.getAppContext().getResources(), resId, null);
    }

    @JvmStatic
    public static final float getDimens(int resId) {
        return AppInfo.getAppContext().getResources().getDimension(resId);
    }

    @JvmStatic
    public static final float getDynamicsDimens(int dpValue) {
        Context appContext = AppInfo.getAppContext();
        int identifier = appContext.getResources().getIdentifier("dp_" + dpValue, "dimen", appContext.getPackageName());
        if (identifier != 0) {
            return appContext.getResources().getDimension(identifier);
        }
        return 0.0f;
    }

    @JvmStatic
    public static final float getSpDimensPixelSize(int resId) {
        return AppInfo.getAppContext().getResources().getDimensionPixelSize(resId);
    }

    @JvmStatic
    public static final float getSpDimens(int resId) {
        return AppInfo.getAppContext().getResources().getDimension(resId);
    }

    public static /* synthetic */ int safeParseColor$default(Resource resource, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return resource.safeParseColor(str, i);
    }

    public final int safeParseColor(@Nullable String colorStr, int defaultColor) {
        if (colorStr != null && colorStr.length() != 0) {
            if ((colorStr.length() == 6 || colorStr.length() == 8) && !StringsKt__StringsJVMKt.startsWith$default(colorStr, "#", false, 2, null)) {
                colorStr = '#' + colorStr;
            }
            if ((colorStr.length() == 7 || colorStr.length() == 9) && StringsKt__StringsJVMKt.startsWith$default(colorStr, "#", false, 2, null)) {
                try {
                    return Color.parseColor(colorStr);
                } catch (Exception e) {
                    e.printStackTrace();
                    Logger.error("ui", "parse color", colorStr, "parse color error");
                    return defaultColor;
                }
            }
            Logger.error("ui", "parse color", colorStr, "invalid color format");
        }
        return defaultColor;
    }
}
