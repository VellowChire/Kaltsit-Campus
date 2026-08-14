package com.ali.user.mobile.base.p020ui;

import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class StatusBarHelper {
    public static void setStatusBarMode(Activity activity, boolean z) {
        if (z) {
            activity.getWindow().getDecorView().setSystemUiVisibility(8192);
        } else {
            activity.getWindow().getDecorView().setSystemUiVisibility(0);
        }
    }
}
