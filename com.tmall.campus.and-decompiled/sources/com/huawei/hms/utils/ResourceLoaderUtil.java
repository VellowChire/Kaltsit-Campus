package com.huawei.hms.utils;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ResourceLoaderUtil {

    /* JADX INFO: renamed from: a */
    public static Context f53704a;

    /* JADX INFO: renamed from: b */
    public static String f53705b;

    public static int getAnimId(String str) {
        return f53704a.getResources().getIdentifier(str, "anim", f53705b);
    }

    public static int getColorId(String str) {
        return f53704a.getResources().getIdentifier(str, "color", f53705b);
    }

    public static Drawable getDrawable(String str) {
        return f53704a.getResources().getDrawable(getDrawableId(str));
    }

    public static int getDrawableId(String str) {
        return f53704a.getResources().getIdentifier(str, "drawable", f53705b);
    }

    public static int getIdId(String str) {
        return f53704a.getResources().getIdentifier(str, "id", f53705b);
    }

    public static int getLayoutId(String str) {
        return f53704a.getResources().getIdentifier(str, DinamicConstant.DEFAULT_TEMPLATE_TYPE, f53705b);
    }

    public static String getString(String str) {
        return f53704a.getResources().getString(getStringId(str));
    }

    public static int getStringId(String str) {
        return f53704a.getResources().getIdentifier(str, "string", f53705b);
    }

    public static int getStyleId(String str) {
        return f53704a.getResources().getIdentifier(str, "style", f53705b);
    }

    public static Context getmContext() {
        return f53704a;
    }

    public static void setmContext(Context context) {
        f53704a = context;
        f53705b = context.getPackageName();
    }

    public static String getString(String str, Object... objArr) {
        return f53704a.getResources().getString(getStringId(str), objArr);
    }
}
