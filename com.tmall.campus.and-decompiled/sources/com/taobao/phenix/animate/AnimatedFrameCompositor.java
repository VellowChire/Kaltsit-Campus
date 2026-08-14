package com.taobao.phenix.animate;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.taobao.pexode.animate.AnimatedDrawableFrameInfo;
import com.taobao.pexode.animate.AnimatedImage;

/* JADX INFO: loaded from: classes6.dex */
public class AnimatedFrameCompositor {
    public final AnimatedFramesBuffer mAnimatedFramesBuffer;
    public String mDrawableId;
    public final AnimatedDrawableFrameInfo[] mFrameInfos;
    public Bitmap mTempRenderBitmap;

    public enum CompositedFrameRenderingType {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT
    }

    public AnimatedFrameCompositor(AnimatedImage animatedImage, AnimatedFramesBuffer animatedFramesBuffer, String str) {
        this.mDrawableId = str;
        throw null;
    }

    public AnimatedDrawableFrameInfo getFrameInfoAt(int i) {
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[i];
        return null;
    }

    public synchronized void dropCaches() {
        this.mTempRenderBitmap = null;
    }

    public void renderFrame(int i, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        int iPrepareWithClosestCompositedFrame = isKeyFrame(i) ? i : prepareWithClosestCompositedFrame(i - 1, canvas);
        if (iPrepareWithClosestCompositedFrame < i) {
            AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[iPrepareWithClosestCompositedFrame];
            throw null;
        }
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo2 = this.mFrameInfos[i];
        throw null;
    }

    /* JADX INFO: renamed from: com.taobao.phenix.animate.AnimatedFrameCompositor$1 */
    public static /* synthetic */ class C208271 {

        /* JADX INFO: renamed from: $SwitchMap$com$taobao$phenix$animate$AnimatedFrameCompositor$CompositedFrameRenderingType */
        public static final /* synthetic */ int[] f71301x8b084c13;

        static {
            int[] iArr = new int[CompositedFrameRenderingType.values().length];
            f71301x8b084c13 = iArr;
            try {
                iArr[CompositedFrameRenderingType.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f71301x8b084c13[CompositedFrameRenderingType.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f71301x8b084c13[CompositedFrameRenderingType.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f71301x8b084c13[CompositedFrameRenderingType.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public final int prepareWithClosestCompositedFrame(int i, Canvas canvas) {
        while (i >= 0) {
            int i2 = C208271.f71301x8b084c13[getCompositedFrameRenderingType(i).ordinal()];
            if (i2 == 1) {
                AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[i];
                Bitmap cachedBitmapAt = this.mAnimatedFramesBuffer.getCachedBitmapAt(i);
                if (cachedBitmapAt != null) {
                    canvas.drawBitmap(cachedBitmapAt, 0.0f, 0.0f, (Paint) null);
                    this.mAnimatedFramesBuffer.freeBitmap(cachedBitmapAt);
                    throw null;
                }
                if (isKeyFrame(i)) {
                    return i;
                }
            } else {
                if (i2 == 2) {
                    return i + 1;
                }
                if (i2 == 3) {
                    return i;
                }
            }
            i--;
        }
        return 0;
    }

    public final CompositedFrameRenderingType getCompositedFrameRenderingType(int i) {
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo = this.mFrameInfos[i];
        throw null;
    }

    public final boolean isKeyFrame(int i) {
        if (i == 0) {
            return true;
        }
        AnimatedDrawableFrameInfo[] animatedDrawableFrameInfoArr = this.mFrameInfos;
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo = animatedDrawableFrameInfoArr[i];
        AnimatedDrawableFrameInfo animatedDrawableFrameInfo2 = animatedDrawableFrameInfoArr[i - 1];
        throw null;
    }
}
