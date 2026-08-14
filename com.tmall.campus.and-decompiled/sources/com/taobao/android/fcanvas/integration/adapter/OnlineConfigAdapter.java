package com.taobao.android.fcanvas.integration.adapter;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface OnlineConfigAdapter {

    public interface OnConfigUpdateListener {
        void onConfigUpdate(@Nullable String str);
    }

    void registerConfigUpdateListener(OnConfigUpdateListener onConfigUpdateListener);
}
