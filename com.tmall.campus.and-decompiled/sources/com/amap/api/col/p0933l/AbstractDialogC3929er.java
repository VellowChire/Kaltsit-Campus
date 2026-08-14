package com.amap.api.col.p0933l;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;

/* JADX INFO: renamed from: com.amap.api.col.3l.er */
/* JADX INFO: compiled from: BottomDialogBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractDialogC3929er extends Dialog {
    /* JADX INFO: renamed from: a */
    public abstract void mo4172a();

    public AbstractDialogC3929er(Context context) {
        super(context);
        m4174b();
    }

    /* JADX INFO: renamed from: b */
    public final void m4174b() {
        Window window = getWindow();
        if (window != null) {
            window.requestFeature(1);
            mo4172a();
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
            window.setAttributes(attributes);
            window.setBackgroundDrawableResource(R.color.transparent);
        }
    }
}
