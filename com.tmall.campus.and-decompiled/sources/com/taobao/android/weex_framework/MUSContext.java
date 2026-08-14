package com.taobao.android.weex_framework;

import android.content.Context;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
public class MUSContext {
    private Context containerContext;
    private Context context;

    public static void preloadClass() {
    }

    public MUSContext(Context context) {
        this.context = context;
    }

    public Context getUIContext() {
        return this.context;
    }

    public void resetContext(Context context) {
        this.context = context;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    @Deprecated
    public void setContainerContext(Context context) {
        this.context = context;
    }
}
