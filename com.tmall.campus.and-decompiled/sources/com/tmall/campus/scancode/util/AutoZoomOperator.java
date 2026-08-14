package com.tmall.campus.scancode.util;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.tmall.campus.scancode.activity.ToolsCaptureActivity;

/* JADX INFO: loaded from: classes7.dex */
public class AutoZoomOperator {
    public static final Handler handler = new Handler(Looper.getMainLooper());
    public final int MaxIndex = 10;
    public volatile boolean disableConitueZoom;
    public ToolsCaptureActivity mActivity;

    public AutoZoomOperator(ToolsCaptureActivity toolsCaptureActivity) {
        this.mActivity = toolsCaptureActivity;
    }

    public void clearActivity() {
        this.mActivity = null;
    }

    public void startAutoZoom(float f, int i) {
        Log.d("AutoZoomOperator", "startAutoZoom : rate is " + f + ", curIndex is " + i);
        if (f < 0.0f || this.disableConitueZoom || i >= 10) {
            this.disableConitueZoom = false;
        } else {
            this.disableConitueZoom = true;
            invalidate(0, (int) f);
        }
    }

    public final void setZoom(int i, int i2, int i3) {
        ToolsCaptureActivity toolsCaptureActivity = this.mActivity;
        if (toolsCaptureActivity == null) {
            return;
        }
        toolsCaptureActivity.setZoom(i);
        invalidate(i2 + 1, i3);
    }

    public final void invalidate(final int i, final int i2) {
        handler.postDelayed(new Runnable() { // from class: com.tmall.campus.scancode.util.AutoZoomOperator$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$invalidate$0(i, i2);
            }
        }, 20L);
    }

    public final /* synthetic */ void lambda$invalidate$0(int i, int i2) {
        if (i < 10) {
            setZoom(((int) ((i2 * 1.0f) / 10.0f)) * (i + 1), i, i2);
        } else {
            this.disableConitueZoom = false;
        }
    }
}
