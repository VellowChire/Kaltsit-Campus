package com.tmall.campus.utils;

import android.content.Context;
import android.content.res.Resources;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ResourceUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/utils/ResourceUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "pxValue", "px2dip", "(Landroid/content/Context;I)I", "", "name", "getStringResId", "(Landroid/content/Context;Ljava/lang/String;)I", "type", "getResId", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)I", "key", "getConfig", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "rgba", "rgbaToArgb", "(Ljava/lang/String;)Ljava/lang/String;", "", "getScreenWidthDp", "(Landroid/content/Context;)F", C13009t.f54756q, "dp2px", "(I)I", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ResourceUtils {

    @NotNull
    public static final ResourceUtils INSTANCE = new ResourceUtils();

    public final int px2dip(@NotNull Context context, int pxValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((pxValue / context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public final int getStringResId(@NotNull Context context, @Nullable String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getResId(context, "string", name);
    }

    public final int getResId(@NotNull Context context, @Nullable String type, @Nullable String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getIdentifier(name, type, context.getPackageName());
    }

    @Nullable
    public final String getConfig(@NotNull Context context, @Nullable String key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(key, "string", context.getPackageName());
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    @NotNull
    public final String rgbaToArgb(@NotNull String rgba) {
        Intrinsics.checkNotNullParameter(rgba, "rgba");
        if (rgba.length() != 9) {
            return rgba;
        }
        StringBuilder sb = new StringBuilder();
        String strSubstring = rgba.substring(0, 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        sb.append(strSubstring);
        String strSubstring2 = rgba.substring(7, 9);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        sb.append(strSubstring2);
        String strSubstring3 = rgba.substring(1, 7);
        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
        sb.append(strSubstring3);
        return sb.toString();
    }

    public final float getScreenWidthDp(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float f = context.getResources().getDisplayMetrics().density;
        float f2 = context.getResources().getDisplayMetrics().widthPixels;
        if (f <= 0.0f) {
            f = 1.0f;
        }
        return (f2 / f) + 0.5f;
    }

    public final int dp2px(int dp) {
        return (int) ((dp * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
