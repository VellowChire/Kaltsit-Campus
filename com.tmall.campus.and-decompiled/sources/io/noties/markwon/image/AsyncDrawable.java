package io.noties.markwon.image;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes8.dex */
public class AsyncDrawable extends Drawable {
    public static final String TAG = "MD_AsyncDrawable";
    public static int lastCanvasWidth;
    private Drawable.Callback callback;
    private int canvasWidth;
    private final String destination;
    private final ImageSize imageSize;
    private final ImageSizeResolver imageSizeResolver;
    private final AsyncDrawableLoader loader;
    private final Drawable placeholder;
    private Drawable result;
    private float textSize;
    private boolean waitingForDimensions;
    private boolean wasPlayingBefore = false;

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(@IntRange(from = 0, m29to = 255) int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(@Nullable ColorFilter colorFilter) {
    }

    public AsyncDrawable(@NonNull String str, @NonNull AsyncDrawableLoader asyncDrawableLoader, @NonNull ImageSizeResolver imageSizeResolver, @Nullable ImageSize imageSize) {
        this.destination = str;
        this.loader = asyncDrawableLoader;
        this.imageSizeResolver = imageSizeResolver;
        this.imageSize = imageSize;
        Log.d(TAG, "AsyncDrawable destination = " + str);
        Drawable drawablePlaceholder = asyncDrawableLoader.placeholder(this);
        this.placeholder = drawablePlaceholder;
        if (drawablePlaceholder != null) {
            Log.d(TAG, "setPlaceholderResult");
            setPlaceholderResult(drawablePlaceholder);
        }
    }

    @NonNull
    public String getDestination() {
        return this.destination;
    }

    public Drawable getPlaceholder() {
        return this.placeholder;
    }

    @Nullable
    public ImageSize getImageSize() {
        return this.imageSize;
    }

    @NonNull
    public ImageSizeResolver getImageSizeResolver() {
        return this.imageSizeResolver;
    }

    public boolean hasKnownDimensions() {
        return this.canvasWidth > 0;
    }

    public int getLastKnownCanvasWidth() {
        return this.canvasWidth;
    }

    public float getLastKnowTextSize() {
        return this.textSize;
    }

    public Drawable getResult() {
        return this.result;
    }

    public boolean hasResult() {
        return this.result != null;
    }

    public boolean isAttached() {
        return getCallback() != null;
    }

    public void setCallback2(@Nullable Drawable.Callback callback) {
        Log.d(TAG, "setCallback2 cb = " + callback);
        if (callback == null) {
            return;
        }
        this.callback = new WrappedCallback(callback);
        super.setCallback(callback);
        if (this.callback != null) {
            Drawable drawable = this.result;
            if (drawable != null && drawable.getCallback() == null) {
                this.result.setCallback(this.callback);
            }
            Drawable drawable2 = this.result;
            boolean z = drawable2 == null || drawable2 == this.placeholder || TextUtils.isEmpty(this.destination);
            Log.d(TAG, "shouldLoad = " + z);
            Drawable drawable3 = this.result;
            if (drawable3 != null) {
                drawable3.setCallback(this.callback);
                Object obj = this.result;
                if ((obj instanceof Animatable) && this.wasPlayingBefore) {
                    ((Animatable) obj).start();
                }
            }
            if (z) {
                Log.d(TAG, "load here");
                this.loader.load(this);
                return;
            } else {
                Log.d(TAG, "has loaded");
                return;
            }
        }
        Log.d(TAG, "loader.cancel(this);");
    }

    public void setPlaceholderResult(@NonNull Drawable drawable) {
        Log.d(TAG, "setPlaceholderResult waitingForDimensions = " + this.waitingForDimensions);
        Drawable drawable2 = this.result;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        Rect bounds = drawable.getBounds();
        if (bounds.isEmpty()) {
            Rect rectIntrinsicBounds = DrawableUtils.intrinsicBounds(drawable);
            if (rectIntrinsicBounds.isEmpty()) {
                drawable.setBounds(0, 0, 1, 1);
            } else {
                drawable.setBounds(rectIntrinsicBounds);
            }
            setBounds(drawable.getBounds());
            setResult(drawable);
            return;
        }
        Log.d(TAG, "set result as placeholder");
        this.result = drawable;
        drawable.setCallback(this.callback);
        setBounds(bounds);
        this.waitingForDimensions = false;
    }

    public void setResult(@NonNull Drawable drawable) {
        Log.d(TAG, "set setResult");
        this.wasPlayingBefore = false;
        Drawable drawable2 = this.result;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.result = drawable;
        initBounds();
    }

    public void clearResult() {
        Drawable drawable = this.result;
        if (drawable != null) {
            drawable.setCallback(null);
            this.result = null;
            setBounds(0, 0, 0, 0);
        }
    }

    private void initBounds() {
        int i;
        Log.d(TAG, "initBounds canvasWidth = " + this.canvasWidth);
        int i2 = this.canvasWidth;
        if (i2 == 0 && lastCanvasWidth == 0) {
            Log.d(TAG, "initBounds canvasWidth 0");
            this.waitingForDimensions = true;
            setBounds(noDimensionsBounds(this.result));
            return;
        }
        if (i2 == 0 && (i = lastCanvasWidth) != 0) {
            this.canvasWidth = i;
        }
        this.waitingForDimensions = false;
        Rect rectResolveBounds = resolveBounds();
        Log.d(TAG, "initBounds bounds = " + rectResolveBounds);
        this.result.setBounds(rectResolveBounds);
        this.result.setCallback(this.callback);
        setBounds(rectResolveBounds);
        invalidateSelf();
        lastCanvasWidth = this.canvasWidth;
    }

    @NonNull
    private static Rect noDimensionsBounds(@Nullable Drawable drawable) {
        Log.d(TAG, "noDimensionsBounds");
        if (drawable != null) {
            Log.d(TAG, "result exist");
            Rect bounds = drawable.getBounds();
            if (!bounds.isEmpty()) {
                Log.d(TAG, "bounds exist ");
                return bounds;
            }
            Rect rectIntrinsicBounds = DrawableUtils.intrinsicBounds(drawable);
            if (!rectIntrinsicBounds.isEmpty()) {
                Log.d(TAG, "intrinsicBounds exist");
                return rectIntrinsicBounds;
            }
        }
        Log.d(TAG, "return 0 0 1 1");
        return new Rect(0, 0, 1, 1);
    }

    public void initWithKnownDimensions(int i, float f) {
        Log.d(TAG, "initWithKnownDimensions");
        this.canvasWidth = i;
        this.textSize = f;
        if (this.waitingForDimensions) {
            initBounds();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        if (hasResult()) {
            this.result.draw(canvas);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        if (hasResult()) {
            return this.result.getOpacity();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (hasResult()) {
            return this.result.getIntrinsicWidth();
        }
        return 1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (hasResult()) {
            return this.result.getIntrinsicHeight();
        }
        return 1;
    }

    @NonNull
    private Rect resolveBounds() {
        Log.d(TAG, "resolveBounds ");
        return this.imageSizeResolver.resolveImageSize(this);
    }

    @NonNull
    public String toString() {
        return "AsyncDrawable{destination='" + this.destination + DinamicTokenizer.TokenSQ + ", imageSize=" + this.imageSize + ", result=" + this.result + ", canvasWidth=" + this.canvasWidth + ", textSize=" + this.textSize + ", waitingForDimensions=" + this.waitingForDimensions + DinamicTokenizer.TokenRBR;
    }

    public class WrappedCallback implements Drawable.Callback {
        private final Drawable.Callback callback;

        public WrappedCallback(@NonNull Drawable.Callback callback) {
            this.callback = callback;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(@NonNull Drawable drawable) {
            this.callback.invalidateDrawable(AsyncDrawable.this);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable, long j) {
            this.callback.scheduleDrawable(AsyncDrawable.this, runnable, j);
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(@NonNull Drawable drawable, @NonNull Runnable runnable) {
            this.callback.unscheduleDrawable(AsyncDrawable.this, runnable);
        }
    }
}
