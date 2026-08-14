package com.byazt.p771xl;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.byazt.xl.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_VIDEO_STACK_SIZE, 71})
public class C10743dt<T> {

    /* JADX INFO: renamed from: a */
    public final String f49157a;

    /* JADX INFO: renamed from: t */
    public final Class[] f49158t;

    /* JADX INFO: renamed from: vf */
    public final Class<?> f49159vf;

    public C10743dt(Class<?> cls, String str, Class... clsArr) {
        this.f49159vf = cls;
        this.f49157a = str;
        this.f49158t = clsArr;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m52747vf(T t) {
        return m52741vf(t.getClass()) != null;
    }

    /* JADX INFO: renamed from: vf */
    public Object m52746vf(T t, Object... objArr) throws InvocationTargetException {
        Method methodM52741vf = m52741vf(t.getClass());
        if (methodM52741vf == null) {
            return null;
        }
        try {
            return methodM52741vf.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public Object m52743a(T t, Object... objArr) {
        try {
            return m52746vf(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: t */
    public Object m52745t(T t, Object... objArr) throws InvocationTargetException {
        Method methodM52741vf = m52741vf(t.getClass());
        if (methodM52741vf == null) {
            throw new AssertionError("Method " + this.f49157a + " not supported for object " + t);
        }
        try {
            return methodM52741vf.invoke(t, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: ".concat(String.valueOf(methodM52741vf)));
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: dt */
    public Object m52744dt(T t, Object... objArr) {
        try {
            return m52745t(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: vf */
    private Method m52741vf(Class<?> cls) {
        Class<?> cls2;
        String str = this.f49157a;
        if (str == null) {
            return null;
        }
        Method methodM52742vf = m52742vf(cls, str, this.f49158t);
        if (methodM52742vf == null || (cls2 = this.f49159vf) == null || cls2.isAssignableFrom(methodM52742vf.getReturnType())) {
            return methodM52742vf;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private static Method m52742vf(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }
}
