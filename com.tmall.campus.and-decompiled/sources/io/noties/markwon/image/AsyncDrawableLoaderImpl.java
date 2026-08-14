package io.noties.markwon.image;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.fluid.afm.utils.Utils;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import io.noties.markwon.image.ImageItem;
import io.noties.markwon.image.ImagesPlugin;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes8.dex */
class AsyncDrawableLoaderImpl extends AsyncDrawableLoader {
    public static final String TAG = "MD_AsyncDrawLoaderImpl";
    private final MediaDecoder defaultMediaDecoder;
    private final ImagesPlugin.ErrorHandler errorHandler;
    private final ExecutorService executorService;
    private final Handler handler;
    private final Map<String, MediaDecoder> mediaDecoders;
    private final ImagesPlugin.PlaceholderProvider placeholderProvider;
    private final Map<AsyncDrawable, Future<?>> requests;
    private final Map<String, SchemeHandler> schemeHandlers;

    public AsyncDrawableLoaderImpl(@NonNull AsyncDrawableLoaderBuilder asyncDrawableLoaderBuilder) {
        this(asyncDrawableLoaderBuilder, new Handler(Looper.getMainLooper()));
        Log.d(TAG, "AsyncDrawableLoaderImpl construct");
    }

    @VisibleForTesting
    public AsyncDrawableLoaderImpl(@NonNull AsyncDrawableLoaderBuilder asyncDrawableLoaderBuilder, @NonNull Handler handler) {
        this.requests = new HashMap(2);
        this.executorService = asyncDrawableLoaderBuilder.executorService;
        this.schemeHandlers = asyncDrawableLoaderBuilder.schemeHandlers;
        this.mediaDecoders = asyncDrawableLoaderBuilder.mediaDecoders;
        this.defaultMediaDecoder = asyncDrawableLoaderBuilder.defaultMediaDecoder;
        this.placeholderProvider = asyncDrawableLoaderBuilder.placeholderProvider;
        this.errorHandler = asyncDrawableLoaderBuilder.errorHandler;
        this.handler = handler;
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public void load(@NonNull AsyncDrawable asyncDrawable) {
        Log.d(TAG, "load drawable = " + asyncDrawable);
        if (this.requests.get(asyncDrawable) == null) {
            this.requests.put(asyncDrawable, execute(asyncDrawable));
        }
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public void cancel(@NonNull AsyncDrawable asyncDrawable) {
        Log.d(TAG, "cancel future");
        Future<?> futureRemove = this.requests.remove(asyncDrawable);
        if (futureRemove != null) {
            futureRemove.cancel(true);
        }
        this.handler.removeCallbacksAndMessages(asyncDrawable);
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    @Nullable
    public Drawable placeholder(@NonNull AsyncDrawable asyncDrawable) {
        ImagesPlugin.PlaceholderProvider placeholderProvider = this.placeholderProvider;
        if (placeholderProvider != null) {
            return placeholderProvider.providePlaceholder(asyncDrawable);
        }
        return null;
    }

    public Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    @NonNull
    private Future<?> execute(@NonNull final AsyncDrawable asyncDrawable) {
        Log.d(TAG, IMUSWeexWatchAdapter.RECORD_EXECUTE);
        return this.executorService.submit(new Runnable() { // from class: io.noties.markwon.image.AsyncDrawableLoaderImpl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$execute$0(asyncDrawable);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0195  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void lambda$execute$0(final AsyncDrawable asyncDrawable) {
        Drawable drawableHandleError;
        ImagesPlugin.ErrorHandler errorHandler;
        int intrinsicWidth;
        int intrinsicHeight;
        final BitmapDrawable bitmapDrawable;
        Rect bounds;
        String scheme;
        String destination = asyncDrawable.getDestination();
        Log.d(TAG, "run destination = " + destination);
        Uri uri = Uri.parse(destination);
        int lastKnownCanvasWidth = asyncDrawable.getLastKnownCanvasWidth();
        if (lastKnownCanvasWidth == 0) {
            lastKnownCanvasWidth = Utils.getScreenWidth();
        }
        float f = lastKnownCanvasWidth / MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TOTAL_CACHED_LEN;
        int i = (int) (360 * f);
        try {
            scheme = uri.getScheme();
        } catch (Throwable th) {
            th = th;
            drawableHandleError = null;
            errorHandler = this.errorHandler;
            if (errorHandler == null) {
                drawableHandleError = errorHandler.handleError(destination, th);
            } else {
                Log.e("MARKWON-IMAGE", "Error loading image: " + destination, th);
            }
            Log.d(TAG, "asyncDrawable.getLastKnownCanvasWidth() = " + asyncDrawable.getLastKnownCanvasWidth());
            intrinsicWidth = drawableHandleError.getIntrinsicWidth();
            intrinsicHeight = drawableHandleError.getIntrinsicHeight();
            int i2 = (int) (((float) MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) * f);
            Bitmap bitmapDrawableToBitmap = drawableToBitmap(drawableHandleError);
            Bitmap bitmapScaleAndCropCenter = scaleAndCropCenter(bitmapDrawableToBitmap, lastKnownCanvasWidth, i);
            if (intrinsicWidth >= intrinsicHeight) {
            }
            bounds = bitmapDrawable.getBounds();
            if (bounds != null) {
                DrawableUtils.applyIntrinsicBounds(bitmapDrawable);
            }
            Log.d(TAG, "SystemClock.uptimeMillis() = " + SystemClock.uptimeMillis());
            this.handler.postAtTime(new Runnable() { // from class: io.noties.markwon.image.AsyncDrawableLoaderImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(AsyncDrawableLoaderImpl.TAG, "postAtTime asyncDrawable Destination = " + asyncDrawable.getDestination());
                    Future future = (Future) AsyncDrawableLoaderImpl.this.requests.remove(asyncDrawable);
                    Log.d(AsyncDrawableLoaderImpl.TAG, "future = " + future + " out = " + bitmapDrawable + " asyncDrawable.isAttached() =" + asyncDrawable.isAttached());
                    if (future == null || bitmapDrawable == null || !asyncDrawable.isAttached()) {
                        return;
                    }
                    Log.d(AsyncDrawableLoaderImpl.TAG, "asyncDrawable.setResult(out)");
                    asyncDrawable.setResult(bitmapDrawable);
                }
            }, asyncDrawable, SystemClock.uptimeMillis());
            return;
        }
        if (TextUtils.isEmpty(scheme)) {
            throw new IllegalStateException("No scheme is found: " + destination);
        }
        SchemeHandler schemeHandler = this.schemeHandlers.get(scheme);
        if (schemeHandler != null) {
            Log.d(TAG, "schemeHandler.handle start ");
            ImageItem imageItemHandle = schemeHandler.handle(destination, uri, lastKnownCanvasWidth, i);
            Log.d(TAG, "schemeHandler.handle finish ");
            if (imageItemHandle.hasDecodingNeeded()) {
                ImageItem.WithDecodingNeeded asWithDecodingNeeded = imageItemHandle.getAsWithDecodingNeeded();
                try {
                    MediaDecoder mediaDecoder = this.mediaDecoders.get(asWithDecodingNeeded.contentType());
                    Log.d(TAG, "mediaDecoder = " + mediaDecoder + " withDecodingNeeded.contentType() = " + asWithDecodingNeeded.contentType());
                    if (mediaDecoder == null) {
                        mediaDecoder = this.defaultMediaDecoder;
                    }
                    if (mediaDecoder != null) {
                        drawableHandleError = mediaDecoder.decode(asWithDecodingNeeded.contentType(), asWithDecodingNeeded.inputStream());
                        try {
                            try {
                                asWithDecodingNeeded.inputStream().close();
                            } catch (IOException e) {
                                Log.e("MARKWON-IMAGE", "Error closing inputStream", e);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            errorHandler = this.errorHandler;
                            if (errorHandler == null) {
                            }
                        }
                    } else {
                        throw new IllegalStateException("No media-decoder is found: " + destination);
                    }
                } finally {
                }
            } else {
                Log.d(TAG, "getAsWithResult result");
                drawableHandleError = imageItemHandle.getAsWithResult().result();
            }
            Log.d(TAG, "asyncDrawable.getLastKnownCanvasWidth() = " + asyncDrawable.getLastKnownCanvasWidth());
            intrinsicWidth = drawableHandleError.getIntrinsicWidth();
            intrinsicHeight = drawableHandleError.getIntrinsicHeight();
            int i22 = (int) (((float) MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET) * f);
            Bitmap bitmapDrawableToBitmap2 = drawableToBitmap(drawableHandleError);
            Bitmap bitmapScaleAndCropCenter2 = scaleAndCropCenter(bitmapDrawableToBitmap2, lastKnownCanvasWidth, i);
            if (intrinsicWidth >= intrinsicHeight) {
                bitmapDrawable = new BitmapDrawable((Resources) null, getRoundedCornerBitmap(overlayBitmaps(setBitmapTransparency(bitmapScaleAndCropCenter2, 128), scaleAndCropHeightOverWidthBitmap(bitmapDrawableToBitmap2, i, i22)), 24));
            } else {
                bitmapDrawable = new BitmapDrawable((Resources) null, getRoundedCornerBitmap(bitmapScaleAndCropCenter2, 24));
            }
            bounds = bitmapDrawable.getBounds();
            if (bounds != null || bounds.isEmpty()) {
                DrawableUtils.applyIntrinsicBounds(bitmapDrawable);
            }
            Log.d(TAG, "SystemClock.uptimeMillis() = " + SystemClock.uptimeMillis());
            this.handler.postAtTime(new Runnable() { // from class: io.noties.markwon.image.AsyncDrawableLoaderImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    Log.d(AsyncDrawableLoaderImpl.TAG, "postAtTime asyncDrawable Destination = " + asyncDrawable.getDestination());
                    Future future = (Future) AsyncDrawableLoaderImpl.this.requests.remove(asyncDrawable);
                    Log.d(AsyncDrawableLoaderImpl.TAG, "future = " + future + " out = " + bitmapDrawable + " asyncDrawable.isAttached() =" + asyncDrawable.isAttached());
                    if (future == null || bitmapDrawable == null || !asyncDrawable.isAttached()) {
                        return;
                    }
                    Log.d(AsyncDrawableLoaderImpl.TAG, "asyncDrawable.setResult(out)");
                    asyncDrawable.setResult(bitmapDrawable);
                }
            }, asyncDrawable, SystemClock.uptimeMillis());
            return;
        }
        throw new IllegalStateException("No scheme-handler is found: " + destination);
    }

    public Bitmap setBitmapTransparency(Bitmap bitmap, int i) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAlpha(i);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        return bitmapCreateBitmap;
    }

    public Bitmap overlayBitmaps(Bitmap bitmap, Bitmap bitmap2) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), bitmap.getConfig());
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(bitmap2, (bitmap.getWidth() - bitmap2.getWidth()) / 2, (bitmap.getHeight() - bitmap2.getHeight()) / 2, (Paint) null);
        return bitmapCreateBitmap;
    }

    public Bitmap scaleAndCropCenter(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            return null;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(i / width, i2 / height);
        int iRound = Math.round(width * fMax);
        int iRound2 = Math.round(height * fMax);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, iRound, iRound2, true);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateScaledBitmap, (iRound - i) / 2, (iRound2 - i2) / 2, i, i2);
        if (bitmapCreateScaledBitmap != bitmap) {
            bitmapCreateScaledBitmap.recycle();
        }
        return bitmapCreateBitmap;
    }

    public Bitmap scaleAndCropHeightOverWidthBitmap(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float f = width;
        float fMax = Math.max(i / height, i2 / f);
        int iRound = Math.round(f * fMax);
        int iRound2 = Math.round(height * fMax);
        return Bitmap.createBitmap(Bitmap.createScaledBitmap(bitmap, iRound, iRound2, true), (iRound - i2) / 2, (iRound2 - i) / 2, i2, i);
    }

    public Bitmap getRoundedCornerBitmap(Bitmap bitmap, int i) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        Rect rect = new Rect(0, 0, width, height);
        RectF rectF = new RectF(rect);
        paint.setColor(-16777216);
        float f = i;
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }
}
