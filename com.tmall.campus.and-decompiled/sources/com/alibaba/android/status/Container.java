package com.alibaba.android.status;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: loaded from: classes2.dex */
public class Container extends Dialog {
    public Container(@NonNull Context context, int i) {
        super(context, i);
    }

    public void initPosition() {
        initPosition(-1, -1, 17);
    }

    public void initPosition(int i, int i2, int i3) {
        initPosition(i, i2, i3, 0, 0);
    }

    public void initPosition(int i, int i2, int i3, int i4, int i5) {
        initWindow(i, i2, i3, i4, i5);
    }

    public final void initWindow(int i, int i2, int i3, int i4, int i5) {
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = i3;
        attributes.width = i;
        attributes.height = i2;
        attributes.dimAmount = 0.0f;
        attributes.x = i4;
        attributes.y = i5;
        window.setAttributes(attributes);
        int screenHeight = getScreenHeight(getContext());
        int statusBarHeight = getStatusBarHeight(getContext());
        int i6 = screenHeight - statusBarHeight;
        if (screenHeight <= 0 || statusBarHeight <= 0 || i6 <= 0) {
            return;
        }
        getWindow().setLayout(-1, i6);
    }

    public final int getScreenHeight(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(AtomString.ATOM_EXT_window);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public final int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }
}
