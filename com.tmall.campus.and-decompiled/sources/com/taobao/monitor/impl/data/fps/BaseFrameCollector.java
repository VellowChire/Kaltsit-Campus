package com.taobao.monitor.impl.data.fps;

import android.app.Activity;
import android.hardware.display.DisplayManager;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.common.Global;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackCollector;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.processor.custom.Page;
import com.taobao.monitor.procedure.IPage;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseFrameCollector implements DisplayManager.DisplayListener, WindowCallbackProxy.DispatchEventListener {
    public int mActivityDisplayId;
    public final WeakReference<Activity> mActivityWeakRef;
    public volatile float mChangeableFrameStandardCost;
    public final WeakReference<WindowCallbackCollector> mWindowEventCollectorRef;
    public Map<Page, Long> listenPages = new HashMap();
    public boolean registeredDisplayListener = false;
    public long downTime = 0;
    public float DownX = 0.0f;
    public float DownY = 0.0f;
    public float moveX = 0.0f;
    public float moveY = 0.0f;

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchKeyEvent(KeyEvent keyEvent) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayRemoved(int i) {
    }

    public BaseFrameCollector(Activity activity, WindowCallbackCollector windowCallbackCollector) {
        Display defaultDisplay;
        this.mActivityWeakRef = new WeakReference<>(activity);
        this.mWindowEventCollectorRef = new WeakReference<>(windowCallbackCollector);
        this.mChangeableFrameStandardCost = 16.666666f;
        WindowManager windowManager = activity.getWindowManager();
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return;
        }
        this.mActivityDisplayId = defaultDisplay.getDisplayId();
        if (DynamicConstants.useNewStandard) {
            this.mChangeableFrameStandardCost = 1000.0f / defaultDisplay.getRefreshRate();
        }
    }

    public float getFrameStandardCostMs() {
        return this.mChangeableFrameStandardCost;
    }

    public void onStart() {
        addDisplayListener(this.mActivityWeakRef.get());
        WindowCallbackCollector windowCallbackCollector = this.mWindowEventCollectorRef.get();
        if (windowCallbackCollector != null) {
            windowCallbackCollector.addUiThreadWindowEventListener(this);
        }
    }

    public void addListenPage(IPage iPage) {
        if (!(iPage instanceof Page) || this.listenPages.containsKey(iPage)) {
            return;
        }
        this.listenPages.put((Page) iPage, Long.valueOf(System.nanoTime() / C11367C.MICROS_PER_SECOND));
    }

    public void removeListenPage(IPage iPage) {
        if (iPage instanceof Page) {
            this.listenPages.remove((Page) iPage);
        }
    }

    public void onEnd() {
        Activity activity = this.mActivityWeakRef.get();
        if (activity != null && this.registeredDisplayListener) {
            removeDisplayListener(activity);
        }
        WindowCallbackCollector windowCallbackCollector = this.mWindowEventCollectorRef.get();
        if (windowCallbackCollector != null) {
            windowCallbackCollector.removeUiThreadWindowEventListener(this);
        }
        if (this.listenPages.size() > 0) {
            for (Page page : new HashSet(this.listenPages.keySet())) {
                if (page != null) {
                    removeListenPage(page);
                }
            }
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public void onDisplayChanged(int i) {
        Activity activity;
        DisplayManager displayManager;
        Display display;
        if (DynamicConstants.needFixedScrollHitchThreshold || this.mActivityDisplayId != i || (activity = this.mActivityWeakRef.get()) == null || (displayManager = (DisplayManager) activity.getSystemService("display")) == null || (display = displayManager.getDisplay(i)) == null) {
            return;
        }
        this.mChangeableFrameStandardCost = (float) (1000.0d / ((double) display.getRefreshRate()));
    }

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchTouchEvent(int i, float f, float f2, long j) {
        if (i == 0) {
            this.downTime = j;
            this.DownX = f;
            this.DownY = f2;
            this.moveX = 0.0f;
            this.moveY = 0.0f;
            return;
        }
        if (i != 1) {
            if (i == 2) {
                this.moveX += Math.abs(f - this.DownX);
                this.moveY += Math.abs(f2 - this.DownY);
                this.DownX = f;
                this.DownY = f2;
                return;
            }
            if (i != 3) {
                return;
            }
        }
        this.downTime = 0L;
    }

    public static void addScrollChangedListener(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        ViewTreeObserver viewTreeObserver;
        if (activity == null || onScrollChangedListener == null || (viewTreeObserver = getViewTreeObserver(activity)) == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.addOnScrollChangedListener(onScrollChangedListener);
    }

    public static void removeScrollChangedListener(Activity activity, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener) {
        ViewTreeObserver viewTreeObserver;
        if (activity == null || onScrollChangedListener == null || (viewTreeObserver = getViewTreeObserver(activity)) == null) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(onScrollChangedListener);
    }

    @Nullable
    public static ViewTreeObserver getViewTreeObserver(Activity activity) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return null;
        }
        return decorView.getViewTreeObserver();
    }

    public static void addFrameMetricsAvailableListener(Activity activity, FrameMetricsApi24Impl frameMetricsApi24Impl) {
        Window window;
        View decorView;
        if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null || !decorView.getViewTreeObserver().isAlive() || frameMetricsApi24Impl == null) {
            return;
        }
        window.addOnFrameMetricsAvailableListener(frameMetricsApi24Impl, Global.instance().frameMetricsHandler());
    }

    public static void removeFrameMetricsListener(Activity activity, Window.OnFrameMetricsAvailableListener onFrameMetricsAvailableListener) {
        Window window;
        if (onFrameMetricsAvailableListener == null || activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.removeOnFrameMetricsAvailableListener(onFrameMetricsAvailableListener);
    }

    public void addDisplayListener(Activity activity) {
        DisplayManager displayManager = (DisplayManager) activity.getSystemService("display");
        if (displayManager == null) {
            return;
        }
        displayManager.registerDisplayListener(this, Global.instance().frameMetricsHandler());
        this.registeredDisplayListener = true;
    }

    public void removeDisplayListener(Activity activity) {
        DisplayManager displayManager;
        if (activity == null || (displayManager = (DisplayManager) activity.getSystemService("display")) == null) {
            return;
        }
        displayManager.unregisterDisplayListener(this);
    }
}
