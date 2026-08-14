package com.taobao.monitor.impl.data.windowevent;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import com.taobao.monitor.impl.util.TimeUtils;
import com.taobao.monitor.logger.DataLoggerUtils;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WindowCallbackProxy implements InvocationHandler {
    public final Window.Callback real;
    public final List<DispatchEventListener> listeners = new ArrayList(2);
    public final List<WindowFocusChangedListener> windowFocusListeners = new ArrayList(2);

    public interface DispatchEventListener {
        void dispatchKeyEvent(KeyEvent keyEvent);

        void dispatchTouchEvent(int i, float f, float f2, long j);
    }

    public interface WindowFocusChangedListener {
        void onWindowFocusChanged(boolean z);
    }

    public WindowCallbackProxy(Window.Callback callback) {
        this.real = callback;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        String name = method.getName();
        if ("dispatchTouchEvent".equals(name)) {
            if (objArr != null && objArr.length >= 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof MotionEvent) {
                    MotionEvent motionEvent = (MotionEvent) obj2;
                    int action = motionEvent.getAction();
                    float fSafeGetX = safeGetX(motionEvent);
                    float fSafeGetY = safeGetY(motionEvent);
                    long jCurrentTimeMillis = TimeUtils.currentTimeMillis();
                    for (DispatchEventListener dispatchEventListener : this.listeners) {
                        if (fSafeGetX > 0.0f && fSafeGetY > 0.0f) {
                            dispatchEventListener.dispatchTouchEvent(action, fSafeGetX, fSafeGetY, jCurrentTimeMillis);
                        }
                    }
                }
            }
        } else if ("dispatchKeyEvent".equals(name)) {
            if (objArr != null && objArr.length >= 1) {
                Object obj3 = objArr[0];
                if (obj3 instanceof KeyEvent) {
                    Iterator<DispatchEventListener> it = this.listeners.iterator();
                    while (it.hasNext()) {
                        it.next().dispatchKeyEvent((KeyEvent) obj3);
                    }
                }
            }
        } else if ("onWindowFocusChanged".equals(name) && objArr != null && objArr.length >= 1) {
            Object obj4 = objArr[0];
            if (obj4 instanceof Boolean) {
                Iterator<WindowFocusChangedListener> it2 = this.windowFocusListeners.iterator();
                while (it2.hasNext()) {
                    it2.next().onWindowFocusChanged(((Boolean) obj4).booleanValue());
                }
            }
        }
        try {
            try {
                return method.invoke(this.real, objArr);
            } catch (InvocationTargetException e) {
                e = e;
                if ("dispatchTouchEvent".equals(name) && (method.getReturnType().equals(Boolean.TYPE) || method.getReturnType().equals(Boolean.class))) {
                    return Boolean.FALSE;
                }
                throw e.getTargetException();
            }
        } catch (InvocationTargetException e2) {
            e = e2;
        }
    }

    public final float safeGetX(MotionEvent motionEvent) {
        try {
            return motionEvent.getX();
        } catch (IllegalArgumentException e) {
            DataLoggerUtils.log("WindowCallbackProxy", e);
            return -1.0f;
        }
    }

    public final float safeGetY(MotionEvent motionEvent) {
        try {
            return motionEvent.getY();
        } catch (IllegalArgumentException e) {
            DataLoggerUtils.log("WindowCallbackProxy", e);
            return -1.0f;
        }
    }

    public void addEventListenerIfAbsent(DispatchEventListener dispatchEventListener) {
        if (this.listeners.contains(dispatchEventListener)) {
            return;
        }
        this.listeners.add(dispatchEventListener);
    }

    public void removeEventListener(DispatchEventListener dispatchEventListener) {
        this.listeners.remove(dispatchEventListener);
    }

    public void addFocusListenerIfAbsent(WindowFocusChangedListener windowFocusChangedListener) {
        if (this.windowFocusListeners.contains(windowFocusChangedListener)) {
            return;
        }
        this.windowFocusListeners.add(windowFocusChangedListener);
    }
}
