package com.taobao.android.dinamicx.widget.viewpager.tab.view;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.appcompat.C0212R;

/* JADX INFO: loaded from: classes6.dex */
public class ThemeUtils {
    private static final int[] APPCOMPAT_CHECK_ATTRS = {C0212R.attr.colorPrimary};

    public static void checkAppCompatTheme(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(APPCOMPAT_CHECK_ATTRS);
        boolean z = !typedArrayObtainStyledAttributes.hasValue(0);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            throw new IllegalArgumentException("You need to use a Theme.AppCompat theme (or descendant) with the design library.");
        }
    }
}
