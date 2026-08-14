package com.kwad.sdk.api.core;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes5.dex */
class ApiResUtil {
    private static Resources getResources(Context context) {
        return context.getResources();
    }

    private static String getPackageName(Context context) {
        return context.getPackageName();
    }

    private static int getIdentifier(Context context, String str, String str2) {
        return getResources(context).getIdentifier(str, str2, getPackageName(context));
    }

    public static int getId(Context context, String str) {
        return getIdentifier(context, str, "id");
    }

    public static int getLayoutId(Context context, String str) {
        return getIdentifier(context, str, DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    public static int getDimenId(Context context, String str) {
        return getIdentifier(context, str, "dimen");
    }

    public static int getStyleId(Context context, String str) {
        return getIdentifier(context, str, "style");
    }

    public static int getDrawableId(Context context, String str) {
        return getIdentifier(context, str, "drawable");
    }

    public static String getString(Context context, String str) {
        return getResources(context).getString(getIdentifier(context, str, "string"));
    }

    public static Drawable getDrawable(Context context, String str) {
        return getResources(context).getDrawable(getIdentifier(context, str, "drawable"));
    }

    public static int getColor(Context context, String str) {
        return getResources(context).getColor(getIdentifier(context, str, "color"));
    }

    public static int getAttrId(Context context, String str) {
        return getIdentifier(context, str, AtomString.ATOM_EXT_attr);
    }

    public static int getRawId(Context context, String str) {
        return getIdentifier(context, str, AtomString.ATOM_raw);
    }
}
