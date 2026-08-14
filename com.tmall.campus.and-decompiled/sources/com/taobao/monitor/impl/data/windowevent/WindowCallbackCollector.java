package com.taobao.monitor.impl.data.windowevent;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.Window;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy;
import com.taobao.monitor.impl.trace.DispatcherManager;
import com.taobao.monitor.impl.trace.IDispatcher;
import com.taobao.monitor.impl.trace.WindowEventDispatcher;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WindowCallbackCollector implements WindowCallbackProxy.DispatchEventListener, WindowCallbackProxy.WindowFocusChangedListener {
    public final Activity activity;
    public WindowEventDispatcher eventDispatcher;
    public WindowCallbackProxy proxy;
    public final List<WindowCallbackProxy.DispatchEventListener> uiThreadEventListeners = new ArrayList();
    public final List<WindowCallbackProxy.WindowFocusChangedListener> uiThreadFocusListeners = new ArrayList();

    public WindowCallbackCollector(Activity activity) {
        this.eventDispatcher = null;
        this.activity = activity;
        IDispatcher<?> dispatcher = APMContext.getDispatcher("WINDOW_EVENT_DISPATCHER");
        if (dispatcher instanceof WindowEventDispatcher) {
            this.eventDispatcher = (WindowEventDispatcher) dispatcher;
        }
    }

    public WindowCallbackCollector addWindowProxy() {
        Window.Callback callback;
        Activity activity = this.activity;
        if (activity == null) {
            return this;
        }
        Window window = activity.getWindow();
        if (window != null && this.proxy == null && (callback = window.getCallback()) != null) {
            this.proxy = new WindowCallbackProxy(callback);
            try {
                window.setCallback((Window.Callback) Proxy.newProxyInstance(getClass().getClassLoader(), new Class[]{Window.Callback.class}, this.proxy));
                DataLoggerUtils.log("WindowEventCollector", "Window.Callback proxy success.");
            } catch (Exception e) {
                e.printStackTrace();
                DataLoggerUtils.log("WindowEventCollector", "Window.Callback proxy fail.");
            }
        }
        WindowCallbackProxy windowCallbackProxy = this.proxy;
        if (windowCallbackProxy != null) {
            windowCallbackProxy.addEventListenerIfAbsent(this);
            this.proxy.addFocusListenerIfAbsent(this);
        }
        return this;
    }

    public void addUiThreadWindowEventListener(WindowCallbackProxy.DispatchEventListener dispatchEventListener) {
        if (dispatchEventListener != null) {
            this.uiThreadEventListeners.add(dispatchEventListener);
        }
    }

    public void removeUiThreadWindowEventListener(WindowCallbackProxy.DispatchEventListener dispatchEventListener) {
        if (dispatchEventListener != null) {
            this.uiThreadEventListeners.remove(dispatchEventListener);
        }
    }

    public void addUiThreadWindowFocusListener(WindowCallbackProxy.WindowFocusChangedListener windowFocusChangedListener) {
        if (windowFocusChangedListener != null) {
            this.uiThreadFocusListeners.add(windowFocusChangedListener);
        }
    }

    public void removeUiThreadWindowFocusListener(WindowCallbackProxy.WindowFocusChangedListener windowFocusChangedListener) {
        if (windowFocusChangedListener != null) {
            this.uiThreadFocusListeners.remove(windowFocusChangedListener);
        }
    }

    public void clearListener() {
        WindowCallbackProxy windowCallbackProxy = this.proxy;
        if (windowCallbackProxy != null) {
            windowCallbackProxy.removeEventListener(this);
        }
        this.uiThreadEventListeners.clear();
        this.uiThreadFocusListeners.clear();
    }

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchTouchEvent(int i, float f, float f2, long j) {
        if (!DispatcherManager.isEmpty(this.eventDispatcher)) {
            this.eventDispatcher.onTouch(this.activity, i, f, f2, j);
        }
        Iterator<WindowCallbackProxy.DispatchEventListener> it = this.uiThreadEventListeners.iterator();
        while (it.hasNext()) {
            it.next().dispatchTouchEvent(i, f, f2, j);
        }
    }

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.DispatchEventListener
    public void dispatchKeyEvent(KeyEvent keyEvent) {
        if (!DispatcherManager.isEmpty(this.eventDispatcher)) {
            this.eventDispatcher.onKey(this.activity, keyEvent, TimeUtils.currentTimeMillis());
        }
        Iterator<WindowCallbackProxy.DispatchEventListener> it = this.uiThreadEventListeners.iterator();
        while (it.hasNext()) {
            it.next().dispatchKeyEvent(keyEvent);
        }
    }

    @Override // com.taobao.monitor.impl.data.windowevent.WindowCallbackProxy.WindowFocusChangedListener
    public void onWindowFocusChanged(boolean z) {
        Iterator<WindowCallbackProxy.WindowFocusChangedListener> it = this.uiThreadFocusListeners.iterator();
        while (it.hasNext()) {
            it.next().onWindowFocusChanged(z);
        }
    }
}
