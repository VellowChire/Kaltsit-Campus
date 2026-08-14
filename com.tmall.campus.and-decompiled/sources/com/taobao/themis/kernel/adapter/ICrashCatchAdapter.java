package com.taobao.themis.kernel.adapter;

import com.taobao.themis.kernel.basic.TMSAdapter;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: ICrashCatchAdapter.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface ICrashCatchAdapter extends TMSAdapter {

    /* JADX INFO: compiled from: ICrashCatchAdapter.kt */
    public interface TMSJavaCrashListener {
    }

    void addHeaderInfo(@NotNull String str, @NotNull String str2);

    void addJavaCrashListener(@NotNull TMSJavaCrashListener tMSJavaCrashListener);

    void removeJavaCrashListener(@NotNull TMSJavaCrashListener tMSJavaCrashListener);
}
