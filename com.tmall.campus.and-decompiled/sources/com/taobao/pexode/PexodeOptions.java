package com.taobao.pexode;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.util.TypedValue;
import com.taobao.pexode.mimetype.MimeType;

/* JADX INFO: loaded from: classes6.dex */
public class PexodeOptions {
    public static final Bitmap.Config CONFIG = Bitmap.Config.ARGB_8888;
    public static boolean sEnabledCancellability = true;
    public boolean allowDegrade2NoAshmem;
    public boolean allowDegrade2NoInBitmap;
    public boolean allowDegrade2System;
    public volatile boolean cancelled;
    public volatile long cancelledPtr;
    public boolean enableAshmem;
    public boolean forceSkipCache;
    public boolean forceStaticIfAnimation;
    public boolean fromLocal;
    public Bitmap inBitmap;
    public boolean incrementalDecode;
    public boolean justDecodeBounds;
    public int lastSampleSize;
    public boolean outAlpha;
    public MimeType outMimeType;
    public Rect outPadding;
    public TypedValue resourceValue;
    public int sampleSize;
    public byte[] tempHeaderBuffer;
    public BitmapFactory.Options uponSysOptions;
    public int outWidth = -1;
    public int outHeight = -1;
    public boolean outIcc = false;

    private native void nativeRequestCancel(long j);

    public synchronized void setUponSysOptions(BitmapFactory.Options options) {
        this.uponSysOptions = options;
    }

    public synchronized boolean requestCancel() {
        if (sEnabledCancellability) {
            this.cancelled = true;
            BitmapFactory.Options options = this.uponSysOptions;
            if (options != null) {
                options.requestCancelDecode();
                return true;
            }
            if (this.cancelledPtr != 0) {
                nativeRequestCancel(this.cancelledPtr);
                this.cancelledPtr = 0L;
                return true;
            }
        }
        return false;
    }

    public boolean isSizeAvailable() {
        return this.outWidth > 0 && this.outHeight > 0;
    }

    public void finalize() {
        try {
            if (this.tempHeaderBuffer != null) {
                DecodeHelper.instance().releaseBytes(this.tempHeaderBuffer);
            }
            super.finalize();
        } catch (Throwable unused) {
        }
    }
}
