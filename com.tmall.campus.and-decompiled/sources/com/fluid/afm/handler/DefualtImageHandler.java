package com.fluid.afm.handler;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.fluid.afm.ContextHolder;
import com.fluid.afm.func.Callback;
import java.io.BufferedInputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes4.dex */
public class DefualtImageHandler implements ImageHandler {
    @Override // com.fluid.afm.handler.ImageHandler
    public void loadImage(final Context context, final String str, final Callback<Drawable> callback) {
        EventHandlerManager.getBackgroundTaskHandler().execute(new Runnable() { // from class: com.fluid.afm.handler.DefualtImageHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadImage$0(context, str, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadImage$0(Context context, String str, Callback callback) {
        Drawable drawableLoadImageSync = loadImageSync(context, str);
        if (drawableLoadImageSync != null) {
            callback.onSuccess(drawableLoadImageSync);
        } else {
            callback.onFail();
        }
    }

    @Override // com.fluid.afm.handler.ImageHandler
    public void loadImage(final Context context, final String str, final int i, final int i2, final Callback<Drawable> callback) {
        EventHandlerManager.getBackgroundTaskHandler().execute(new Runnable() { // from class: com.fluid.afm.handler.DefualtImageHandler$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$loadImage$1(i, i2, context, str, callback);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadImage$1(int i, int i2, Context context, String str, Callback callback) {
        Drawable drawableLoadImageSync;
        if (i > 0 && i2 > 0) {
            drawableLoadImageSync = loadImageSync(context, str, i, i2);
        } else {
            drawableLoadImageSync = loadImageSync(context, str);
        }
        if (drawableLoadImageSync != null) {
            callback.onSuccess(drawableLoadImageSync);
        } else {
            callback.onFail();
        }
    }

    @Override // com.fluid.afm.handler.ImageHandler
    public Drawable loadImageSync(Context context, String str) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                return null;
            }
            return new BitmapDrawable(ContextHolder.getContext().getResources(), BitmapFactory.decodeStream(new BufferedInputStream(httpURLConnection.getInputStream())));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.fluid.afm.handler.ImageHandler
    public Drawable loadImageSync(Context context, String str, int i, int i2) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode < 200 || responseCode >= 300) {
                return null;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new BufferedInputStream(httpURLConnection.getInputStream()));
            if (i > 0 && i2 > 0 && (bitmapDecodeStream.getWidth() != i || bitmapDecodeStream.getHeight() != i2)) {
                int width = bitmapDecodeStream.getWidth();
                float height = bitmapDecodeStream.getHeight();
                float f = width;
                float fMax = Math.max(i2 / height, i / f);
                int iRound = Math.round(f * fMax);
                int iRound2 = Math.round(height * fMax);
                bitmapDecodeStream = Bitmap.createBitmap(Bitmap.createScaledBitmap(bitmapDecodeStream, iRound, iRound2, true), (iRound - i) / 2, (iRound2 - i2) / 2, i, i2);
            }
            return new BitmapDrawable(ContextHolder.getContext().getResources(), bitmapDecodeStream);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }
}
