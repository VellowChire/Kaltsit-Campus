package com.taobao.android.remoteso;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class Initializer {
    private static final IRSoCore CORE = new AppRSoCoreImpl();

    @NonNull
    public static IRSoCore obtainInitializedCore() {
        return CORE;
    }
}
