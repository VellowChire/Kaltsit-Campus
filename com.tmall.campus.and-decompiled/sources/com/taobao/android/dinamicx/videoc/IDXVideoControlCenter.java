package com.taobao.android.dinamicx.videoc;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.videoc.adapter.ViewExposeData;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXVideoControlCenter {
    void batchTriggerPlayControl(@NonNull RecyclerView recyclerView);

    void batchTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str);

    void batchTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str, @Nullable List<Integer> list);

    void clearVideoQueue(@NonNull RecyclerView recyclerView);

    void clearVideoQueue(@NonNull RecyclerView recyclerView, @Nullable String str);

    void destroy();

    void destroy(@NonNull RecyclerView recyclerView);

    void forceTriggerPlayControl(@NonNull RecyclerView recyclerView);

    void forceTriggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str);

    void makeVideoControl(@NonNull RecyclerView recyclerView);

    void makeVideoControl(@NonNull RecyclerView recyclerView, @NonNull DXVideoControlConfig<ViewExposeData> dXVideoControlConfig);

    void makeVideoControl(@NonNull RecyclerView recyclerView, @NonNull DXVideoControlConfig<ViewExposeData> dXVideoControlConfig, @NonNull String str);

    void start(@NonNull RecyclerView recyclerView);

    void start(@NonNull RecyclerView recyclerView, @Nullable String str);

    void startAtOnce(@NonNull RecyclerView recyclerView);

    void startAtOnce(@NonNull RecyclerView recyclerView, @Nullable String str);

    void stop(@NonNull RecyclerView recyclerView);

    void stop(@NonNull RecyclerView recyclerView, @Nullable String str);

    void stopAtOnce(@NonNull RecyclerView recyclerView);

    void stopAtOnce(@NonNull RecyclerView recyclerView, @Nullable String str);

    void triggerPlayControl(@NonNull RecyclerView recyclerView);

    void triggerPlayControl(@NonNull RecyclerView recyclerView, @Nullable String str);

    int triggerPlayControlAtOnce(@NonNull RecyclerView recyclerView);

    int triggerPlayControlAtOnce(@NonNull RecyclerView recyclerView, @NonNull String str);
}
