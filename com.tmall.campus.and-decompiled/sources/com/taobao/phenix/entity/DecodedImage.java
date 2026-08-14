package com.taobao.phenix.entity;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.taobao.pexode.animate.AnimatedImage;
import com.taobao.rxm.common.Releasable;

/* JADX INFO: loaded from: classes6.dex */
public class DecodedImage implements Releasable {
    public final Bitmap mBitmap;
    public final Rect mBitmapPadding;
    public EncodedImage mEncodedImage;
    public boolean mSkipCache;
    public final int mType;

    public AnimatedImage getAnimatedImage() {
        return null;
    }

    public DecodedImage(EncodedImage encodedImage, Bitmap bitmap) {
        this(encodedImage, bitmap, null, null);
    }

    public DecodedImage(EncodedImage encodedImage, Bitmap bitmap, AnimatedImage animatedImage, Rect rect) {
        this(encodedImage, bitmap, animatedImage, rect, false);
    }

    public DecodedImage(EncodedImage encodedImage, Bitmap bitmap, AnimatedImage animatedImage, Rect rect, boolean z) {
        if (bitmap != null) {
            this.mType = 1;
        } else {
            this.mType = 2;
        }
        this.mEncodedImage = encodedImage;
        this.mBitmap = bitmap;
        this.mBitmapPadding = rect;
        this.mSkipCache = z;
    }

    public boolean needCached() {
        EncodedImage encodedImage = this.mEncodedImage;
        return (encodedImage == null || encodedImage.completed) && !this.mSkipCache;
    }

    public boolean skipCache() {
        return this.mSkipCache;
    }

    public EncodedImage getEncodedImage() {
        return this.mEncodedImage;
    }

    public Bitmap getBitmap() {
        return this.mBitmap;
    }

    public Rect getBitmapPadding() {
        return this.mBitmapPadding;
    }

    public boolean isStaticBitmap() {
        return this.mType == 1;
    }

    public boolean isAvailable() {
        return this.mType == 1 && this.mBitmap != null;
    }

    @Override // com.taobao.rxm.common.Releasable
    public void release() {
        EncodedImage encodedImage = this.mEncodedImage;
        if (encodedImage != null) {
            encodedImage.release();
        }
    }

    public String toString() {
        return "DecodedImage(type=" + this.mType + ", bitmap=" + this.mBitmap + ", animated=" + ((Object) null) + ")";
    }
}
