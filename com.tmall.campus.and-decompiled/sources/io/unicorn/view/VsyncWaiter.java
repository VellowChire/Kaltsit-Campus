package io.unicorn.view;

import android.annotation.TargetApi;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.Choreographer;
import androidx.annotation.NonNull;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import io.unicorn.embedding.engine.FlutterJNI;

/* JADX INFO: loaded from: classes8.dex */
public class VsyncWaiter {
    private static VsyncWaiter instance;
    private static DisplayListener listener;
    private long refreshPeriodNanos = -1;
    private FrameCallback frameCallback = new FrameCallback(0);
    private final FlutterJNI.AsyncWaitForVsyncDelegate asyncWaitForVsyncDelegate = new FlutterJNI.AsyncWaitForVsyncDelegate() { // from class: io.unicorn.view.VsyncWaiter.1
        private Choreographer.FrameCallback obtainFrameCallback(long j) {
            if (VsyncWaiter.this.frameCallback != null) {
                VsyncWaiter.this.frameCallback.cookie = j;
                FrameCallback frameCallback = VsyncWaiter.this.frameCallback;
                VsyncWaiter.this.frameCallback = null;
                return frameCallback;
            }
            return VsyncWaiter.this.new FrameCallback(j);
        }

        @Override // io.unicorn.embedding.engine.FlutterJNI.AsyncWaitForVsyncDelegate
        public void asyncWaitForVsync(long j) {
            Choreographer.getInstance().postFrameCallback(obtainFrameCallback(j));
        }
    };

    @TargetApi(17)
    public class DisplayListener implements DisplayManager.DisplayListener {
        private DisplayManager displayManager;

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int i) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int i) {
        }

        public DisplayListener(DisplayManager displayManager) {
            this.displayManager = displayManager;
        }

        public void register() {
            try {
                this.displayManager.registerDisplayListener(this, null);
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int i) {
            if (i == 0) {
                float refreshRate = this.displayManager.getDisplay(0).getRefreshRate();
                VsyncWaiter.this.refreshPeriodNanos = (long) (1.0E9d / ((double) refreshRate));
                try {
                    FlutterJNI.setRefreshRateFPS(refreshRate);
                } catch (UnsatisfiedLinkError e) {
                    Log.e(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "call jni exception: ", e);
                    this.displayManager.unregisterDisplayListener(this);
                }
            }
        }
    }

    @NonNull
    public static VsyncWaiter getInstance(float f) {
        if (instance == null) {
            instance = new VsyncWaiter();
        }
        FlutterJNI.setRefreshRateFPS(f);
        VsyncWaiter vsyncWaiter = instance;
        vsyncWaiter.refreshPeriodNanos = (long) (1.0E9d / ((double) f));
        return vsyncWaiter;
    }

    @NonNull
    @TargetApi(17)
    public static VsyncWaiter getInstance(@NonNull DisplayManager displayManager) {
        if (instance == null) {
            instance = new VsyncWaiter();
        }
        if (listener == null) {
            VsyncWaiter vsyncWaiter = instance;
            vsyncWaiter.getClass();
            DisplayListener displayListener = vsyncWaiter.new DisplayListener(displayManager);
            listener = displayListener;
            displayListener.register();
        }
        if (instance.refreshPeriodNanos == -1) {
            float refreshRate = displayManager.getDisplay(0).getRefreshRate();
            instance.refreshPeriodNanos = (long) (1.0E9d / ((double) refreshRate));
            FlutterJNI.setRefreshRateFPS(refreshRate);
        }
        return instance;
    }

    public class FrameCallback implements Choreographer.FrameCallback {
        private long cookie;

        public FrameCallback(long j) {
            this.cookie = j;
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            long jNanoTime = System.nanoTime() - j;
            FlutterJNI.nativeOnVsync(jNanoTime < 0 ? 0L : jNanoTime, VsyncWaiter.this.refreshPeriodNanos, this.cookie);
            VsyncWaiter.this.frameCallback = this;
        }
    }

    private VsyncWaiter() {
    }

    public void init() {
        FlutterJNI.setAsyncWaitForVsyncDelegate(this.asyncWaitForVsyncDelegate);
    }
}
