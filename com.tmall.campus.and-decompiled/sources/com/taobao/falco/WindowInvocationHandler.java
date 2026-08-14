package com.taobao.falco;

import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Window;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public class WindowInvocationHandler implements InvocationHandler {
    public final DispatchEventListener listener;
    public final Window.Callback real;

    public interface DispatchEventListener {
        void dispatchKeyEvent(KeyEvent keyEvent);

        void dispatchTouchEvent(int i, float f, float f2, long j);
    }

    public WindowInvocationHandler(Window.Callback callback, DispatchEventListener dispatchEventListener) {
        this.real = callback;
        this.listener = dispatchEventListener;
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
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (fSafeGetX > 0.0f && fSafeGetY > 0.0f) {
                        this.listener.dispatchTouchEvent(action, fSafeGetX, fSafeGetY, jCurrentTimeMillis);
                    }
                }
            }
        } else if ("dispatchKeyEvent".equals(name) && objArr != null && objArr.length >= 1) {
            Object obj3 = objArr[0];
            if (obj3 instanceof KeyEvent) {
                this.listener.dispatchKeyEvent((KeyEvent) obj3);
            }
        }
        try {
            return method.invoke(this.real, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        }
    }

    public final float safeGetX(MotionEvent motionEvent) {
        try {
            return motionEvent.getX();
        } catch (IllegalArgumentException unused) {
            return -1.0f;
        }
    }

    public final float safeGetY(MotionEvent motionEvent) {
        try {
            return motionEvent.getY();
        } catch (IllegalArgumentException unused) {
            return -1.0f;
        }
    }
}
