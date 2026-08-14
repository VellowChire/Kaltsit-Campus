package io.noties.markwon.ext.latex;

import android.graphics.Rect;
import androidx.annotation.NonNull;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.ImageSizeResolver;

/* JADX INFO: loaded from: classes8.dex */
class JLatexBlockImageSizeResolver extends ImageSizeResolver {
    private final boolean fitCanvas;

    public JLatexBlockImageSizeResolver(boolean z) {
        this.fitCanvas = z;
    }

    @Override // io.noties.markwon.image.ImageSizeResolver
    @NonNull
    public Rect resolveImageSize(@NonNull AsyncDrawable asyncDrawable) {
        Rect bounds = asyncDrawable.getResult().getBounds();
        int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
        if (this.fitCanvas) {
            int iWidth = bounds.width();
            if (iWidth < lastKnownCanvasWidth) {
                return new Rect(0, 0, lastKnownCanvasWidth, bounds.height());
            }
            if (iWidth > lastKnownCanvasWidth) {
                return new Rect(0, 0, lastKnownCanvasWidth, (int) ((lastKnownCanvasWidth / (iWidth / bounds.height())) + 0.5f));
            }
        }
        return bounds;
    }
}
