package com.fluid.afm.icon;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.fluid.afm.func.Callback;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.Utils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class DrawableWrapper {
    private static final String TAG = "DrawableWrapper";
    private boolean isLoaded;
    private final ConcurrentHashMap<Integer, LoadImageCallback> mCallbackMaps = new ConcurrentHashMap<>();
    public Data mData;
    private Drawable mDrawable;

    public DrawableWrapper(Data data) {
        this.mData = data;
    }

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    public void load(Context context, LoadImageCallback loadImageCallback) {
        if (this.isLoaded) {
            Drawable drawable = this.mDrawable;
            if (drawable != null) {
                loadImageCallback.onSuccess(drawable);
                return;
            } else {
                this.mCallbackMaps.put(Integer.valueOf(loadImageCallback.hashCode()), loadImageCallback);
                return;
            }
        }
        this.mCallbackMaps.put(Integer.valueOf(loadImageCallback.hashCode()), loadImageCallback);
        this.isLoaded = true;
        Data data = this.mData;
        Utils.loadImageAsyn(context, data.url, data.width, data.height, new IconCallback(this));
    }

    public void onLoadSuccess(Drawable drawable) {
        if (drawable == null) {
            onLoadFailed();
            return;
        }
        MDLogger.m55716i(TAG, "load success. url=" + this.mData.url);
        try {
            if ((drawable instanceof BitmapDrawable) && ((BitmapDrawable) drawable).getBitmap() != null) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create((Resources) null, bitmap);
                roundedBitmapDrawableCreate.setCornerRadius(this.mData.round ? bitmap.getWidth() / 2.0f : 0.0f);
                roundedBitmapDrawableCreate.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
                this.mDrawable = roundedBitmapDrawableCreate;
            } else {
                this.mDrawable = drawable;
            }
        } catch (Throwable th) {
            MDLogger.m55715e(TAG, th);
            this.mDrawable = drawable;
        }
        Iterator<LoadImageCallback> it = this.mCallbackMaps.values().iterator();
        while (it.hasNext()) {
            it.next().onSuccess(drawable);
        }
    }

    public void onLoadFailed() {
        this.isLoaded = false;
        MDLogger.m55713e(TAG, "load failed. url=" + this.mData.url);
    }

    public void cancel(LoadImageCallback loadImageCallback) {
        if (loadImageCallback != null) {
            this.mCallbackMaps.remove(Integer.valueOf(loadImageCallback.hashCode()));
        }
        LoadIconUtil.check();
    }

    public static class Data {
        public int height;
        public boolean round;
        public String url;
        public int width;

        public Data(String str, int i, int i2, boolean z) {
            this.url = str;
            this.width = i;
            this.height = i2;
            this.round = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Data)) {
                return false;
            }
            Data data = (Data) obj;
            return this.width == data.width && this.height == data.height && Objects.equals(this.url, data.url) && this.round == data.round;
        }

        public int hashCode() {
            return Objects.hash(this.url, Integer.valueOf(this.width), Integer.valueOf(this.height));
        }
    }

    public static class IconCallback implements Callback<Drawable> {
        WeakReference<DrawableWrapper> mReference;

        public IconCallback(DrawableWrapper drawableWrapper) {
            this.mReference = new WeakReference<>(drawableWrapper, LoadIconUtil.QUEUE);
        }

        @Override // com.fluid.afm.func.Callback
        public void onSuccess(Drawable drawable) {
            if (this.mReference.get() != null) {
                this.mReference.get().onLoadSuccess(drawable);
            }
        }

        @Override // com.fluid.afm.func.Callback
        public void onFail() {
            if (this.mReference.get() != null) {
                this.mReference.get().onLoadFailed();
            }
        }
    }
}
