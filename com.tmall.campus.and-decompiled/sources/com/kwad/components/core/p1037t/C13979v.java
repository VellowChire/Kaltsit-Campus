package com.kwad.components.core.p1037t;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.p1574uc.crashsdk.export.LogType;

/* JADX INFO: renamed from: com.kwad.components.core.t.v */
/* JADX INFO: loaded from: classes5.dex */
public final class C13979v {
    /* JADX INFO: renamed from: c */
    public static void m64753c(Window window) {
        int i = Build.VERSION.SDK_INT;
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (i >= 28) {
            attributes.layoutInDisplayCutoutMode = 1;
        }
        window.setAttributes(attributes);
        window.getDecorView().setSystemUiVisibility(LogType.UNEXP_ANR);
    }

    /* JADX INFO: renamed from: d */
    public static void m64754d(Window window) {
        View decorView = window.getDecorView();
        decorView.setPadding(0, 0, 0, 0);
        decorView.setBackgroundColor(0);
        window.setLayout(-1, -1);
    }
}
