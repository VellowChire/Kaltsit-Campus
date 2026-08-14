package io.unicorn.view;

import android.graphics.SurfaceTexture;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public interface TextureRegistry {

    public interface OnFrameConsumedListener {
        void onFrameConsumed();
    }

    public interface SurfaceTextureEntry {
        /* JADX INFO: renamed from: id */
        long mo86439id();

        void release();

        void setOnFrameConsumedListener(@Nullable OnFrameConsumedListener onFrameConsumedListener);

        @NonNull
        SurfaceTexture surfaceTexture();
    }

    @NonNull
    SurfaceTextureEntry createSurfaceTexture();
}
