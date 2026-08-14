package com.taobao.themis.kernel.runtime;

import android.content.Intent;
import android.view.View;
import androidx.annotation.UiThread;
import com.alibaba.fastjson.JSON;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSRenderProtocol.kt */
/* JADX INFO: loaded from: classes7.dex */
public interface TMSRenderProtocol {
    void destroy();

    void execJSToRender(@NotNull String str, @Nullable String str2);

    void fireEventOld(@NotNull String str, @Nullable JSON json);

    @NotNull
    String getRenderType();

    @Nullable
    View getView();

    void onActivityResult(int i, int i2, @Nullable Intent intent);

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onViewAppear();

    void onViewDisappear();

    @UiThread
    void reload(@Nullable TMSRenderOptions tMSRenderOptions);

    @UiThread
    void render();

    void updateEnv(@Nullable String str, @Nullable Object obj);
}
