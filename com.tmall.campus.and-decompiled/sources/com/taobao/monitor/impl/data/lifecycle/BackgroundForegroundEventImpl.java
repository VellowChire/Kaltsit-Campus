package com.taobao.monitor.impl.data.lifecycle;

import android.os.Handler;
import com.taobao.application.common.IApmEventListener;
import com.taobao.application.common.data.BackgroundForegroundHelper;
import com.taobao.application.common.impl.ApmImpl;

/* JADX INFO: loaded from: classes6.dex */
public class BackgroundForegroundEventImpl {
    public final BackgroundForegroundHelper backgroundForegroundHelper = new BackgroundForegroundHelper();
    public final IApmEventListener apmEventListener = ApmImpl.instance().getApmEventListenerGroup();
    public boolean isInBackground = false;
    public final Runnable fullBackgroundRunnable = new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.BackgroundForegroundEventImpl.1
        @Override // java.lang.Runnable
        public void run() {
            if (BackgroundForegroundEventImpl.this.isInBackground) {
                BackgroundForegroundEventImpl.this.backgroundForegroundHelper.setIsInFullBackground(true);
            }
        }
    };
    public final Runnable lightBackgroundRunnable = new Runnable() { // from class: com.taobao.monitor.impl.data.lifecycle.BackgroundForegroundEventImpl.2
        @Override // java.lang.Runnable
        public void run() {
            if (BackgroundForegroundEventImpl.this.isInBackground) {
                BackgroundForegroundEventImpl.this.apmEventListener.onEvent(50);
            }
        }
    };

    public void init() {
        this.isInBackground = true;
        this.backgroundForegroundHelper.setIsInBackground(true);
        ApmImpl.instance().getAsyncHandler().postDelayed(this.fullBackgroundRunnable, 300000L);
    }

    public void background2Foreground() {
        this.isInBackground = false;
        this.backgroundForegroundHelper.setIsInBackground(false);
        this.backgroundForegroundHelper.setIsInFullBackground(false);
        this.apmEventListener.onEvent(2);
        Handler asyncHandler = ApmImpl.instance().getAsyncHandler();
        asyncHandler.removeCallbacks(this.fullBackgroundRunnable);
        asyncHandler.removeCallbacks(this.lightBackgroundRunnable);
    }

    public void foreground2Background() {
        this.isInBackground = true;
        this.backgroundForegroundHelper.setIsInBackground(true);
        this.apmEventListener.onEvent(1);
        Handler asyncHandler = ApmImpl.instance().getAsyncHandler();
        asyncHandler.postDelayed(this.fullBackgroundRunnable, 300000L);
        asyncHandler.postDelayed(this.lightBackgroundRunnable, 10000L);
    }
}
