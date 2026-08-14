package com.taobao.android.dinamicx.videoc.expose.core;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IExposureEngine<ExposeKey, ExposeData> extends IExposureZoneRunner<ExposeKey, ExposeData> {
    void batchTriggerPlayControl(@Nullable String str, @Nullable List<ExposeKey> list);

    void clearCache();

    void clearCache(@NonNull String str);

    void exposeCache();

    void exposeCache(@NonNull String str);

    void start();

    void start(@Nullable String str);

    void stop();

    void stop(@Nullable String str);

    void triggerExpose();

    void triggerExpose(@NonNull String str);

    void triggerExposeAtOnce();

    void triggerExposeAtOnce(@NonNull String str);

    void triggerReExpose();

    void triggerReExpose(@NonNull String str);
}
