package io.unicorn.embedding.engine;

import android.view.Surface;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public class FlutterOverlaySurface {

    /* JADX INFO: renamed from: id */
    private final int f78236id;

    @NonNull
    private final Surface surface;

    public FlutterOverlaySurface(int i, @NonNull Surface surface) {
        this.f78236id = i;
        this.surface = surface;
    }

    public int getId() {
        return this.f78236id;
    }

    public Surface getSurface() {
        return this.surface;
    }
}
