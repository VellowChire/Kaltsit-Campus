package com.taobao.android.fcanvas.integration;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.fcanvas.integration.FCanvasInstance;

/* JADX INFO: loaded from: classes6.dex */
public interface RenderSurface {

    public interface LifecycleListener {
        void surfaceCreated();

        void surfaceDestroyed();
    }

    void attachToRenderer(@NonNull FCanvasRenderer fCanvasRenderer);

    void detachFromRenderer();

    @Nullable
    FCanvasRenderer getAttachedRenderer();

    View getCanvasView();

    FCanvasInstance.RenderType getRenderType();

    void setLifecycleListener(@NonNull LifecycleListener lifecycleListener);
}
