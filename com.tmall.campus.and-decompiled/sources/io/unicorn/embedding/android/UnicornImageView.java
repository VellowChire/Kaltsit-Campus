package io.unicorn.embedding.android;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.hardware.HardwareBuffer;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.view.Surface;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.unicorn.Log;
import io.unicorn.embedding.engine.renderer.FlutterRenderer;
import io.unicorn.embedding.engine.renderer.RenderSurface;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
@TargetApi(19)
public class UnicornImageView extends View implements RenderSurface {
    private static final String TAG = "UnicornImageView";

    @Nullable
    private Bitmap currentBitmap;

    @Nullable
    private Image currentImage;
    private boolean detachRenderSetNonAlpha;
    private Runnable firstFrameRunable;

    @Nullable
    private FlutterRenderer flutterRenderer;
    private ImageReader.OnImageAvailableListener imageAvailableListener;

    @NonNull
    private ImageReader imageReader;
    private boolean isAttachedToFlutterRenderer;
    private boolean surfaceHasContent;

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void pause() {
    }

    public ImageReader getImageReader() {
        return this.imageReader;
    }

    public UnicornImageView(@NonNull Context context, int i, int i2) {
        this(context, createImageReader(i, i2));
    }

    public UnicornImageView(@NonNull Context context) {
        super(context, null);
        this.detachRenderSetNonAlpha = false;
        this.isAttachedToFlutterRenderer = false;
        this.imageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: io.unicorn.embedding.android.UnicornImageView.1
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader) {
                UnicornImageView.this.surfaceHasContent = true;
                if (UnicornImageView.this.firstFrameRunable != null) {
                    UnicornImageView unicornImageView = UnicornImageView.this;
                    unicornImageView.post(unicornImageView.firstFrameRunable);
                    UnicornImageView.this.firstFrameRunable = null;
                }
                UnicornImageView.this.acquireLatestImage();
            }
        };
        init();
    }

    @VisibleForTesting
    public UnicornImageView(@NonNull Context context, @NonNull ImageReader imageReader) {
        super(context, null);
        this.detachRenderSetNonAlpha = false;
        this.isAttachedToFlutterRenderer = false;
        this.imageAvailableListener = new ImageReader.OnImageAvailableListener() { // from class: io.unicorn.embedding.android.UnicornImageView.1
            @Override // android.media.ImageReader.OnImageAvailableListener
            public void onImageAvailable(ImageReader imageReader2) {
                UnicornImageView.this.surfaceHasContent = true;
                if (UnicornImageView.this.firstFrameRunable != null) {
                    UnicornImageView unicornImageView = UnicornImageView.this;
                    unicornImageView.post(unicornImageView.firstFrameRunable);
                    UnicornImageView.this.firstFrameRunable = null;
                }
                UnicornImageView.this.acquireLatestImage();
            }
        };
        this.imageReader = imageReader;
        init();
    }

    private void init() {
        setAlpha(0.0f);
    }

    private static void logW(String str, Object... objArr) {
        Log.m86433w(TAG, String.format(Locale.US, str, objArr));
    }

    @NonNull
    @SuppressLint({"WrongConstant"})
    @TargetApi(19)
    private static ImageReader createImageReader(int i, int i2) {
        int i3;
        int i4;
        if (i <= 0) {
            logW("ImageReader width must be greater than 0, but given width=%d, set width=1", Integer.valueOf(i));
            i3 = 1;
        } else {
            i3 = i;
        }
        if (i2 <= 0) {
            logW("ImageReader height must be greater than 0, but given height=%d, set height=1", Integer.valueOf(i2));
            i4 = 1;
        } else {
            i4 = i2;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            return ImageReader.newInstance(i3, i4, 1, 3, 768L);
        }
        return ImageReader.newInstance(i3, i4, 1, 3);
    }

    @NonNull
    public Surface getSurface() {
        return this.imageReader.getSurface();
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    @Nullable
    public FlutterRenderer getAttachedRenderer() {
        return this.flutterRenderer;
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void attachToRenderer(@NonNull FlutterRenderer flutterRenderer) {
        ImageReader imageReader = this.imageReader;
        if (imageReader != null) {
            flutterRenderer.startRenderingToSurface(imageReader.getSurface());
            setAlpha(1.0f);
        }
        this.flutterRenderer = flutterRenderer;
        this.isAttachedToFlutterRenderer = true;
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void detachFromRenderer() {
        if (this.isAttachedToFlutterRenderer) {
            FlutterRenderer flutterRenderer = this.flutterRenderer;
            if (flutterRenderer != null) {
                flutterRenderer.stopRenderingToSurface();
            }
            setAlpha(0.0f);
            acquireLatestImage();
            this.currentBitmap = null;
            closeCurrentImage();
            invalidate();
            this.isAttachedToFlutterRenderer = false;
        }
    }

    public void destroy() {
        this.currentBitmap = null;
        closeCurrentImage();
        closeImageReader();
    }

    @TargetApi(19)
    public boolean acquireLatestImage() {
        ImageReader imageReader;
        if (!this.isAttachedToFlutterRenderer || (imageReader = this.imageReader) == null) {
            return false;
        }
        Image imageAcquireLatestImage = imageReader.acquireLatestImage();
        if (imageAcquireLatestImage != null) {
            closeCurrentImage();
            this.currentImage = imageAcquireLatestImage;
            invalidate();
        }
        return imageAcquireLatestImage != null;
    }

    public void resizeIfNeeded(int i, int i2) {
        if (this.flutterRenderer == null) {
            return;
        }
        ImageReader imageReader = this.imageReader;
        if (imageReader != null && i == imageReader.getWidth() && i2 == this.imageReader.getHeight()) {
            return;
        }
        if (this.isAttachedToFlutterRenderer) {
            this.flutterRenderer.stopRenderingToSurface();
        }
        closeCurrentImage();
        this.currentBitmap = null;
        closeImageReader();
        ImageReader imageReaderCreateImageReader = createImageReader(i, i2);
        this.imageReader = imageReaderCreateImageReader;
        if (this.isAttachedToFlutterRenderer) {
            imageReaderCreateImageReader.setOnImageAvailableListener(this.imageAvailableListener, null);
            this.flutterRenderer.startRenderingToSurface(this.imageReader.getSurface());
        }
    }

    public void closeImageReader() {
        ImageReader imageReader = this.imageReader;
        if (imageReader != null) {
            imageReader.close();
            this.imageReader = null;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.currentImage != null) {
            updateCurrentBitmap();
        }
        Bitmap bitmap = this.currentBitmap;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    private void closeCurrentImage() {
        Image image = this.currentImage;
        if (image != null) {
            image.close();
            this.currentImage = null;
        }
    }

    @TargetApi(29)
    private void updateCurrentBitmap() {
        if (Build.VERSION.SDK_INT >= 29) {
            HardwareBuffer hardwareBuffer = this.currentImage.getHardwareBuffer();
            this.currentBitmap = Bitmap.wrapHardwareBuffer(hardwareBuffer, ColorSpace.get(ColorSpace.Named.SRGB));
            hardwareBuffer.close();
            return;
        }
        Image.Plane[] planes = this.currentImage.getPlanes();
        if (planes.length != 1) {
            return;
        }
        Image.Plane plane = planes[0];
        int rowStride = plane.getRowStride() / plane.getPixelStride();
        int height = this.currentImage.getHeight();
        Bitmap bitmap = this.currentBitmap;
        if (bitmap == null || bitmap.getWidth() != rowStride || this.currentBitmap.getHeight() != height) {
            this.currentBitmap = Bitmap.createBitmap(rowStride, height, Bitmap.Config.ARGB_8888);
        }
        ByteBuffer buffer = plane.getBuffer();
        buffer.rewind();
        this.currentBitmap.copyPixelsFromBuffer(buffer);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        ImageReader imageReader = this.imageReader;
        if (!(imageReader != null && i == imageReader.getWidth() && i2 == this.imageReader.getHeight()) && this.isAttachedToFlutterRenderer) {
            if (this.imageReader != null) {
                resizeIfNeeded(i, i2);
                return;
            }
            ImageReader imageReaderCreateImageReader = createImageReader(i, i2);
            this.imageReader = imageReaderCreateImageReader;
            imageReaderCreateImageReader.setOnImageAvailableListener(this.imageAvailableListener, null);
            this.flutterRenderer.startRenderingToSurface(this.imageReader.getSurface());
            setAlpha(1.0f);
        }
    }

    public void startRendering(int i, int i2) {
        if (this.isAttachedToFlutterRenderer) {
            ImageReader imageReader = this.imageReader;
            if (imageReader == null) {
                ImageReader imageReaderCreateImageReader = createImageReader(i, i2);
                this.imageReader = imageReaderCreateImageReader;
                imageReaderCreateImageReader.setOnImageAvailableListener(this.imageAvailableListener, null);
                this.flutterRenderer.startRenderingToSurface(this.imageReader.getSurface());
                return;
            }
            if (i != imageReader.getWidth() || i2 != this.imageReader.getHeight()) {
                resizeIfNeeded(i, i2);
            } else {
                this.imageReader.setOnImageAvailableListener(this.imageAvailableListener, null);
                this.flutterRenderer.startRenderingToSurface(this.imageReader.getSurface());
            }
        }
    }

    public void stopRendering() {
        if (this.isAttachedToFlutterRenderer) {
            FlutterRenderer flutterRenderer = this.flutterRenderer;
            if (flutterRenderer != null) {
                flutterRenderer.stopRenderingToSurface();
            }
            ImageReader imageReader = this.imageReader;
            if (imageReader == null) {
                return;
            }
            imageReader.setOnImageAvailableListener(null, null);
            if (Build.VERSION.SDK_INT >= 29) {
                if (acquireLatestImage() && this.currentImage != null) {
                    updateCurrentBitmap();
                }
                this.imageReader.discardFreeBuffers();
            }
        }
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void invalid() {
        detachFromRenderer();
        closeImageReader();
    }

    @Override // io.unicorn.embedding.engine.renderer.RenderSurface
    public void valid() {
        if (this.flutterRenderer != null) {
            if (this.imageReader == null) {
                ImageReader imageReaderCreateImageReader = createImageReader(getWidth(), getHeight());
                this.imageReader = imageReaderCreateImageReader;
                imageReaderCreateImageReader.setOnImageAvailableListener(this.imageAvailableListener, null);
            }
            attachToRenderer(this.flutterRenderer);
        }
    }

    public boolean hasContent() {
        return this.surfaceHasContent;
    }

    public void setFirstFrameRunable(Runnable runnable) {
        this.firstFrameRunable = runnable;
    }
}
