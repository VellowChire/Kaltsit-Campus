package com.taobao.themis.kernel.extension.page.rum;

import com.taobao.themis.kernel.extension.page.IPageExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IRUMPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface IRUMPageExtension extends IPageExtension {
    void addProperty(@NotNull String str, @NotNull Object obj, @NotNull TMSRumTarget tMSRumTarget);

    void addStage(@NotNull String str, long j, @NotNull TMSRumTarget tMSRumTarget);

    void allowFinishSpanInPause(boolean z);

    void commitPageRUM();

    void commitPopFinish();

    @Nullable
    Object getPageSpan();

    void onViewAppear();

    void setRenderType(@NotNull String str);
}
